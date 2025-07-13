package kh.edu.cstad.mobile_banking.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
//know your customer
public class KYC {
    @Id
//    @GeneratedValue(strategy = GenerationType.UUID)
    private Integer id;

    private String nationalCardId;
    private boolean isVerified;
    private boolean isDeleted;

    @OneToOne
    @MapsId
    @JoinColumn(name = "customer_id")
    private Customer customer;
}
