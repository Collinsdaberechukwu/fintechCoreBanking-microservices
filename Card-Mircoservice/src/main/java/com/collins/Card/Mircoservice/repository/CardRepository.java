package com.collins.Card.Mircoservice.repository;

import com.collins.Card.Mircoservice.entity.Cards;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CardRepository extends JpaRepository<Cards, Long> {

    Optional<Cards> findByCardNumber(String cardNumber);
    Optional<Cards> findByMobileNumber(String mobileNumber);
}
