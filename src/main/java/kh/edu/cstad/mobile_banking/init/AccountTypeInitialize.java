package kh.edu.cstad.mobile_banking.init;

import jakarta.annotation.PostConstruct;
import kh.edu.cstad.mobile_banking.domain.AccountType;
import kh.edu.cstad.mobile_banking.repository.AccountTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class AccountTypeInitialize {
    private final AccountTypeRepository accountTypeRepository;

    @PostConstruct
    public void init() {
        if(accountTypeRepository.count() == 0){
            AccountType payroll = new AccountType();
            payroll.setType("PAYROLL");

            AccountType saving = new AccountType();
            saving.setType("SAVING");

            AccountType junior = new AccountType();
            junior.setType("JUNIOR");

            accountTypeRepository.saveAll(List.of(payroll, saving, junior));
        }
    }
}
