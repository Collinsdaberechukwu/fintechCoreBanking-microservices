package com.collinsd.accountsSer.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(
         name = "Account",
        description = "Schema that holds account information"
)
public class AccountDto {
    @NotEmpty(message = "Account number should not be null or empty")
    @Pattern(regexp = "(^$|[0-9]{10})",message = "Account must be 10 digits")
    @Schema(
            description = "Account number of 209Bank account",example = "1234567890"
    )
    private Long accountNumber;

    @NotEmpty(message = "Account type should not be null or empty")
    @Schema(
            description = "Type of 209Bank account",
            example = "Savings"
    )
    private String accountType;

    @NotEmpty(message = "Branch address can not be null or empty ")
    @Schema(
            description = "Branch address of 209Bank account",example = "No 10, Collins Street, Lagos"
    )
    private String branchAddress;
}
