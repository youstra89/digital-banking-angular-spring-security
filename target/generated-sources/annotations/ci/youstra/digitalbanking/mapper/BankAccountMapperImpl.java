package ci.youstra.digitalbanking.mapper;

import ci.youstra.digitalbanking.dtos.accountOperation.AccountOperationDTO;
import ci.youstra.digitalbanking.dtos.bankAccount.CurrentBankAccountDTO;
import ci.youstra.digitalbanking.dtos.bankAccount.SavingBankAccountDTO;
import ci.youstra.digitalbanking.dtos.customer.CustomerDTO;
import ci.youstra.digitalbanking.entity.AccountOperation;
import ci.youstra.digitalbanking.entity.CurrentAccount;
import ci.youstra.digitalbanking.entity.Customer;
import ci.youstra.digitalbanking.entity.SavingAccount;
import java.time.LocalDate;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-27T19:06:17+0000",
    comments = "version: 1.6.0, compiler: javac, environment: Java 21.0.4 (Eclipse Adoptium)"
)
@Component
public class BankAccountMapperImpl implements BankAccountMapper {

    @Override
    public SavingBankAccountDTO fromSavingBankAccount(SavingAccount savingAccount) {
        if ( savingAccount == null ) {
            return null;
        }

        SavingBankAccountDTO.SavingBankAccountDTOBuilder<?, ?> savingBankAccountDTO = SavingBankAccountDTO.builder();

        savingBankAccountDTO.interestRate( savingAccount.getInterestRate() );
        savingBankAccountDTO.id( savingAccount.getId() );
        savingBankAccountDTO.balance( savingAccount.getBalance() );
        if ( savingAccount.getCreatedAt() != null ) {
            savingBankAccountDTO.createdAt( savingAccount.getCreatedAt().toLocalDate() );
        }
        savingBankAccountDTO.status( savingAccount.getStatus() );
        savingBankAccountDTO.customer( customerToCustomerDTO( savingAccount.getCustomer() ) );

        savingBankAccountDTO.type( "SA" );

        return savingBankAccountDTO.build();
    }

    @Override
    public SavingAccount fromSavingBankAccountDTO(SavingBankAccountDTO savingBankAccountDTO) {
        if ( savingBankAccountDTO == null ) {
            return null;
        }

        SavingAccount.SavingAccountBuilder savingAccount = SavingAccount.builder();

        savingAccount.interestRate( savingBankAccountDTO.getInterestRate() );

        return savingAccount.build();
    }

    @Override
    public CurrentBankAccountDTO fromCurrentBankAccount(CurrentAccount currentAccount) {
        if ( currentAccount == null ) {
            return null;
        }

        CurrentBankAccountDTO.CurrentBankAccountDTOBuilder<?, ?> currentBankAccountDTO = CurrentBankAccountDTO.builder();

        currentBankAccountDTO.id( currentAccount.getId() );
        currentBankAccountDTO.balance( currentAccount.getBalance() );
        if ( currentAccount.getCreatedAt() != null ) {
            currentBankAccountDTO.createdAt( currentAccount.getCreatedAt().toLocalDate() );
        }
        currentBankAccountDTO.status( currentAccount.getStatus() );
        currentBankAccountDTO.customer( customerToCustomerDTO( currentAccount.getCustomer() ) );
        currentBankAccountDTO.overDraft( currentAccount.getOverDraft() );

        currentBankAccountDTO.type( "CA" );

        return currentBankAccountDTO.build();
    }

    @Override
    public CurrentAccount fromCurrentBankAccountDTO(CurrentBankAccountDTO currentBankAccountDTO) {
        if ( currentBankAccountDTO == null ) {
            return null;
        }

        CurrentAccount.CurrentAccountBuilder currentAccount = CurrentAccount.builder();

        currentAccount.overDraft( currentBankAccountDTO.getOverDraft() );

        return currentAccount.build();
    }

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

    protected CustomerDTO customerToCustomerDTO(Customer customer) {
        if ( customer == null ) {
            return null;
        }

        CustomerDTO customerDTO = new CustomerDTO();

        customerDTO.setId( customer.getId() );
        customerDTO.setEmail( customer.getEmail() );
        customerDTO.setName( customer.getName() );

        return customerDTO;
    }
}
