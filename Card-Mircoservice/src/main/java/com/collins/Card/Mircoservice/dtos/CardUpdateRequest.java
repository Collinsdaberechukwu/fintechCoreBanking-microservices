//package com.collins.Card.Mircoservice.dtos;
//
//import io.swagger.v3.oas.annotations.media.Schema;
//import jakarta.validation.constraints.NotEmpty;
//import jakarta.validation.constraints.Pattern;
//import jakarta.validation.constraints.Positive;
//import jakarta.validation.constraints.PositiveOrZero;
//import lombok.Data;
//
//@Data
//@Schema(
//        name = "Card",
//        description = "Schema that holds card update information"
//)
//public class CardUpdateRequest {
//
//    @Schema(
//            description = "Card number for 209",example = "123456789876"
//    )
//    @NotEmpty(message = "Card number can not be null or empty")
//    @Pattern(regexp = ("^$|[0-9]{12}"),message = "Card number must be 12 digits")
//    private String cardNumber;
//
//    @NotEmpty(message = "Card type can not be null or empty")
//    @Schema(
//            description = "Card type in card service",example = "Credit Card"
//    )
//    private String cardType;
//
//    @NotEmpty(message = "Mobile number can not be null or empty")
//    @Pattern(regexp = ("^$|[0-9]{11}"),message = "Mobile number digits must be 11 digits")
//    @Schema(
//            description = "mobile number in card service ",example = "08168889426"
//    )
//    private String mobileNumber;
//
//    @Positive(message = "Total card limit should be greater than zero")
//    @Schema(
//            description = "total limit for card creation",example = "10_000_000"
//    )
//    private int totalLimit;
//
//    @PositiveOrZero(message = "Total amount used should be equal or greater than zero")
//    @Schema(
//            description = "amount used on the card ",example = "10_000_000"
//    )
//    private int amountUsed;
//
//    @PositiveOrZero(message = "Available amount should be equal or greater than zero")
//    @Schema(
//            description = "Available amount on card",example = "10_000_000"
//    )
//    private int availableAmount;
//}
