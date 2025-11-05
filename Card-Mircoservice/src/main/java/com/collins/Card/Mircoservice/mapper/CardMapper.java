package com.collins.Card.Mircoservice.mapper;

import com.collins.Card.Mircoservice.dtos.CardRequestDto;
import com.collins.Card.Mircoservice.entity.Cards;

public class CardMapper {

    public static Cards mapToCards(CardRequestDto cardRequestDto, Cards cards) {
        cards.setCardNumber(cardRequestDto.getCardNumber());
        cards.setCardType(cardRequestDto.getCardType());
        cards.setMobileNumber(cardRequestDto.getMobileNumber());
        cards.setAmountUsed(cardRequestDto.getAmountUsed());
        cards.setAvailableAmount(cardRequestDto.getAvailableAmount());
        cards.setTotalLimit(cardRequestDto.getTotalLimit());
        return cards;
    }

    public static CardRequestDto mapToCardRequestDto(Cards cards, CardRequestDto cardRequestDto) {
        cardRequestDto.setCardNumber(cards.getCardNumber());
        cardRequestDto.setCardType(cards.getCardType());
        cardRequestDto.setMobileNumber(cards.getMobileNumber());
        cardRequestDto.setAmountUsed(cards.getAmountUsed());
        cardRequestDto.setAvailableAmount(cards.getAvailableAmount());
        cardRequestDto.setTotalLimit(cards.getTotalLimit());
        return cardRequestDto;
    }
}
