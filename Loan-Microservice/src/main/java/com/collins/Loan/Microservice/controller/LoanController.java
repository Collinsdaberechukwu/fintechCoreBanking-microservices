package com.collins.Loan.Microservice.controller;

import com.collins.Loan.Microservice.constants.LoanConstants;
import com.collins.Loan.Microservice.dtos.LoanDto;
import com.collins.Loan.Microservice.dtos.ResponseDto;
import com.collins.Loan.Microservice.service.ILoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Loans")
@RequiredArgsConstructor
public class LoanController {

    private final ILoanService loanService;

    @PostMapping("/create_loan")
    public ResponseEntity<ResponseDto> createLoan( @RequestParam String mobileNumber) {
        loanService.createLoan(mobileNumber);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(LoanConstants.MESSAGE_201,LoanConstants.STATUS_201));
    }

    @GetMapping("/fetch")
    public ResponseEntity<LoanDto> getLoan(@RequestParam String mobileNumber) {
        LoanDto loanDto = loanService.fetchLoan(mobileNumber);

        return ResponseEntity.status(HttpStatus.OK).body(loanDto);
    }

    @PutMapping("/updateLoanDetails")
    public ResponseEntity<ResponseDto> updateLoanDetails(@RequestBody LoanDto loanDto) {
        boolean isUpdated = loanService.updateLoan(loanDto);

        if (isUpdated) {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(LoanConstants.MESSAGE_200,LoanConstants.STATUS_200));
        }else {
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(LoanConstants.STATUS_417,LoanConstants.MESSAGE_417_UPDATE));
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteLoan(@RequestParam String mobileNumber) {
        boolean isDeleted = loanService.deleteLoan(mobileNumber);

        if (isDeleted) {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(LoanConstants.MESSAGE_200,LoanConstants.STATUS_200));
        }else {
         return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                 .body(new ResponseDto(LoanConstants.STATUS_417,LoanConstants.MESSAGE_417_DELETE));
        }
    }
}
