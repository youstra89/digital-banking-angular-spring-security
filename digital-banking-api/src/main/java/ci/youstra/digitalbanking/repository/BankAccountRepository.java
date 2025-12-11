package ci.youstra.digitalbanking.repository;

import ci.youstra.digitalbanking.entity.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
}
