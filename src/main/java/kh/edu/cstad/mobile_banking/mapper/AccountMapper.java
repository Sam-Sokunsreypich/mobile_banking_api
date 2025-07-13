package kh.edu.cstad.mobile_banking.mapper;

import kh.edu.cstad.mobile_banking.domain.Account;
import kh.edu.cstad.mobile_banking.domain.Customer;
import kh.edu.cstad.mobile_banking.dto.AccountResponse;
import kh.edu.cstad.mobile_banking.dto.CreateAccountRequest;
import kh.edu.cstad.mobile_banking.dto.UpdateAccountRequest;
import kh.edu.cstad.mobile_banking.dto.UpdateCustomerRequest;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface AccountMapper {
    AccountResponse fromAccount(Account account);
    Account toAccount(CreateAccountRequest createAccountRequest);

    //Partially update
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toAccountPartially(UpdateAccountRequest updateAccountRequest, @MappingTarget Account account);
}
