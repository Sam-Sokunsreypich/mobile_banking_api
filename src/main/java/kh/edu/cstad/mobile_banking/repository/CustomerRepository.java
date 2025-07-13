package kh.edu.cstad.mobile_banking.repository;

import kh.edu.cstad.mobile_banking.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {


    //select * from customers where phone_number = ?1
    Optional<Customer> findByPhoneNumber(String phoneNumber);

    boolean existsByEmail(String email);
    boolean existsByPhoneNumber(String phoneNumber);

}
