package ci.youstra.digitalbanking.mapper;

import ci.youstra.digitalbanking.dtos.accountOperation.AccountOperationDTO;
import ci.youstra.digitalbanking.entity.AccountOperation;
import java.time.LocalDate;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-27T19:06:16+0000",
    comments = "version: 1.6.0, compiler: javac, environment: Java 21.0.4 (Eclipse Adoptium)"
)
@Component
public class AccountOperationMapperImpl implements AccountOperationMapper {

    @Override
    public AccountOperationDTO fromAccountOperation(AccountOperation accountOperation) {
        if ( accountOperation == null ) {
            return null;
        }

        AccountOperationDTO accountOperationDTO = new AccountOperationDTO();

        accountOperationDTO.setId( accountOperation.getId() );
        if ( accountOperation.getOperationDate() != null ) {
            accountOperationDTO.setOperationDate( accountOperation.getOperationDate().toLocalDate() );
        }
        accountOperationDTO.setAmount( accountOperation.getAmount() );
        accountOperationDTO.setType( accountOperation.getType() );
        accountOperationDTO.setDescription( accountOperation.getDescription() );

        return accountOperationDTO;
    }
}
