package com.collins.Card.Mircoservice.service;

import com.collins.Card.Mircoservice.dtos.CardRequestDto;

public interface ICardService {

    void createCard(String mobileNumber);

    CardRequestDto fetchCard(String mobileNumber);

    boolean updateCard(CardRequestDto requestDto);

    boolean deleteCard(String mobileNumber);
}
