package sn.micro.accountservice.web;

import org.springframework.web.bind.annotation.*;
import sn.micro.accountservice.DAO.BankAccountRepository;
import sn.micro.accountservice.dto.BankAccountRequestDTO;
import sn.micro.accountservice.dto.BankAccountResponseDTO;
import sn.micro.accountservice.model.BankAccount;
import sn.micro.accountservice.service.AccountService;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class AccountRestcontroller {

    private final BankAccountRepository bankAccountRepository;

    private final AccountService accountService;

    public AccountRestcontroller(BankAccountRepository bankAccountRepository, AccountService accountService) {
        this.bankAccountRepository = bankAccountRepository;
        this.accountService = accountService;
    }

    @GetMapping(value = "/bankAccounts")
    public List<BankAccount> bankAccounts() {
        return bankAccountRepository.findAll();
    }

    /// pour consulter le compte via ID
    @GetMapping(value = "/bankAccounts/{id}")
    public BankAccount bankAccount(@PathVariable String id) {
        return bankAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(String.format("Account %s not found", id)));

    }

    @PostMapping(value = "/bankAccounts")
    public BankAccountResponseDTO save(@RequestBody BankAccountRequestDTO bankAccountRequestDTO) {
        return accountService.addAccount(bankAccountRequestDTO);

    }

    @PutMapping(value = "/bankAccounts/{id}")
    public BankAccount update(@RequestBody BankAccount bankAccount, @PathVariable String id) {
        BankAccount bank = bankAccountRepository.findById(id).orElseThrow();
        if (bankAccount != null) bank.setBalance(bankAccount.getBalance());
        if (bankAccount != null) bank.setCurrency(bankAccount.getCurrency());
        if (bankAccount != null) bank.setCreatedAt(new Date());
        if (bankAccount != null) bank.setType(bankAccount.getType());
        return bankAccountRepository.save(bank);


}
    @DeleteMapping(value = "/bankAccounts/{id}")
    public void delete(@PathVariable String id) {
         bankAccountRepository.deleteById(id);
    }

}