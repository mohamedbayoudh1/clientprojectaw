package com.example.banking.repository;

import com.example.banking.entities.LocalClient;
import com.example.banking.entities.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LocalClientRepository extends JpaRepository<LocalClient, Long> {
    @Modifying
    @Query("UPDATE LocalClient lc SET lc.score = :score, lc.active = :active WHERE lc.id = :id")
    int updateClientScoreAndStatus(@Param("id") Long id, @Param("score") int score, @Param("active") boolean active);



    Optional<LocalClient> findByEmailAddress(String emailAddress);
    Optional<LocalClient> findByFineractClientId(Long fineractClientId);
    Optional<LocalClient> findByMobileNo(String mobileNo);


    @Query("SELECT pm FROM PaymentMethod pm WHERE pm.client.id = :clientId")
    List<PaymentMethod> findPaymentMethodsByClientId(@Param("clientId") Long clientId);




}
