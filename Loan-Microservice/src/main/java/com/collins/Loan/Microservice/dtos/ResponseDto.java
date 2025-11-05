package com.collins.Loan.Microservice.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(
        name = "Response",
        description = "Schema that holds response in card service "
)
public class ResponseDto {

    @Schema(
            description = "status code response"
    )
    private String statusCode;
    @Schema(
            description = "status message response"
    )
    private String statusMessage;
}
