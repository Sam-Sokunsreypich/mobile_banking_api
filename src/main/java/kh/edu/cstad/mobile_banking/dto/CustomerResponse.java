package kh.edu.cstad.mobile_banking.dto;

import kh.edu.cstad.mobile_banking.domain.SegmentType;
import lombok.Builder;

@Builder
public record CustomerResponse(
        String fullName,
        String gender,
        String email,
        SagmentTypeResponce segmentType
) {
}
