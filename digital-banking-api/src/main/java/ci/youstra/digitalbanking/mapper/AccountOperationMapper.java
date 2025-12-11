package ci.youstra.digitalbanking.mapper;

import ci.youstra.digitalbanking.dtos.accountOperation.AccountOperationDTO;
import ci.youstra.digitalbanking.entity.AccountOperation;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccountOperationMapper {
    AccountOperationDTO fromAccountOperation(AccountOperation accountOperation);
}
