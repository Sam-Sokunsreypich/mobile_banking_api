package kh.edu.cstad.mobile_banking.service.impl;

import kh.edu.cstad.mobile_banking.domain.Account;
import kh.edu.cstad.mobile_banking.domain.Customer;
import kh.edu.cstad.mobile_banking.dto.AccountResponse;
import kh.edu.cstad.mobile_banking.dto.CreateAccountRequest;
import kh.edu.cstad.mobile_banking.dto.UpdateAccountRequest;
import kh.edu.cstad.mobile_banking.mapper.AccountMapper;
import kh.edu.cstad.mobile_banking.repository.AccountRepository;
import kh.edu.cstad.mobile_banking.repository.CustomerRepository;
import kh.edu.cstad.mobile_banking.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountMapper accountMapper;

    @Override
    public AccountResponse createAccount(CreateAccountRequest createAccountRequest) {

        if(accountRepository.existsByAccountNumber(createAccountRequest.accountNumber())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Account number already exists");
        }

        if(!customerRepository.existsById(createAccountRequest.customerId())){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer id does not exist");
        }

        Account account = accountMapper.toAccount(createAccountRequest);
        account.setDeleted(false);
        accountRepository.save(account);

        return accountMapper.fromAccount(account);
    }

    @Override
    public List<AccountResponse> findAllAccounts() {

        List<Account> accounts = accountRepository.findAll();
        List<AccountResponse> accountResponses = accounts.stream().map(account -> accountMapper.fromAccount(account))
                .toList();
        return accountResponses;
    }

    @Override
    public AccountResponse findAccountByAccountNumber(String accountNumber) {

        return accountRepository.findByAccountNumber(accountNumber)
                .map(account -> accountMapper.fromAccount(account))
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));
    }

    @Override
    public void deleteAccountByAccountNumber(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NO_CONTENT,"Account not found"));

        accountRepository.delete(account);
    }

    @Override
    public AccountResponse updateAccountByAccountNumber(String accountNumber, UpdateAccountRequest updateAccountRequest) {


        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Account not found"));
        accountMapper.toAccountPartially(updateAccountRequest,account);

        accountRepository.save(account);

        return accountMapper.fromAccount(account);
    }
}
