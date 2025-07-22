package kh.edu.cstad.mobile_banking;

import kh.edu.cstad.mobile_banking.domain.AccountType;
import kh.edu.cstad.mobile_banking.domain.Customer;
import kh.edu.cstad.mobile_banking.domain.KYC;
//import kh.edu.cstad.mobile_banking.domain.SegmentType;
import kh.edu.cstad.mobile_banking.repository.AccountTypeRepository;
import kh.edu.cstad.mobile_banking.repository.CustomerRepository;
//import kh.edu.cstad.mobile_banking.repository.SegmentTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
@RequiredArgsConstructor
public class MobileBankingApiApplication implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final AccountTypeRepository accountTypeRepository;
//    private final SegmentTypeRepository segmentTypeRepository;

    @Override
    public void run(String... args) throws Exception {
//
//        if (!accountTypeRepository.existsByAccountType("Savings")) {
//            AccountType accountType = new AccountType();
//            accountType.setAccountType("Savings");
//            accountTypeRepository.save(accountType);
//            System.out.println("Default 'Savings' account type inserted.");
//        } else {
//            System.out.println("'Savings' account type already exists.");
//        }

//        KYC kyc = new KYC();
//        Customer customer = new Customer();
//
//        kyc.setDeleted(false);
//        kyc.setNationalCardId("1234567890");
//        kyc.setVerified(false);
//        kyc.setCustomer(customer);
//
//
//        customer.setFullName("John Doe");
//        customer.setEmail("john.doe@gmail.com");
//        customer.setGender("M");
//        customer.setPhoneNumber("1234567890");
//        customer.setDeleted(false);
//        customer.setKyc(kyc);
//        customer.setRemark("ABC");
//
//        customerRepository.save(customer);

//        List<SegmentType> segmentTypes = List.of(
//                new SegmentType().builder()
//                        .segmentType("Gold")
//                        .overLimit(50000.0)
//                        .build(),
//                new SegmentType().builder()
//                        .segmentType("Silver")
//                        .overLimit(10000.0)
//                        .build(),
//                new SegmentType().builder()
//                        .segmentType("Regular")
//                        .overLimit(5000.0)
//                        .build()
//
//        );
//        segmentTypeRepository.saveAll(segmentTypes);
    }
    public static void main(String[] args) {
        SpringApplication.run(MobileBankingApiApplication.class, args);
    }

}
