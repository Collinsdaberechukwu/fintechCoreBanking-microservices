package com.collins.Loan.Microservice.service.impl;

import com.collins.Loan.Microservice.constants.LoanConstants;
import com.collins.Loan.Microservice.dtos.LoanDto;
import com.collins.Loan.Microservice.exception.LoanAlreadyExistException;
import com.collins.Loan.Microservice.exception.LoanResourceNotFoundException;
import com.collins.Loan.Microservice.mapper.LoanMapper;
import com.collins.Loan.Microservice.model.Loan;
import com.collins.Loan.Microservice.repository.LoanRepository;
import com.collins.Loan.Microservice.service.ILoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;


@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements ILoanService {

    private final LoanRepository loanRepository;
    /**
     * @param mobileNumber
     */
    @Override
    public void createLoan(String mobileNumber) {
        Optional<Loan> optionalLoan = loanRepository.findByMobileNumber(mobileNumber);
        if (optionalLoan.isPresent()) {
            throw new LoanAlreadyExistException("Loan already registered with " + mobileNumber);
        }
          loanRepository.save(createNewLoan(mobileNumber));
    }

    private Loan createNewLoan(String mobileNumber){
        Loan newLoan = new Loan();

      long randomNumber = 1_000_000_000_000L + new Random().nextInt(900000000);
        newLoan.setMobileNumber(mobileNumber);
        newLoan.setLoanNumber(String.valueOf(randomNumber));
        newLoan.setLoanType(LoanConstants.HOME_LOAN);
        newLoan.setTotalLoan(LoanConstants.NEW_LOAN_LIMIT);
        newLoan.setAmountPaid(0);
        newLoan.setOutstandingAmount(LoanConstants.NEW_LOAN_LIMIT);
         return newLoan;
    }

    /**
     * @param mobileNumber
     * @return
     */
    @Override
    public LoanDto fetchLoan(String mobileNumber) {
        Loan loan = loanRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(()-> new LoanResourceNotFoundException("loam","mobileNumber",mobileNumber));

        return LoanMapper.mapToLoanDto(loan,new LoanDto());
    }

    /**
     * @param loanDto
     * @return
     */
    @Override
    public boolean updateLoan(LoanDto loanDto) {
        Loan updateLoan = loanRepository.findByMobileNumber(loanDto.getMobileNumber())
                .orElseThrow(()-> new LoanResourceNotFoundException("loam","mobileNumber",loanDto.getMobileNumber()));

        LoanMapper.maptoLoan(loanDto,updateLoan);
        loanRepository.save(updateLoan);
        return true;
    }

    /**
     * @param mobileNumber
     * @return
     */
    @Override
    public boolean deleteLoan(String mobileNumber) {
        Loan loan = loanRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(()-> new LoanResourceNotFoundException("loam","mobileNumber",mobileNumber));

        loanRepository.delete(loan);
        return true;
    }
}
