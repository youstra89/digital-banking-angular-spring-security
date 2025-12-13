package ci.youstra.digitalbanking.dtos.bankAccount;

import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@MappedSuperclass
@AllArgsConstructor
@NoArgsConstructor
public class CreateBankAccountDTO {
    private double balance;
    private Long customerId;
    private double overDraft;
    private double interestRate;
    private String type;
}
