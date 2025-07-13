package kh.edu.cstad.mobile_banking.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Generated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name ="AccountTypes")
public class AccountType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String accountType;

//    @Column(nullable = false)
//    private Double balance;

    @OneToMany(mappedBy = "accountType")
    private List<Account> accounts;

}
