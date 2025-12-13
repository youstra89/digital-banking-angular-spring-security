package ci.youstra.digitalbanking.mapper;

import ci.youstra.digitalbanking.dtos.customer.CreateCustomerDTO;
import ci.youstra.digitalbanking.dtos.customer.CustomerDTO;
import ci.youstra.digitalbanking.entity.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDTO toDto(Customer customer);
    Customer toEntity(CustomerDTO dto);
    Customer toEntity(CreateCustomerDTO dto);
}
