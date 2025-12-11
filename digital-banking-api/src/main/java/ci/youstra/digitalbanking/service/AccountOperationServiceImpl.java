package ci.youstra.digitalbanking.service;

import ci.youstra.digitalbanking.entity.AccountOperation;
import ci.youstra.digitalbanking.entity.BankAccount;
import ci.youstra.digitalbanking.enums.OperationType;
import ci.youstra.digitalbanking.exceptions.BalanceNotSufficientException;
import ci.youstra.digitalbanking.exceptions.BankAccountNotFoundException;
import ci.youstra.digitalbanking.mapper.AccountOperationMapper;
import ci.youstra.digitalbanking.repository.AccountOperationRepository;
import ci.youstra.digitalbanking.repository.BankAccountRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Slf4j
@Service
@Transactional
@AllArgsConstructor
public class AccountOperationServiceImpl implements AccountOperationService {
    private BankAccountRepository bankAccountRepository;
    private AccountOperationRepository accountOperationRepository;
    private AccountOperationMapper dtoMapper;

    @Override
    public void debit(Long accountId, double amount, String description) throws BankAccountNotFoundException, BalanceNotSufficientException {
        BankAccount bankAccount=bankAccountRepository.findById(accountId)
                .orElseThrow(()->new BankAccountNotFoundException("BankAccount not found"));
        if(bankAccount.getBalance()<amount)
            throw new BalanceNotSufficientException("Balance not sufficient");
        AccountOperation accountOperation=new AccountOperation();
        accountOperation.setType(OperationType.DEBIT);
        accountOperation.setAmount(amount); accountOperation.setDescription(description);
        accountOperation.setOperationDate(LocalDateTime.now()); accountOperation.setBankAccount(bankAccount);
        accountOperationRepository.save(accountOperation); bankAccount.setBalance(bankAccount.getBalance()-amount);
        bankAccountRepository.save(bankAccount);
    }

    @Override
    public void credit(Long accountId, double amount, String description) throws BankAccountNotFoundException {
        BankAccount bankAccount=bankAccountRepository.findById(accountId)
                .orElseThrow(()->new BankAccountNotFoundException("BankAccount not found"));
        AccountOperation accountOperation=new AccountOperation();
        accountOperation.setType(OperationType.CREDIT);
        accountOperation.setAmount(amount);
        accountOperation.setDescription(description);
        accountOperation.setOperationDate(LocalDateTime.now());
        accountOperation.setBankAccount(bankAccount);
        accountOperationRepository.save(accountOperation);
        bankAccount.setBalance(bankAccount.getBalance()+amount);
        bankAccountRepository.save(bankAccount);
    }

    @Override
    public void transfer(Long accountIdSource, Long accountIdDestination, double amount) throws BankAccountNotFoundException, BalanceNotSufficientException {
        debit(accountIdSource, amount,"Transfer to "+accountIdDestination);
        credit(accountIdDestination, amount,"Transfer from "+accountIdSource);
    }

}
