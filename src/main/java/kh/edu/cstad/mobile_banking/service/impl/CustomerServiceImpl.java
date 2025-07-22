package kh.edu.cstad.mobile_banking.service.impl;

import kh.edu.cstad.mobile_banking.domain.Customer;
import kh.edu.cstad.mobile_banking.domain.CustomerSegment;
import kh.edu.cstad.mobile_banking.domain.KYC;
//import kh.edu.cstad.mobile_banking.domain.SegmentType;
import kh.edu.cstad.mobile_banking.dto.CreateCustomerRequest;
import kh.edu.cstad.mobile_banking.dto.CustomerResponse;
import kh.edu.cstad.mobile_banking.dto.UpdateCustomerRequest;
import kh.edu.cstad.mobile_banking.mapper.CustomerMapper;
import kh.edu.cstad.mobile_banking.repository.CustomerRepository;
import kh.edu.cstad.mobile_banking.repository.CustomerSegmentRepository;
import kh.edu.cstad.mobile_banking.repository.KYCRepository;
//import kh.edu.cstad.mobile_banking.repository.SegmentTypeRepository;
import kh.edu.cstad.mobile_banking.service.CustomerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.repository.core.RepositoryCreationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
//    private final SegmentTypeRepository segmentTypeRepository;
    private final KYCRepository kycRepository;
    private final CustomerMapper customerMapper;
    private final CustomerSegmentRepository customerSegmentRepository;


    @Override
    public void verifyKycByNationalCardId(String nationalCardId) {
//        Customer customer = customerRepository.findCustomerByNationalCardId(nationalCardId)
//                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Phone Number Not Found"));
//
//        KYC kyc = customer.getKyc();
//        kyc.setIsVerified(true);
//        customerRepository.save(customer);
    }

    @Transactional
    @Override
    public void disableByPhoneNumber(String phoneNumber) {
        if(!customerRepository.isExistsByPhoneNumber(phoneNumber)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Phone number not found");
        }
        customerRepository.disableByPhoneNumber(phoneNumber);
    }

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

        // validate email
        if (customerRepository.existsByEmail(createCustomerRequest.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Email already exists!");
        }

        // Validate phone number
        if (customerRepository.existsByPhoneNumber(createCustomerRequest.phoneNumber())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Phone number already exists!");
        }

        // Validation national card id
        if (kycRepository.existsByNationalCardId(createCustomerRequest.nationalCardId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "National card ID already exists!");
        }

        // Validation customer segment
        CustomerSegment customerSegment = customerSegmentRepository
                .findBySegment(createCustomerRequest.customerSegment())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.CONFLICT,
                        "Customer segment not found!"));

        // Map data from DTO
        Customer customer = customerMapper.toCustomer(createCustomerRequest);

        // Prepare KYC of customer
        KYC kyc = new KYC();
        kyc.setNationalCardId(createCustomerRequest.nationalCardId());
        kyc.setIsVerified(false);
        kyc.setIsDeleted(false);
        kyc.setCustomer(customer);

        customer.setIsDeleted(false);
        customer.setAccounts(new ArrayList<>());
        customer.setCustomerSegment(customerSegment);
        customer.setKyc(kyc);

        log.info("Customer before save: {}", customer.getId());

        customer = customerRepository.save(customer);

        log.info("Customer before save: {}", customer.getId());

        return customerMapper.fromCustomer(customer);
    }

    @Override
    public List<CustomerResponse> findAll() {

        List<Customer> customers = customerRepository.findByIsDeletedFalse();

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
