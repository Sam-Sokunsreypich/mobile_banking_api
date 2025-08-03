package kh.edu.cstad.mobile_banking.dto;

import lombok.Builder;

@Builder
public record MediaResponse(
        String name,
        String mineTypeFile,
        String uri,
        Long size
) {
}
