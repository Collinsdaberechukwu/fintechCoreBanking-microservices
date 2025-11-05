package com.collins.Loan.Microservice.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(
        name = "Loan Dto",
        description = "Schema that holds Loan information"
)
public class LoanDto {

    @NotEmpty(message = "Mobile number can not be null or empty")
    @Pattern(regexp = ("^$|[0-9]{11}"),message = "Mobile number must be 11 digits")
    @Schema(
            description = "Loan mobile number",example = "08168889426"
    )
    private String mobileNumber;

    @Schema(
            description = "Loan number ",example = "123456789987"
    )
    private String loanNumber;

    @Schema(
            description = "Loan Type",example = "Home loan"
    )
    private String loanType;

    private int totalLoan;

    private int amountPaid;

    private int outstandingAmount;
}
