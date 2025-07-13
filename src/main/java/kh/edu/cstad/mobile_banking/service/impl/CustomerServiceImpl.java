package kh.edu.cstad.mobile_banking.service.impl;

import kh.edu.cstad.mobile_banking.domain.Customer;
import kh.edu.cstad.mobile_banking.dto.CreateCustomerRequest;
import kh.edu.cstad.mobile_banking.dto.CustomerResponse;
import kh.edu.cstad.mobile_banking.dto.UpdateCustomerRequest;
import kh.edu.cstad.mobile_banking.mapper.CustomerMapper;
import kh.edu.cstad.mobile_banking.repository.CustomerRepository;
import kh.edu.cstad.mobile_banking.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.repository.core.RepositoryCreationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Override
    public void DeleteByPhoneNumber(String phoneNumber) {
        Customer customer = customerRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Phone Number Not Found"));
        customerMapper.fromCustomer(customer);
        customerRepository.delete(customer);

    }

    @Override
    public CustomerResponse UpdateByPhoneNumber(String phoneNumber, UpdateCustomerRequest updateCustomerRequest) {

        Customer customer = customerRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
        customerMapper.toCustomerPartially(updateCustomerRequest,customer);
        customerRepository.save(customer);

        return customerMapper.fromCustomer(customer);
    }

    @Override
    public CustomerResponse createNew(CreateCustomerRequest createCustomerRequest) {

        //validate email
        if(customerRepository.existsByEmail(createCustomerRequest.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Customer already exists");
        };

        if(customerRepository.existsByPhoneNumber(createCustomerRequest.phoneNumber())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Phone number already exists");
        };

        Customer customer = customerMapper.toCustomer(createCustomerRequest);
        customer.setDeleted(false);
        customer.setAccountList(new ArrayList<>());

        log.info("Customer before save: {}", customer.getId());

        customer = customerRepository.save(customer);

        log.info("Customer after save: {}", customer.getId());

        return customerMapper.fromCustomer(customer);
    }

    @Override
    public List<CustomerResponse> findAll() {

        List<Customer> customers = customerRepository.findAll();

        return customers.stream()
                .map(customerMapper::fromCustomer)
                .toList();
    };

    @Override
    public CustomerResponse findByPhoneNumber(String phoneNumber) {


        return customerRepository.findByPhoneNumber(phoneNumber)
                .map(customerMapper::fromCustomer)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"phone number not found"));
    }
}
