package kh.edu.cstad.mobile_banking.repository;

import kh.edu.cstad.mobile_banking.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository
        extends JpaRepository<Account, Integer> {

    Optional<Account> findByActNo(String actNo);

    boolean existsByActNo(String accountNumber);
}
