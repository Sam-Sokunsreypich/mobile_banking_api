package kh.edu.cstad.mobile_banking.dto;

import kh.edu.cstad.mobile_banking.domain.AccountType;

public record AccountResponse(
        Double balance,
        String currency
) {
}
