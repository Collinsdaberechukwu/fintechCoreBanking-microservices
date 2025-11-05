package com.collins.Card.Mircoservice.controller;

import com.collins.Card.Mircoservice.constants.CardsConstants;
import com.collins.Card.Mircoservice.dtos.CardRequestDto;
import com.collins.Card.Mircoservice.dtos.ErrorResponseDto;
import com.collins.Card.Mircoservice.dtos.ResponseDto;
import com.collins.Card.Mircoservice.service.ICardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/card")
@RequiredArgsConstructor
@Tag(
        name = "REST API for card in 209",
        description = "CRUD REST API for create,fetch,update and delete card details"
)
public class CardController {

    private final ICardService cardService;


    @Operation(
            summary = "Create Card REST API",
            description = "This REST API is responsible for creating card in card service"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP STATUS CREATED 201"
    )
    @PostMapping("/create_card")
    public ResponseEntity<ResponseDto> createCard(@RequestParam String mobileNumber) {
        cardService.createCard(mobileNumber);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(CardsConstants.STATUS_201,CardsConstants.MESSAGE_201));
    }

    @Operation(
            summary = "Fetch Card REST API",
            description = "This REST API is responsible for fetching card details in card service"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP STATUS 200 OK"
    )
    @GetMapping("/fetch")
    public ResponseEntity<CardRequestDto> fetchCard(@RequestParam String mobileNumber) {
        CardRequestDto cardRequestDto = cardService.fetchCard(mobileNumber);

        return ResponseEntity.status(HttpStatus.OK).body(cardRequestDto);

    }

    @Operation(
            summary = "Update Card REST API",
            description = "This REST API is responsible for updating card details in card service"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP STATUS 200 OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "EXCEPTION FAILED"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP STATUS 500 INTERNAL SERVER ERROR",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateCard(@Valid @RequestBody CardRequestDto cardRequestDto) {
       boolean isUpdated = cardService.updateCard(cardRequestDto);

       if (isUpdated) {
           return ResponseEntity.status(HttpStatus.OK)
                   .body(new ResponseDto(CardsConstants.STATUS_200,CardsConstants.MESSAGE_200));
       }else {
           return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                   .body(new ResponseDto(CardsConstants.STATUS_417,CardsConstants.MESSAGE_417_UPDATE));
       }
    }

    @Operation(
            summary = "Delete REST API",
            description = "REST API responsible for deleting card details in card service"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP STATUS 200 OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "EXCEPTION FAILED"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP STATUS 500 INTERNAL SERVER ERROR",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteCard(@RequestParam String mobileNumber) {
        boolean isDeleted = cardService.deleteCard(mobileNumber);

        if (isDeleted) {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(CardsConstants.STATUS_200,CardsConstants.MESSAGE_208));
        }else {
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(CardsConstants.STATUS_417,CardsConstants.MESSAGE_417_DELETE));
        }
    }
}
