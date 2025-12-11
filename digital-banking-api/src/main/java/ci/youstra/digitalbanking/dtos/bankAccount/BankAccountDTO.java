package ci.youstra.digitalbanking.dtos.bankAccount;

import ci.youstra.digitalbanking.dtos.customer.CustomerDTO;
import ci.youstra.digitalbanking.enums.AccountStatus;
import jakarta.persistence.MappedSuperclass;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Getter
@Setter
@SuperBuilder
@MappedSuperclass
@AllArgsConstructor
@NoArgsConstructor
public class BankAccountDTO {
    private Long id;
    private double balance;
    private LocalDate createdAt;
    private AccountStatus status;
    private CustomerDTO customer;
    private String type;
}
