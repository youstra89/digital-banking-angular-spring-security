package ci.youstra.digitalbanking.mapper;

import ci.youstra.digitalbanking.dtos.accountOperation.AccountOperationDTO;
import ci.youstra.digitalbanking.dtos.bankAccount.CurrentBankAccountDTO;
import ci.youstra.digitalbanking.dtos.bankAccount.SavingBankAccountDTO;
import ci.youstra.digitalbanking.entity.AccountOperation;
import ci.youstra.digitalbanking.entity.CurrentAccount;
import ci.youstra.digitalbanking.entity.SavingAccount;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BankAccountMapper {
    @Mapping(source = "interestRate", target = "interestRate")
    @Mapping(target = "type", constant = "SA")
    SavingBankAccountDTO fromSavingBankAccount(SavingAccount savingAccount);

    SavingAccount fromSavingBankAccountDTO(SavingBankAccountDTO savingBankAccountDTO);

    @Mapping(target = "type", constant = "CA")
    CurrentBankAccountDTO fromCurrentBankAccount(CurrentAccount currentAccount);

    CurrentAccount fromCurrentBankAccountDTO(CurrentBankAccountDTO currentBankAccountDTO);

    AccountOperationDTO fromAccountOperation(AccountOperation accountOperation);
}
