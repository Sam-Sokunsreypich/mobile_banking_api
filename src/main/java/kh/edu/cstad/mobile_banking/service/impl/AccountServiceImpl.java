package kh.edu.cstad.mobile_banking.service.impl;

import kh.edu.cstad.mobile_banking.domain.Account;
import kh.edu.cstad.mobile_banking.domain.AccountType;
import kh.edu.cstad.mobile_banking.domain.Customer;
import kh.edu.cstad.mobile_banking.dto.AccountResponse;
import kh.edu.cstad.mobile_banking.dto.CreateAccountRequest;
import kh.edu.cstad.mobile_banking.dto.UpdateAccountRequest;
import kh.edu.cstad.mobile_banking.mapper.AccountMapper;
import kh.edu.cstad.mobile_banking.repository.AccountRepository;
import kh.edu.cstad.mobile_banking.repository.AccountTypeRepository;
import kh.edu.cstad.mobile_banking.repository.CustomerRepository;
import kh.edu.cstad.mobile_banking.service.AccountService;
import kh.edu.cstad.mobile_banking.util.CurrencyUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountMapper accountMapper;
    private final AccountTypeRepository accountTypeRepository;

    @Override
    public AccountResponse createAccount(CreateAccountRequest createAccountRequest) {


        Customer customer = customerRepository
                .findByPhoneNumber(createAccountRequest.phoneNumber())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Customer phone number not found"));

        AccountType accountType = accountTypeRepository
                .findByType(createAccountRequest.accountType())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Account type not found"));

        Account account = accountMapper.toAccount(createAccountRequest);
        account.setAccountType(accountType);
        account.setCustomer(customer);

        if (account.getActNo().isBlank()) { // Auto generate
            String actNo;
            do {
                actNo = String.format("%09d", new Random().nextInt(1_000_000_000)); // Max: 999,999,999
            } while (accountRepository.existsByActNo(actNo));
            account.setActNo(actNo);
        } else { // From DTO, check validation actNo
            if (accountRepository.existsByActNo(account.getActNo())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT,
                        "Account number already exists");
            }
        }

        account.setIsHide(false);
        account.setIsDeleted(false);
        account.setActCurrency(createAccountRequest.actCurrency().name());

        if (account.getCustomer().getCustomerSegment().getSegment().equals("REGULAR")) {
            account.setOverLimit(BigDecimal.valueOf(5000));
        } else if (account.getCustomer().getCustomerSegment().getSegment().equals("SILVER")) {
            account.setOverLimit(BigDecimal.valueOf(50000));
        } else {
            account.setOverLimit(BigDecimal.valueOf(100000));
        }

        // Validate balance
        switch (createAccountRequest.actCurrency()) {
            case CurrencyUtil.DOLLAR -> {
                if (createAccountRequest.balance().compareTo(BigDecimal.TEN) < 0) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Balance must be greater than 10 dollars");
                }
            }
            case CurrencyUtil.RIEL -> {
                if (createAccountRequest.balance().compareTo(BigDecimal.valueOf(40000)) < 0) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Balance must be greater than 40000 riels");
                }
            }
            default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Currency is not available");
        }

        account = accountRepository.save(account);

        return accountMapper.fromAccount(account);
    }

    @Override
    public List<AccountResponse> findAllAccounts() {

        List<Account> accounts = accountRepository.findAll();
        List<AccountResponse> accountResponses = accounts
                .stream()
                .map(account -> accountMapper.fromAccount(account))
                .toList();
        return accountResponses;
    }

    @Override
    public AccountResponse findAccountByAccountNumber(String accountNumber) {

        return accountRepository.findByActNo(accountNumber)
                .map(account -> accountMapper.fromAccount(account))
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));
    }

    @Override
    public void deleteAccountByAccountNumber(String accountNumber) {
        Account account = accountRepository.findByActNo(accountNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NO_CONTENT,"Account not found"));

        accountRepository.delete(account);
    }

    @Override
    public AccountResponse updateAccountByAccountNumber(String accountNumber, UpdateAccountRequest updateAccountRequest) {


        Account account = accountRepository.findByActNo(accountNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));
        accountMapper.toAccountPartially(updateAccountRequest,account);

        accountRepository.save(account);

        return accountMapper.fromAccount(account);
    }
}
