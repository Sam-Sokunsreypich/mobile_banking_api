package kh.edu.cstad.mobile_banking.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateCustomerRequest (

        String fullName,

        String gender,

        String email,
        String phoneNumber,
        String remark
){
}
