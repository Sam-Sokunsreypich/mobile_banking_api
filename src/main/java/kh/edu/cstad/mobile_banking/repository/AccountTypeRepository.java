package kh.edu.cstad.mobile_banking.repository;

import kh.edu.cstad.mobile_banking.domain.AccountType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountTypeRepository extends JpaRepository<AccountType, Integer> {
//    boolean existsByAccountType (String accountType);
    Optional<AccountType> findByType(String accountType);
}
