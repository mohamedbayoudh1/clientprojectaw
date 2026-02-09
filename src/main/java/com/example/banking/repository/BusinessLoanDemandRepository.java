package com.example.banking.repository;

import com.example.banking.entities.BusinessLoanDemand;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BusinessLoanDemandRepository extends JpaRepository<BusinessLoanDemand, Long> {

    // Find BusinessLoanDemand by Client ID (LocalClient)


    // Find BusinessLoanDemand by Demand Status
    List<BusinessLoanDemand> findByStatus(BusinessLoanDemand.DemandStatus status);



    // Find BusinessLoanDemand by Fineract Client ID
    Optional<BusinessLoanDemand> findByFineractClientId(Long fineractClientId);

    // Find BusinessLoanDemand by Business Name
    Optional<BusinessLoanDemand> findByBusinessName(String businessName);

    List<BusinessLoanDemand> findByClient_Id(Long clientId);

    // Update the loan status and other attributes if needed (custom query)
    // You can add @Modifying and @Query annotations for custom queries.
}
