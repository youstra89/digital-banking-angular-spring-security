package ci.youstra.digitalbanking.dtos.accountOperation;

import lombok.Data;

import java.util.List;

@Data
public class AccountHistoryDTO {
    private Long accountId;
    private double balance;
    private String customerName;
    private int currentPage;
    private int totalPages;
    private int totalElement;
    private int pageSize;
    private List<AccountOperationDTO> accountOperationDTOS;
}
