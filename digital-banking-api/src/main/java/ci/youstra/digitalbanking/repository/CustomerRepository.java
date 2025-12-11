package ci.youstra.digitalbanking.repository;

import ci.youstra.digitalbanking.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
