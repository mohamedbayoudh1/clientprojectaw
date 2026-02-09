package com.example.banking.service;

import com.example.banking.entities.Email;
import com.example.banking.repository.EmailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class EmailInboxService {
    private final JavaMailSender mailSender;
    private final EmailRepository emailRepository;
    private final String appEmail;

    @Autowired
    public EmailInboxService(JavaMailSender mailSender, EmailRepository emailRepository) {
        this.mailSender = mailSender;
        this.emailRepository = emailRepository;
        this.appEmail = "hpavilion198@gmail.com"; // Use the app's email from application.properties
    }

    public void sendEmailAndSave(String recipient, String originalSender, String subject, String body) {
        // Save email to the database
        Email email = new Email();
        email.setSender(appEmail); // Always use the app's email as the sender
        email.setRecipient(recipient);
        email.setSubject(subject);
        email.setBody(body);
        email.setTimestamp(LocalDateTime.now());
        email.setStatus("SENT");
        emailRepository.save(email);

        // Prepare email content for the real email
        String emailContent = """
                You have received a message in LoanRise.

                From: %s
                Subject: %s

                Message:
                %s

                Please check your LoanRise account for details.
                """.formatted(originalSender, subject, body);

        // Send the email
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(recipient);
        mailMessage.setSubject("LoanRise Notification: " + subject);
        mailMessage.setText(emailContent);
        mailMessage.setFrom(appEmail); // Use the app's email from application.properties
        mailSender.send(mailMessage);
    }

    public List<Email> getEmailsByRecipient(String recipient) {
        return emailRepository.findByRecipient(recipient);
    }

    public List<Email> getEmailsBySender(String sender) {
        return emailRepository.findBySender(sender);
    }
    public List<Email> getAllEmails() {
        return emailRepository.findAll(); // This will fetch all emails stored in the database
    }

}


