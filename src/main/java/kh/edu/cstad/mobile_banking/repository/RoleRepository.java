package kh.edu.cstad.mobile_banking.repository;

import kh.edu.cstad.mobile_banking.domain.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Integer> {
}
