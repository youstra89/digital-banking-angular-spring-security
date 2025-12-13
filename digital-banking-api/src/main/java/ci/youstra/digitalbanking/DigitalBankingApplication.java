package ci.youstra.digitalbanking;

import ci.youstra.digitalbanking.dtos.bankAccount.BankAccountDTO;
import ci.youstra.digitalbanking.dtos.bankAccount.CurrentBankAccountDTO;
import ci.youstra.digitalbanking.dtos.bankAccount.SavingBankAccountDTO;
import ci.youstra.digitalbanking.dtos.customer.CreateCustomerDTO;
import ci.youstra.digitalbanking.dtos.customer.CustomerDTO;
import ci.youstra.digitalbanking.exceptions.CustomerNotFoundException;
import ci.youstra.digitalbanking.repository.CustomerRepository;
import ci.youstra.digitalbanking.service.AccountOperationService;
import ci.youstra.digitalbanking.service.BankAccountService;
import ci.youstra.digitalbanking.service.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.List;
import java.util.stream.Stream;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class DigitalBankingApplication {

    public static void main(String[] args) {
        SpringApplication.run(DigitalBankingApplication.class, args);
    }


    @Bean
    CommandLineRunner commandLineRunner(BankAccountService bankAccountService, CustomerService customerService, AccountOperationService accountOperationService, CustomerRepository customerRepository){
        return args -> {
            long nbCustomers = customerRepository.count();

            if(nbCustomers == 0){
                Stream.of("Hassan","Imane","Mohamed").forEach(name->{
                    CreateCustomerDTO customer = new CreateCustomerDTO();
                    customer.setName(name);
                    customer.setEmail(name+"@gmail.com");
                    customerService.saveCustomer(customer);
                });

                customerService.listCustomers().forEach(customer->{
                    try {
                        bankAccountService.saveCurrentBankAccount(Math.random()*90000,9000,customer.getId());
                        bankAccountService.saveSavingBankAccount(Math.random()*120000,5.5,customer.getId());
                    } catch (CustomerNotFoundException e) {
                        e.printStackTrace();
                    }
                });

                List<BankAccountDTO> bankAccounts = bankAccountService.bankAccountList();
                for (BankAccountDTO bankAccount:bankAccounts){
                    for (int i = 0; i <10 ; i++) {
                        Long accountId;
                        if(bankAccount instanceof SavingBankAccountDTO){
                            accountId=((SavingBankAccountDTO) bankAccount).getId();
                        } else{
                            accountId=((CurrentBankAccountDTO) bankAccount).getId();
                        }
                        accountOperationService.credit(accountId,10000+Math.random()*120000,"Credit");
                        accountOperationService.debit(accountId,1000+Math.random()*9000,"Debit");
                    }
                }
            }
        };
    }
}
