package kh.edu.cstad.mobile_banking.repository;

import kh.edu.cstad.mobile_banking.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {



//    Optional<Customer> findCustomerByNationalCardId(String nationalCardId);


    List<Customer> findByIsDeletedFalse();

    //JPQL
    @Modifying
    @Query(value = """
        UPDATE Customer c
        SET c.isDeleted = TRUE
        WHERE c.phoneNumber = :phoneNumber
""")
    void disableByPhoneNumber(String phoneNumber);

    @Query("""
    SELECT EXISTS (SELECT c.id FROM Customer c
    WHERE c.phoneNumber = :phoneNumber)

""")
            boolean isExistsByPhoneNumber(String phoneNumber);

    //select * from customers where phone_number = ?1
    Optional<Customer> findByPhoneNumber(String phoneNumber);

    boolean existsByEmail(String email);
    boolean existsByPhoneNumber(String phoneNumber);

    Optional<Customer> findByPhoneNumberAndIsDeletedFalse(String phoneNumber);

}
