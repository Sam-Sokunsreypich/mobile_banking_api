package kh.edu.cstad.mobile_banking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import kh.edu.cstad.mobile_banking.domain.AccountType;
import kh.edu.cstad.mobile_banking.domain.Customer;

public record CreateAccountRequest(
        @NotBlank(message = "Account number is required")
        String accountNumber,

        Integer accountTypeId,

        @NotNull(message="Balance is required" )
        Double balance,

        @NotBlank(message = "Currency is required")
        String currency,

        @NotNull(message = "Customer id is required")
        Integer customerId
) {
}
