package com.collins.Card.Mircoservice.service.Impl;

import com.collins.Card.Mircoservice.constants.CardsConstants;
import com.collins.Card.Mircoservice.dtos.CardRequestDto;
import com.collins.Card.Mircoservice.entity.Cards;
import com.collins.Card.Mircoservice.exception.CardAlreadyExistException;
import com.collins.Card.Mircoservice.exception.CardResourceNotFoundException;
import com.collins.Card.Mircoservice.mapper.CardMapper;
import com.collins.Card.Mircoservice.repository.CardRepository;
import com.collins.Card.Mircoservice.service.ICardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements ICardService {

    private final CardRepository cardRepository;
    /**
     * @param mobileNumber
     */
    @Override
    public void createCard(String mobileNumber) {
       Optional<Cards> optionalCards = cardRepository.findByMobileNumber(mobileNumber);
       if (optionalCards.isPresent()) {
           throw new CardAlreadyExistException("Card already registered with mobileNumber: " + mobileNumber);
       }

        cardRepository.save(createNewCard(mobileNumber));
    }

    private Cards createNewCard(String mobileNumber){

        Cards newCard = new Cards();
        long newCardNumber = 1_000_000_000L + new Random().nextInt(300000000);
        newCard.setCardNumber(String.valueOf(newCardNumber));
        newCard.setMobileNumber(mobileNumber);
        newCard.setCardType(CardsConstants.CREDIT_CARD);
        newCard.setTotalLimit(CardsConstants.NEW_CARD_LIMIT);
        newCard.setAmountUsed(0);
        newCard.setAmountUsed(0);
        return newCard;
    }

    /**
     * @param mobileNumber
     * @return
     */
    @Override
    public CardRequestDto fetchCard(String mobileNumber) {
        Cards cards = cardRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(()-> new CardResourceNotFoundException("card","mobileNumber",mobileNumber));
        return CardMapper.mapToCardRequestDto(cards,new CardRequestDto());
    }

    /**
     * @param requestDto
     * @return
     */
    @Override
    public boolean updateCard(CardRequestDto requestDto) {
        Cards updateCard = cardRepository.findByMobileNumber(requestDto.getMobileNumber())
                .orElseThrow(()-> new CardResourceNotFoundException("card","mobileNumber",requestDto.getMobileNumber()));
        CardMapper.mapToCards(requestDto,updateCard);
        cardRepository.save(updateCard);
        return true;
    }

    /**
     * @param mobileNumber
     * @return
     */
    @Override
    public boolean deleteCard(String mobileNumber) {
        Cards deleteCard = cardRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(()-> new CardResourceNotFoundException("card","mobileNumber",mobileNumber));
        cardRepository.delete(deleteCard);
        return true;
    }
}
