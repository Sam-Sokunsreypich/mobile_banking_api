package kh.edu.cstad.mobile_banking.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import kh.edu.cstad.mobile_banking.domain.SegmentType;

public record CreateCustomerRequest(

        @NotBlank(message = "Full name is required")
        String fullName,

        @NotBlank(message = "Gender is required")
        String gender,

        String email,
        String phoneNumber,
        String remark,

        @NotBlank(message = "National is required")
        String nationalCardId,

        @NotBlank(message = "Segment is required")
        String segmentType
) {
}
