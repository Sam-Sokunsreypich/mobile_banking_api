package kh.edu.cstad.mobile_banking.dto;

import kh.edu.cstad.mobile_banking.domain.AccountType;

import java.math.BigDecimal;

public record AccountResponse(
        String actNo,
        String actName,
        String actCurrency,
        BigDecimal balance,
        String accountType,
        Boolean isHide
) {
}
