package kh.edu.cstad.mobile_banking.controller;

import jakarta.validation.Valid;
import kh.edu.cstad.mobile_banking.dto.AccountResponse;
import kh.edu.cstad.mobile_banking.dto.CreateAccountRequest;
import kh.edu.cstad.mobile_banking.dto.UpdateAccountRequest;
import kh.edu.cstad.mobile_banking.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    AccountResponse createAccount(@Valid @RequestBody CreateAccountRequest createAccountRequest){
        return accountService.createAccount(createAccountRequest);
    }

    @GetMapping
    List<AccountResponse> findAllAccounts(){
        return accountService.findAllAccounts();
    }

    @GetMapping("/{accountNumber}")
    AccountResponse findAccountByAccountNumber(@PathVariable String accountNumber){
        return accountService.findAccountByAccountNumber(accountNumber);
    }

    @DeleteMapping("/{accountNumber}")
    void deleteAccountByAccountNumber(@PathVariable String accountNumber){
        accountService.deleteAccountByAccountNumber(accountNumber);
    }

    @PatchMapping("/{accountNumber}")
    AccountResponse updateAccountByAccountNumber(@PathVariable String accountNumber, @RequestBody UpdateAccountRequest updateAccountRequest){
        return  accountService.updateAccountByAccountNumber(accountNumber, updateAccountRequest);
    }




}
