package kh.edu.cstad.mobile_banking.repository;

import kh.edu.cstad.mobile_banking.domain.CustomerSegment;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CustomerSegmentRepository extends CrudRepository<CustomerSegment, Integer> {
    Optional<CustomerSegment> findBySegment(String segment);
}
