package com.collins.Card.Mircoservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@Table(name = "CARDS")
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Cards extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cardId;

    private String cardNumber;

    private String cardType;

    private String mobileNumber;

    private int totalLimit;

    private int amountUsed;

    private int availableAmount;
}
