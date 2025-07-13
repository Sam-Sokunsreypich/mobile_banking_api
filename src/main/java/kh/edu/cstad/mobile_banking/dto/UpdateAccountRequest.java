package kh.edu.cstad.mobile_banking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import kh.edu.cstad.mobile_banking.domain.Customer;

public record UpdateAccountRequest(

        String accountNumber,

        Integer accountTypeId,

        Double balance,

        String currency,

        Integer customerId
) {
}
