package com.practice.cards.service.impl;

import com.practice.cards.constants.CardsConstants;
import com.practice.cards.dto.CardsDto;
import com.practice.cards.entity.Cards;
import com.practice.cards.exception.CardAlreadyExistsException;
import com.practice.cards.exception.ResourceNotFoundException;
import com.practice.cards.mapper.CardsMapper;
import com.practice.cards.repository.CardsRepository;
import com.practice.cards.service.ICardsService;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
public class CardsServiceImpl implements ICardsService {
    private final CardsRepository cardsRepository;

    public CardsServiceImpl(CardsRepository cardsRepository) {
        this.cardsRepository = cardsRepository;
    }


    @Override
    public void createCard(String mobileNumber) {
        Optional<Cards> optionalCard = cardsRepository.findByMobileNumber(mobileNumber);
        if(optionalCard.isPresent()) {
            throw new CardAlreadyExistsException("Card already exists with this mobile number: " + mobileNumber);
        }
        cardsRepository.save(createNewCard(mobileNumber));

    }

    private Cards createNewCard(String mobileNumber) {
        Cards card = new Cards();
        long randomCardNumber = 100000000L + new Random().nextInt(900000000);
        card.setMobileNumber(mobileNumber);
        card.setCardNumber(Long.toString(randomCardNumber));
        card.setCardType(CardsConstants.CREDIT_CARD);
        card.setTotalLimit(CardsConstants.NEW_CARD_LIMIT);
        card.setAmountUsed(0);
        card.setAvailableAmount(CardsConstants.NEW_CARD_LIMIT);
        return card;
    }

    @Override
    public CardsDto fetchCard(String mobileNumber) {
        Cards card = cardsRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Card not found with mobile number: " + mobileNumber));
       CardsDto cardsDto = CardsMapper.mapToCardsDto(card, new CardsDto());
        return cardsDto;
    }

    @Override
    public boolean updateCard(CardsDto cardDto) {
        Cards card = cardsRepository.findByCardNumber(cardDto.getCardNumber())
                .orElseThrow(
                        () -> new ResourceNotFoundException("Card not found with card number: " + cardDto.getCardNumber())
                );
        CardsMapper.mapToCards(cardDto, card);
        cardsRepository.save(card);

        return true;
    }

    @Override
    public boolean deleteCard(String mobileNumber) {

        Cards card = cardsRepository.findByMobileNumber(mobileNumber).orElseThrow(
                () -> new ResourceNotFoundException("Card not found with mobile number: " + mobileNumber));
        cardsRepository.delete(card);
        return true;
    }
}
