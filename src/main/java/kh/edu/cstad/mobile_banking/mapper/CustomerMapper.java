package kh.edu.cstad.mobile_banking.mapper;

import kh.edu.cstad.mobile_banking.domain.Customer;
import kh.edu.cstad.mobile_banking.dto.CreateCustomerRequest;
import kh.edu.cstad.mobile_banking.dto.CustomerResponse;
import kh.edu.cstad.mobile_banking.dto.UpdateCustomerRequest;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface CustomerMapper {

    // Partially update
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toCustomerPartially(UpdateCustomerRequest updateCustomerRequest,
                             @MappingTarget Customer customer);

    // DTO -> Model
    // Model -> DTO
    // return type is converted | target data
    // parameter is source data
    CustomerResponse fromCustomer(Customer customer);

    @Mapping(source = "customerSegment", target = "customerSegment.segment")
    Customer toCustomer(CreateCustomerRequest createCustomerRequest);
}
