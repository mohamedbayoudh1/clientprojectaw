package com.example.banking.services.Impl;


import com.example.banking.DTO.ClientAccountLoanResponse;
import com.example.banking.DTO.UserRrgistrationRecord;
import com.example.banking.controllers.KeycloakmailController;
import com.example.banking.entities.*;
import com.example.banking.exceptions.UserNotFoundException;
import com.example.banking.repository.LocalClientRepository;

import com.example.banking.service.ScoringConfigService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;
import kong.unirest.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RealmResource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import javax.script.ScriptEngine;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
@Slf4j

public class ClientServiceImpl {

    @Value("${keycloak.realm}")
    private String realm;
    private final Keycloak keycloak;

    private static final Logger LOGGER = Logger.getLogger(ClientServiceImpl.class.getName());
    private final RestTemplate restTemplate;
    private final String url = "https://localhost:8443/fineract-provider/api/v1/clients";
    private final String username = "mifos";
    private final String password = "password";
    private final String auth = username + ":" + password;

    private final LocalClientRepository clientRepository;
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    private  final KeycloakmailController keycloakmailController;
    @Autowired
    private ScoringConfigService scoringConfigService;

    public String getClients() {

        HttpHeaders headers = createHeaders();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                return response.getBody();
            } else {
                LOGGER.log(Level.SEVERE, "Error response from Fineract API: " + response.getBody());
                return "Error response from Fineract API: " + response.getBody();
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error connecting to Fineract API", e);
            return "Error connecting to Fineract API: " + e.getMessage();
        }
    }
    public List<ClientAccountLoanResponse> getClientLoanAccounts(Long clientId) {
        String endpoint = url + "/" + clientId + "/accounts";
        HttpHeaders headers = createHeaders();
        HttpEntity<String> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<Map> response = restTemplate.exchange(endpoint, HttpMethod.GET, entity, Map.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                Map<String, Object> body = response.getBody();
                List<Map<String, Object>> loanAccounts = (List<Map<String, Object>>) body.get("loanAccounts");

                return loanAccounts.stream().map(this::mapToClientAccountLoanResponse).collect(Collectors.toList());
            } else {
                LOGGER.log(Level.SEVERE, "Error response from Fineract API: " + response.getBody());
                return Collections.emptyList();
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error connecting to Fineract API", e);
            return Collections.emptyList();
        }
    }

    private ClientAccountLoanResponse mapToClientAccountLoanResponse(Map<String, Object> loanAccount) {
        ClientAccountLoanResponse response = new ClientAccountLoanResponse();
        response.setLoanId(Long.valueOf(loanAccount.get("id").toString()));
        response.setAccountNo((String) loanAccount.get("accountNo"));
        response.setProductName((String) loanAccount.get("productName"));
        response.setStatus(((Map<String, Object>) loanAccount.get("status")).get("value").toString());
        response.setCurrency(((Map<String, Object>) loanAccount.get("currency")).get("displayLabel").toString());
        response.setOriginalLoan(Double.valueOf(loanAccount.get("originalLoan").toString()));
        response.setLoanBalance(Double.valueOf(loanAccount.get("loanBalance").toString()));

        List<Integer> maturityDateList = (List<Integer>) ((Map<String, Object>) loanAccount.get("timeline")).get("actualMaturityDate");
        response.setActualMaturityDate(LocalDate.of(maturityDateList.get(0), maturityDateList.get(1), maturityDateList.get(2)));

        return response;
    }
    @Transactional
    public String updateClientDetails(Long clientId, Integer score, Boolean active) {
        // Find the client by ID
        LocalClient client = clientRepository.findById(clientId)
                .orElseThrow(() -> new UserNotFoundException("Client with ID " + clientId + " not found"));

        // Update score if provided
        if (score != null) {
            client.setScore(score);
        }

        // Update active status if provided
        if (active != null) {
            client.setActive(active);
        }

        // Save the updated client details back to the database
        clientRepository.save(client);

        // Return success message
        return "Client details updated successfully";
    }

    public String getClientsFromLocalDatabase() {
        try {
            // Fetch all clients from the local database
            List<LocalClient> localClients = clientRepository.findAll();

            // Convert the list of LocalClient entities to a JSON string
            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.registerModule(new JavaTimeModule());
            objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

            return objectMapper.writeValueAsString(localClients);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error fetching clients from the local database", e);
            return "Error fetching clients from the local database: " + e.getMessage();
        }
    }


    public String addClient(ClientData clientData) {
        // Ensure officeId is set if not provided
        if (clientData.getOfficeId() == 0) {
            clientData.setOfficeId(1);  // Set the default officeId
        }

        // Check if email or mobile number already exists
        if (clientRepository.findByEmailAddress(clientData.getEmailAddress()).isPresent()) {
            return "Error: Email address already exists.";
        }
        if (clientRepository.findByMobileNo(clientData.getMobileNo()).isPresent()) {
            return "Error: Mobile number already exists.";
        }

        int score = calculateScore(clientData);    // Calculate score
        clientData.setScore(score);

        // Save client to the local database
        LocalClient localClient = new LocalClient();
        localClient.setActive(clientData.isActive());
        localClient.setFirstname(clientData.getFirstname());
        localClient.setLastname(clientData.getLastname());
        localClient.setExternalId(clientData.getExternalId());
        localClient.setEmailAddress(clientData.getEmailAddress());
        localClient.setMobileNo(clientData.getMobileNo());
        localClient.setActivationDate(clientData.getActivationDate());
        localClient.setSubmittedOnDate(clientData.getSubmittedOnDate());
        localClient.setFaceToken(clientData.getFaceToken());
        localClient.setScore(score);
        localClient.setOfficeId(clientData.getOfficeId());

        // Create and associate Virtual Card
        VirtualCard virtualCard = new VirtualCard();
        virtualCard.setCardNumber(String.valueOf(Long.valueOf(generateCardNumber())));
        virtualCard.setCardHolder(clientData.getFirstname() + " " + clientData.getLastname());
        virtualCard.setActivated(false); // Default: false
        virtualCard.setClient(localClient);

        localClient.setVirtualCard(virtualCard);


        clientRepository.save(localClient);

        // Create Client in Keycloak
        UserRepresentation user = new UserRepresentation();
        user.setEnabled(true);
        user.setUsername(clientData.getFirstname()); // Use the external ID as the username
        user.setEmail(clientData.getEmailAddress());
        user.setFirstName(clientData.getFirstname());
        user.setLastName(clientData.getLastname());
        user.setEmailVerified(false);

        CredentialRepresentation credentialRepresentation = new CredentialRepresentation();
        credentialRepresentation.setValue(clientData.getPassword());
        credentialRepresentation.setTemporary(false);
        credentialRepresentation.setType(CredentialRepresentation.PASSWORD);

        List<CredentialRepresentation> credentialsList = new ArrayList<>();
        credentialsList.add(credentialRepresentation);
        user.setCredentials(credentialsList);

        UsersResource usersResource = getUsersResource();
        Response response1 = usersResource.create(user);

        if (response1.getStatus() != 201) {
            // Handle error in creating user in Keycloak
            return "Error creating user in Keycloak: " + response1.getStatusInfo();
        }
        keycloakmailController.sendVerifyEmail(clientData.getEmailAddress(), "account", 3600,"http://localhost:3000/login");

        // Create Fineract client data
        FineractClient clientDataForFineract = FineractClient.builder()
                .officeId(clientData.getOfficeId())
                .dateFormat(clientData.getDateFormat())
                .locale(clientData.getLocale())
                .active(clientData.isActive())
                .legalFormId(clientData.getLegalFormId())
                .firstname(clientData.getFirstname())
                .lastname(clientData.getLastname())
                .externalId(clientData.getExternalId())
                .emailAddress(clientData.getEmailAddress())
                .mobileNo(clientData.getMobileNo())
                .dateOfBirth(clientData.getDateOfBirth())
                .activationDate(clientData.getActivationDate())
                .submittedOnDate(clientData.getSubmittedOnDate())
                .datatables(clientData.getDatatables())
                .build();

        HttpHeaders headers = createHeaders();
        headers.set("Content-Type", "application/json");
        HttpEntity<FineractClient> entity = new HttpEntity<>(clientDataForFineract, headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                JSONObject responseBody = new JSONObject(response.getBody());
                Long fineractClientId = responseBody.getLong("clientId");

                // Update local client with the Fineract ID
                localClient.setFineractClientId(fineractClientId);
                clientRepository.save(localClient);

                return response.getBody();
            } else {
                LOGGER.log(Level.SEVERE, "Error response from Fineract API: " + response.getBody());
                return "Error response from Fineract API: " + response.getBody();
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error connecting to Fineract API", e);
            return "Error connecting to Fineract API: " + e.getMessage();
        }
    }


    public int calculateScore(ClientData clientData) {
        int totalScore = 0;

        // Retrieve all scoring configurations from the service (not directly from the repository)
        List<ScoringConfig> configs = scoringConfigService.getAllConfigs();

        // Parse ClientData fields for evaluation
        int age = calculateAge(clientData.getDateOfBirth());
        double income = Double.parseDouble((String) clientData.getDatatables().get(0).getData().get("Net_Monthly_Income"));
        int yearsInBusiness = Integer.parseInt((String) clientData.getDatatables().get(0).getData().get("Years_in_Business"));
        String educationLevel = (String) clientData.getDatatables().get(0).getData().get("Level_of_education");

        // Context map to hold variables for evaluation
        Map<String, Object> context = Map.of(
                "age", age,
                "income", income,
                "yearsInBusiness", yearsInBusiness,
                "educationLevel", educationLevel
        );

        // Evaluate each condition and calculate score
        for (ScoringConfig config : configs) {
            if (evaluateCondition(config.getConditionStatement(), context)) {
                totalScore += config.getScore();
            }
        }

        return totalScore;
    }

    private boolean evaluateCondition(String condition, Map<String, Object> context) {
        ScriptEngine engine = ScriptEngineProvider.getEngine();

        // Inject variables into the script engine
        for (Map.Entry<String, Object> entry : context.entrySet()) {
            engine.put(entry.getKey(), entry.getValue());
        }

        try {
            // Evaluate the condition dynamically
            return (Boolean) engine.eval(condition);
        } catch (Exception e) {
            // Log the error with more details
            System.err.println("Error evaluating condition: " + condition);
            e.printStackTrace();
            throw new RuntimeException("Failed to evaluate condition: " + condition, e);
        }
    }


    private int calculateAge(String dateOfBirth) {
        try {
            SimpleDateFormat formatter = new SimpleDateFormat("dd MMMM yyyy", Locale.ENGLISH);
            java.util.Date birthDate = formatter.parse(dateOfBirth);

            Calendar birthCalendar = Calendar.getInstance();
            birthCalendar.setTime(birthDate);

            int birthYear = birthCalendar.get(Calendar.YEAR);
            int currentYear = Calendar.getInstance().get(Calendar.YEAR);

            return currentYear - birthYear;
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format for date of birth: " + dateOfBirth, e);
        }
    }




    public String modifyClient(Long clientId, ClientData clientData) {
        // Ensure officeId is set if not provided
        if (clientData.getOfficeId() == 0) {
            clientData.setOfficeId(1); // Set the default officeId
        }

        // Construct the URL for the update request
        String updateUrl = url + "/" + clientId;

        // Prepare the headers
        HttpHeaders headers = createHeaders();
        headers.set("Content-Type", "application/json");

        // Prepare the entity with updated client data
        FineractClient clientDataForUpdate = FineractClient.builder()
                .dateFormat(clientData.getDateFormat())
                .locale(clientData.getLocale())
                .active(clientData.isActive())
                .firstname(clientData.getFirstname())
                .lastname(clientData.getLastname())
                .externalId(clientData.getExternalId())
                .emailAddress(clientData.getEmailAddress())
                .mobileNo(clientData.getMobileNo())
                .dateOfBirth(clientData.getDateOfBirth())
                .officeId(clientData.getOfficeId()) // Ensure officeId is included
                .build();

        HttpEntity<FineractClient> entity = new HttpEntity<>(clientDataForUpdate, headers);

        // Execute the PUT request
        try {
            ResponseEntity<String> response = restTemplate.exchange(updateUrl, HttpMethod.PUT, entity, String.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                return response.getBody();
            } else {
                LOGGER.log(Level.SEVERE, "Error response from Fineract API: " + response.getBody());
                return "Error response from Fineract API: " + response.getBody();
            }
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error connecting to Fineract API", e);
            return "Error connecting to Fineract API: " + e.getMessage();
        }
    }

    private UsersResource getUsersResource() {
        RealmResource realm1 = keycloak.realm(realm);
        return realm1.users();
    }

    private HttpHeaders createHeaders() {
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
        String authHeader = "Basic " + encodedAuth;

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", authHeader);
        headers.set("Accept", "application/json");
        headers.set("Fineract-Platform-TenantId", "default");
        return headers;
    }

    private UserRrgistrationRecord createUserInKeycloak(UserRrgistrationRecord userRrgistrationRecord) {
        UserRepresentation user = new UserRepresentation();
        user.setEnabled(true);
        user.setUsername(userRrgistrationRecord.firstname());
        user.setEmail(userRrgistrationRecord.email());
        user.setFirstName(userRrgistrationRecord.firstname());
        user.setLastName(userRrgistrationRecord.lastname());
        user.setEmailVerified(true);

        CredentialRepresentation credentialRepresentation = new CredentialRepresentation();
        credentialRepresentation.setValue(userRrgistrationRecord.password());
        credentialRepresentation.setTemporary(false);
        credentialRepresentation.setType(CredentialRepresentation.PASSWORD);

        List<CredentialRepresentation> list = new ArrayList<>();
        list.add(credentialRepresentation);
        user.setCredentials(list);

        UsersResource usersResource = getUsersResource();

        Response response = usersResource.create(user);

        if (Objects.equals(201, response.getStatus())) {
            return userRrgistrationRecord;
        }

        // response.readEntity()
        return null;
    }



    public UserRepresentation getUserById(String userId) {
        return getUsersResource().get(userId).toRepresentation();
    }


    public LocalClient retreiveClientByFineractIdFromLocalDateBase(Long fineractClientId){
        return clientRepository.findByFineractClientId(fineractClientId)
                .orElseThrow(() -> new UserNotFoundException("Client with Fineract ID " + fineractClientId + " not found"));
    }
    public LocalClient retreiveClientByEmail(String emailAdress){
        return clientRepository.findByEmailAddress(emailAdress)
                .orElseThrow(() -> new UserNotFoundException("Client with Fineract ID " + emailAdress + " not found"));
    }


    public void setOfficeId(Long clientId, int officeId) {
        // Retrieve the client from the database using the clientId
        LocalClient localClient = clientRepository.findById(clientId)
                .orElseThrow(() -> new UserNotFoundException("Client with ID " + clientId + " not found"));

        // Set the office ID
        localClient.setOfficeId(officeId);

        // Save the updated client back to the database
        clientRepository.save(localClient);
    }

    // Helper method to generate a 16-digit card number
    private String generateCardNumber() {
        Random random = new Random();
        StringBuilder cardNumber = new StringBuilder();
        for (int i = 0; i < 16; i++) {
            cardNumber.append(random.nextInt(10)); // Append random digit (0-9)
        }
        return cardNumber.toString();
    }
}
