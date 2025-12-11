package ci.youstra.digitalbanking.dtos.accountOperation;

import lombok.Data;

@Data
public class TransfertOperation {
    private Long sourceAccountId;
    private Long destinationAccountId;
    private double amount;
}
