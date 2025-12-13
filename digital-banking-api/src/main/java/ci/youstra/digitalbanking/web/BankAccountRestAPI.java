package ci.youstra.digitalbanking.web;

import ci.youstra.digitalbanking.dtos.accountOperation.AccountHistoryDTO;
import ci.youstra.digitalbanking.dtos.accountOperation.AccountOperationDTO;
import ci.youstra.digitalbanking.dtos.bankAccount.BankAccountDTO;
import ci.youstra.digitalbanking.dtos.bankAccount.CreateBankAccountDTO;
import ci.youstra.digitalbanking.exceptions.BankAccountNotFoundException;
import ci.youstra.digitalbanking.service.BankAccountService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@AllArgsConstructor
public class BankAccountRestAPI {
    private final BankAccountService bankAccountService;

    @PostMapping("/accounts")
    public void getBankAccount(@RequestBody CreateBankAccountDTO request) {
        bankAccountService.createBankAccount(request);
    }

    @PutMapping("/accounts/{id}")
    public void getBankAccount(@PathVariable Long id, @RequestBody CreateBankAccountDTO request) {
        bankAccountService.updateBankAccount(id, request);
    }

    @GetMapping("/accounts/{accountId}")
    public BankAccountDTO getBankAccount(@PathVariable Long accountId) throws BankAccountNotFoundException {
        return bankAccountService.getBankAccount(accountId);
    }
    @GetMapping("/accounts")
    public List<BankAccountDTO> listAccounts(){
        return bankAccountService.bankAccountList();
    }

    @GetMapping("/accounts/{accountId}/operations")
    public List<AccountOperationDTO> getAccountHistory(@PathVariable Long accountId){
        return bankAccountService.accountHistory(accountId);
    }

    @GetMapping("/accounts/{accountId}/pageOperations")
    public AccountHistoryDTO getAccountHistoryPageable(
            @PathVariable Long accountId,
            @RequestParam(name="page", defaultValue = "0") int page,
            @RequestParam(name="size", defaultValue = "5") int size) throws BankAccountNotFoundException {
        return bankAccountService.getAccountHistory(accountId,page,size);
    }
}
