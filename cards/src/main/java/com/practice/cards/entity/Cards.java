package com.practice.cards.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
@Table(name="cards")
public class Cards extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "card_id")
    private Integer cardId;

    @Column(name="card_number", nullable = false)
    private String cardNumber;

    @Column(name = "card_type", nullable = false)
    private String cardType;

    @Column(name="mobile_number", nullable = false)
    private String mobileNumber;

    @Column(name="total_limit", nullable = false)
    private int totalLimit;

    @Column(name="amount_used", nullable = false)
    private int amountUsed;

    @Column(name="available_amount", nullable = false)
    private int availableAmount;
}
