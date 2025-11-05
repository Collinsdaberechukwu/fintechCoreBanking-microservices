package com.collins.Loan.Microservice.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Schema(
        name = "Error response",
        description = "Schema that holds the error response"
)
public class ErrorResponseDto {

    @Schema(
            description = "Api path invoked by the client"
    )
    private String apiPath;
    @Schema(
            description = "error code representing the error that happened"
    )
    private HttpStatus errorCode;
    @Schema(
            description = "detailed error message "
    )
    private String errorMessage;

    @Schema(
            description = "Time stamp on when the error occurred "
    )
    private LocalDateTime errorTime;
}
