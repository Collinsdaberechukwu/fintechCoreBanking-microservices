package com.collinsd.accountsSer.service.accountImpl;

import com.collinsd.accountsSer.constant.AccountConstant;
import com.collinsd.accountsSer.dto.AccountDto;
import com.collinsd.accountsSer.dto.CustomerDto;
import com.collinsd.accountsSer.entity.Accounts;
import com.collinsd.accountsSer.entity.Customer;
import com.collinsd.accountsSer.exception.CustomerAlreadyExistException;
import com.collinsd.accountsSer.exception.ResourceNotFoundException;
import com.collinsd.accountsSer.mapper.AccountMapper;
import com.collinsd.accountsSer.mapper.CustomerMapper;
import com.collinsd.accountsSer.repository.AccountRepository;
import com.collinsd.accountsSer.repository.CustomerRepository;
import com.collinsd.accountsSer.service.IAccountService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements  IAccountService {
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;


    @Override
    @Transactional
    public void createAccount(CustomerDto customerDto ) {
        Customer customer = CustomerMapper.mapToCustomer(customerDto, new Customer());
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber( customerDto.getMobileNumber());
        if (optionalCustomer.isPresent()){
            throw new CustomerAlreadyExistException("Customer already registered with this mobile number " + customerDto.getMobileNumber());
        }

        Customer savedCustomer= customerRepository.save(customer);
        accountRepository.save(createNewAccount(savedCustomer));
    }

    //helper method for new account
    private Accounts createNewAccount(Customer customer) {
        Accounts newAccounts = new Accounts();
        newAccounts.setCustomerId(customer.getCustomerId());
        long randomAccount = 1000000000 + new Random().nextInt(900000000);

        newAccounts.setAccountNumber(randomAccount);
        newAccounts.setAccountType(AccountConstant.SAVING);
        newAccounts.setBranchAddress(AccountConstant.ADDRESS);

        return newAccounts;
    }


    @Override
    public CustomerDto fetchAccount(String mobileNumber) {
      Customer customer = customerRepository.findByMobileNumber(mobileNumber)
              .orElseThrow(()-> new ResourceNotFoundException("Customer","mobileNumber",mobileNumber));

      Accounts accounts = accountRepository.findByCustomerId(customer.getCustomerId())
              .orElseThrow(()-> new ResourceNotFoundException("Account","customerId",customer.getCustomerId().toString()));

      CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer,new CustomerDto());
      customerDto.setAccountDto(AccountMapper.mapToAccountDto(accounts,new AccountDto()));
      return customerDto;

    }

    @Override
    @Transactional
    public boolean updateAccount(CustomerDto customerDto) {
        boolean isUpdated = false;
        AccountDto accountDto = customerDto.getAccountDto();
        if (accountDto != null) {
             Accounts accounts = accountRepository.findById(accountDto.getAccountNumber()).orElseThrow(()-> new ResourceNotFoundException(
                     "Accounts","AccountNumber",accountDto.getAccountNumber().toString()
             ));

             AccountMapper.mapToAccounts(accountDto,accounts);
             accountRepository.save(accounts);

             long customerId = accounts.getCustomerId();
          Customer updateCustomer = customerRepository.findById(customerId)
                    .orElseThrow(()-> new ResourceNotFoundException("Customer","CustomerID",String.valueOf( customerId))
                    );

           CustomerMapper.mapToCustomer(customerDto, updateCustomer);
            customerRepository.save(updateCustomer);

            isUpdated = true;
        }
         return isUpdated;
    }

    @Override
    public boolean deleteAccount(String mobileNumber) {
      Customer customer =  customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(()-> new ResourceNotFoundException("Customer","mobileNumber",mobileNumber));

      accountRepository.deleteByCustomerId(customer.getCustomerId());
      customerRepository.deleteById(customer.getCustomerId());
      return true;
    }
}

