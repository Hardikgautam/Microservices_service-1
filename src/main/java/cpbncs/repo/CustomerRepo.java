package cpbncs.repo;

import cpbncs.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, Integer> {
    Optional<Customer> findByEmailId(String emailId);
    Boolean existsByEmailId(String emailId);
}