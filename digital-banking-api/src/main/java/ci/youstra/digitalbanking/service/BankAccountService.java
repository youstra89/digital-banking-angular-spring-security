package ci.youstra.digitalbanking.service;

import ci.youstra.digitalbanking.dtos.accountOperation.AccountHistoryDTO;
import ci.youstra.digitalbanking.dtos.accountOperation.AccountOperationDTO;
import ci.youstra.digitalbanking.dtos.bankAccount.BankAccountDTO;
import ci.youstra.digitalbanking.dtos.bankAccount.CreateBankAccountDTO;
import ci.youstra.digitalbanking.dtos.bankAccount.CurrentBankAccountDTO;
import ci.youstra.digitalbanking.dtos.bankAccount.SavingBankAccountDTO;
import ci.youstra.digitalbanking.exceptions.BankAccountNotFoundException;
import ci.youstra.digitalbanking.exceptions.CustomerNotFoundException;

import java.util.List;

public interface BankAccountService {

    void createBankAccount(CreateBankAccountDTO request);
    void updateBankAccount(Long id, CreateBankAccountDTO request);
    CurrentBankAccountDTO saveCurrentBankAccount(double initialBalance, double overDraft, Long customerId) throws
            CustomerNotFoundException;
    SavingBankAccountDTO saveSavingBankAccount(double initialBalance, double interestRate, Long customerId) throws
            CustomerNotFoundException;
    BankAccountDTO getBankAccount(Long accountId) throws BankAccountNotFoundException;

    List<BankAccountDTO> bankAccountList();
    List<AccountOperationDTO> accountHistory(Long accountId);
    AccountHistoryDTO getAccountHistory(Long accountId, int page, int size) throws BankAccountNotFoundException;

}
