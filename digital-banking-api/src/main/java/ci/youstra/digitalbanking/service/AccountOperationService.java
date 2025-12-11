package ci.youstra.digitalbanking.service;

import ci.youstra.digitalbanking.exceptions.BalanceNotSufficientException;
import ci.youstra.digitalbanking.exceptions.BankAccountNotFoundException;

public interface AccountOperationService {

    void debit(Long accountId, double amount, String description) throws BankAccountNotFoundException,
            BalanceNotSufficientException;
    void credit(Long accountId, double amount, String description) throws BankAccountNotFoundException;
    void transfer(Long accountIdSource, Long accountIdDestination, double amount) throws
            BankAccountNotFoundException, BalanceNotSufficientException;
}
