package pl.wsb.bawialnia.customer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.bawialnia.customer.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}