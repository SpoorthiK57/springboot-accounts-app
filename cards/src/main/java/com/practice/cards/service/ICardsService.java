package com.practice.cards.service;

import com.practice.cards.dto.CardsDto;

public interface ICardsService {

    void createCard(String mobileNumber);
    CardsDto fetchCard(String cardNumber);
    boolean updateCard(String cardNumber);
    boolean deleteCard(String cardNumber);
}
