package kh.edu.cstad.mobile_banking.mapper;

import kh.edu.cstad.mobile_banking.domain.Account;
import kh.edu.cstad.mobile_banking.domain.Customer;
import kh.edu.cstad.mobile_banking.dto.AccountResponse;
import kh.edu.cstad.mobile_banking.dto.CreateAccountRequest;
import kh.edu.cstad.mobile_banking.dto.UpdateAccountRequest;
import kh.edu.cstad.mobile_banking.dto.UpdateCustomerRequest;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AccountMapper {
    @Mapping(target = "actCurrency", ignore = true)
    @Mapping(target = "accountType", ignore = true)
    Account toAccount(CreateAccountRequest createAccountRequest);

    @Mapping(source = "accountType.type", target = "accountType")
    AccountResponse fromAccount(Account account);
    //Partially update
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toAccountPartially(UpdateAccountRequest updateAccountRequest, @MappingTarget Account account);
}
