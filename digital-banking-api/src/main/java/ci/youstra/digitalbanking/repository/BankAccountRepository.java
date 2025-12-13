package ci.youstra.digitalbanking.repository;

import ci.youstra.digitalbanking.entity.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {

    @Query("SELECT COUNT(b) FROM BankAccount b WHERE TYPE(b) = :accountType")
    Integer countByDiscriminatorValue(@Param("accountType") Class<? extends BankAccount> accountType);

    @Query("SELECT SUM(b.balance) FROM BankAccount b WHERE TYPE(b) = :accountType")
    Double sumByDiscriminatorValue(@Param("accountType") Class<? extends BankAccount> accountType);
}
