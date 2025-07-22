package kh.edu.cstad.mobile_banking.controller;

import jakarta.validation.Valid;
import kh.edu.cstad.mobile_banking.dto.CreateCustomerRequest;
import kh.edu.cstad.mobile_banking.dto.CustomerResponse;
import kh.edu.cstad.mobile_banking.dto.UpdateCustomerRequest;
import kh.edu.cstad.mobile_banking.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PutMapping("kycs/{nationalCardId}")
    public void verifyKyc(@PathVariable("nationalCardId") String nationalCardId) {
        customerService.verifyKycByNationalCardId(nationalCardId);
    }


    @PutMapping("/{phoneNumber}")
    public void disableByPhoneNumber(@PathVariable String phoneNumber) {
        customerService.disableByPhoneNumber(phoneNumber);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{phoneNumber}")
    public void deleteByPhoneNumber(@PathVariable String phoneNumber) {
        customerService.DeleteByPhoneNumber(phoneNumber);
    }

    @PatchMapping("/{phoneNumber}")
    public CustomerResponse updateCustomer(@PathVariable String phoneNumber, @RequestBody UpdateCustomerRequest customerRequest) {
        return customerService.UpdateByPhoneNumber(phoneNumber, customerRequest);
    }

    @GetMapping
    public List<CustomerResponse> findAll() {
        return customerService.findAll();
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CustomerResponse createNew (@Valid @RequestBody CreateCustomerRequest
                                        createCustomerRequest){
        return customerService.createNew(createCustomerRequest);
    }

    @GetMapping("/{phoneNumber}")
    public CustomerResponse findByPhoneNumber(@PathVariable String phoneNumber){
        return customerService.findByPhoneNumber(phoneNumber);
    }

}
