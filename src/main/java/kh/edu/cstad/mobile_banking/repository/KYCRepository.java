package kh.edu.cstad.mobile_banking.repository;

import kh.edu.cstad.mobile_banking.domain.KYC;
import org.springframework.data.repository.CrudRepository;

public interface KYCRepository
extends CrudRepository<KYC, Integer> {
    boolean existsByNationalCardId(String nationalCardId);
}
