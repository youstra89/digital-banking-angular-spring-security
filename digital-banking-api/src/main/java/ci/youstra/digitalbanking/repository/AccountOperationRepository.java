package ci.youstra.digitalbanking.repository;

import ci.youstra.digitalbanking.entity.AccountOperation;
import ci.youstra.digitalbanking.entity.BankAccount;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AccountOperationRepository extends JpaRepository<AccountOperation, Long> {

    List<AccountOperation> findByBankAccountId(Long accountId);
    Page<AccountOperation> findByBankAccountId(Long accountId, Pageable pageable);

    @Query("SELECT SUM(a.bankAccount.balance) FROM AccountOperation a")
    Double totalOperation();
}
