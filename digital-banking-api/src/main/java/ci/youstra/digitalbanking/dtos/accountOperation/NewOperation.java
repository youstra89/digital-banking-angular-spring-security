package ci.youstra.digitalbanking.dtos.accountOperation;

import lombok.Data;

@Data
public class NewOperation {
    private Long accountId;
    private double amount;
    private String description;
}
