package com.collinsd.accountsSer.controller;

import com.collinsd.accountsSer.constant.AccountConstant;
import com.collinsd.accountsSer.dto.CustomerDto;
import com.collinsd.accountsSer.dto.ErrorResponseDto;
import com.collinsd.accountsSer.dto.ResponseDto;
import com.collinsd.accountsSer.service.IAccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(
        name =  "CRUD REST API FOR Accounts in 209Banks",
        description = "CRUD REST API in 209Bank to create, fetch, update and delete account details"
)
@RestController
@RequestMapping(path = "/api",produces = {MediaType.APPLICATION_JSON_VALUE})
@AllArgsConstructor
@Validated
public class AccountController {

    private final IAccountService accountService;

    @Operation(
            summary = "Create Account REST API",
            description = "This API is responsible for creating customers and account inside 209Bank"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP Status 201 CREATED"
    )
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto) {
           accountService.createAccount(customerDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(AccountConstant.STATUS_201,AccountConstant.MESSAGE_201));
    }

    @Operation(
            summary = "Fetch Account REST API",
            description = "This API is responsible for fetching customers and account inside 209Bank"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP Status 200 OK"
    )
    @GetMapping("/fetch")
    public ResponseEntity<CustomerDto> fetchAccountNumber(@RequestParam
                      @Pattern(regexp = "(^$|[0-9]{11})",message = "Mobile number most be 11 digits")
                      String mobileNumber) {
     CustomerDto customerDto = accountService.fetchAccount(mobileNumber);
     return ResponseEntity.status(HttpStatus.OK).body(customerDto);

    }

    @Operation(
            summary = "Update Account REST API",
            description = "This API is responsible for updating customers and account inside 209Bank"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status 200 OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "EXCEPTION FAILED"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status 500 INTERNAL SERVER ERROR",
                    content = @Content(
                    schema =@Schema(implementation = ErrorResponseDto.class)
    )
            )
    })
    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateAccount(@Valid @RequestBody CustomerDto customerDto) {
       boolean isUpdated = accountService.updateAccount(customerDto);
       if (isUpdated) {
           return ResponseEntity.status(HttpStatus.OK)
                   .body(new ResponseDto(AccountConstant.STATUS_200,AccountConstant.MESSAGE_200));
       }else {
           return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                   .body(new ResponseDto(AccountConstant.STATUS_417,AccountConstant.MESSAGE_417_UPDATE));
       }
    }


    @Operation(
            summary = "DELETE Account REST API",
            description = "This API is responsible for deleting customers and account inside 209Bank"
    )
    @ApiResponses({
            @ApiResponse(
                 responseCode = "200",
                 description = "HTTP Status 200 OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "EXCEPTION FAILED"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status 500 INTERNAL SERVER ERROR",
                    content = @Content(
                            schema =@Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteAccount(@RequestParam
                             @Pattern(regexp = "(^$|[0-9]{11})",message = "mobile number must be 11 digits")
                             String mobileNumber) {
        boolean isDeleted = accountService.deleteAccount(mobileNumber);
        if (isDeleted) {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(AccountConstant.STATUS_200,AccountConstant.MESSAGE_200));
        }else {
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(AccountConstant.STATUS_417,AccountConstant.MESSAGE_417_DELETE));
        }
    }


}
