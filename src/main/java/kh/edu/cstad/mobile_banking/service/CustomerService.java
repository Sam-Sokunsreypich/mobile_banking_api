package kh.edu.cstad.mobile_banking.service;

import kh.edu.cstad.mobile_banking.dto.CreateCustomerRequest;
import kh.edu.cstad.mobile_banking.dto.CustomerResponse;
import kh.edu.cstad.mobile_banking.dto.UpdateCustomerRequest;

import java.util.List;

public interface CustomerService {

    void verifyKycByNationalCardId(String nationalCardId);

    void disableByPhoneNumber(String phoneNumber);

    void DeleteByPhoneNumber(String phoneNumber);

    CustomerResponse UpdateByPhoneNumber(String phoneNumber, UpdateCustomerRequest updateCustomerRequest);

    CustomerResponse createNew(CreateCustomerRequest createCustomerRequest);

    List<CustomerResponse> findAll();

    CustomerResponse findByPhoneNumber(String phoneNumber);

}


