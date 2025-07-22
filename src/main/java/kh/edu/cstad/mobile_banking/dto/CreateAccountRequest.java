package kh.edu.cstad.mobile_banking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import kh.edu.cstad.mobile_banking.domain.AccountType;
import kh.edu.cstad.mobile_banking.domain.Customer;
import kh.edu.cstad.mobile_banking.util.CurrencyUtil;

import java.math.BigDecimal;

public record CreateAccountRequest(
        String actNo,
        String actName,
        CurrencyUtil actCurrency,
        BigDecimal balance,
        String phoneNumber,
        String accountType
) {
}
