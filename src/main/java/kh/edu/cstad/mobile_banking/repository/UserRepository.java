package kh.edu.cstad.mobile_banking.repository;

import kh.edu.cstad.mobile_banking.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByUsername(String username);
}

