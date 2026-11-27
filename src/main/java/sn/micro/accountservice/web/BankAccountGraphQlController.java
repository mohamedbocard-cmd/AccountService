package sn.micro.accountservice.web;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import sn.micro.accountservice.DAO.BankAccountRepository;
import sn.micro.accountservice.DAO.CustomerRepository;
import sn.micro.accountservice.dto.BankAccountRequestDTO;
import sn.micro.accountservice.dto.BankAccountResponseDTO;
import sn.micro.accountservice.model.BankAccount;
import sn.micro.accountservice.model.Customer;
import sn.micro.accountservice.service.AccountService;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Controller
public class BankAccountGraphQlController implements sn.micro.accountservice.service.BankAccountGraphQlController {
    @Autowired
    private BankAccountRepository bankAccountRepository;

    private AccountService accountService;
    private CustomerRepository customerRepository;

    public BankAccountGraphQlController(AccountService accountService) {
        this.accountService = accountService;
    }

    @QueryMapping
    public List<BankAccount> accountsList() {
        return bankAccountRepository.findAll();
    }

    @QueryMapping
    public Optional<BankAccount> bankAccountById(@Argument String id) {
        return Optional.of(bankAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("BankAccount %s not found ", id))));
    }

    @MutationMapping
    public BankAccountResponseDTO addAccount(@Argument BankAccountRequestDTO bankAccount) {
        return accountService.addAccount(bankAccount);

    }

    @Override
    public BankAccountResponseDTO updateAccount(@Argument String id, @Argument BankAccountRequestDTO bankAccount) {
        return accountService.updateAccount(id,bankAccount);
    }
    @MutationMapping
    public Boolean deleteAccount(@Argument String id){
        bankAccountRepository.deleteById(id);
        return true;
    }
    @QueryMapping
    public List<Customer> customer(){
        return customerRepository.findAll();

    }


}
