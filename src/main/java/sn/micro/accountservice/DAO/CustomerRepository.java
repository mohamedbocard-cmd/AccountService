package sn.micro.accountservice.DAO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.micro.accountservice.model.Customer;
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
