package ci.youstra.digitalbanking.web;


import ci.youstra.digitalbanking.dtos.dashboad.DashboardStats;
import ci.youstra.digitalbanking.entity.CurrentAccount;
import ci.youstra.digitalbanking.entity.SavingAccount;
import ci.youstra.digitalbanking.repository.AccountOperationRepository;
import ci.youstra.digitalbanking.repository.BankAccountRepository;
import ci.youstra.digitalbanking.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final CustomerRepository customerRepository;
    private final BankAccountRepository bankAccountRepository;
    private final AccountOperationRepository accountOperationRepository;

    @GetMapping("/stats")
    public DashboardStats getDashboardStats() {
        Integer totalClients = Math.toIntExact(customerRepository.count());
        Integer accountCountCA = bankAccountRepository.countByDiscriminatorValue(CurrentAccount.class);
        Double totalComptesCA = bankAccountRepository.sumByDiscriminatorValue(CurrentAccount.class);
        Integer accountCountSA = bankAccountRepository.countByDiscriminatorValue(SavingAccount.class);
        Double totalComptesSA = bankAccountRepository.sumByDiscriminatorValue(SavingAccount.class);
        Integer countOperations = Math.toIntExact(accountOperationRepository.count());
        Double totalOperations = accountOperationRepository.totalOperation();

        return DashboardStats.builder()
                .countOperations(countOperations)
                .totalOperations(totalOperations)
                .totalClients(totalClients)
                .accountCountCA(accountCountCA)
                .totalComptesCA(totalComptesCA)
                .accountCountSA(accountCountSA)
                .totalComptesSA(totalComptesSA)
                .totalCash(totalComptesCA + totalComptesSA)
                .build();
    }
}
