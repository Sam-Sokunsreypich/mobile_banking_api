package kh.edu.cstad.mobile_banking.domain;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "CustomerSegment")
public class CustomerSegment {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int customerSegmentId;

    @ManyToOne
    @JoinColumn(name = "segment_id")
    private SegmentType segmentType;

    @ManyToOne
    @JoinColumn(name = "cust_id")
    private Customer customer;
}
