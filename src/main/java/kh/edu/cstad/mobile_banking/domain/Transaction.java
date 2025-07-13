package kh.edu.cstad.mobile_banking.domain;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "Tranctions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @ManyToOne
    @JoinColumn(name = "transaction_type_id" , nullable = false)
    private TransactionType transactionType;

    @ManyToOne
    @JoinColumn(name = "sender_account_type_id", nullable = false)
    private AccountType accountSenderType;

    @ManyToOne
    @JoinColumn(name = "receiver_account_type_id", nullable = false)
    private AccountType accountReceiverType;

    @Column(nullable = false)
    private Double amount;

    private String remark;
}
