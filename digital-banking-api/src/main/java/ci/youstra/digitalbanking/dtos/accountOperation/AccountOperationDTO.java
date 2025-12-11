package ci.youstra.digitalbanking.dtos.accountOperation;

import ci.youstra.digitalbanking.enums.OperationType;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AccountOperationDTO {
    private Long id;
    private LocalDate operationDate;
    private double amount;
    private OperationType type;
    private String description;
}
