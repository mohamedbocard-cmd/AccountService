package sn.micro.accountservice.service;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sn.micro.accountservice.DAO.BankAccountRepository;
import sn.micro.accountservice.dto.BankAccountRequestDTO;
import sn.micro.accountservice.dto.BankAccountResponseDTO;
import sn.micro.accountservice.model.BankAccount;

import java.util.Date;
import java.util.UUID;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {
    private final BankAccountRepository bankAccountRepository;

    public AccountServiceImpl(BankAccountRepository bankAccountRepository) {
        this.bankAccountRepository = bankAccountRepository;
    }

    @Override
    public BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountRequestDTO) {
        BankAccount bankAcoount = BankAccount.builder()
                .id(UUID.randomUUID().toString())
                .createdAt(new Date())
                .balance(bankAccountRequestDTO.getBalance())
                .type(bankAccountRequestDTO.getType())
                .currency(bankAccountRequestDTO.getCurrency())
                .build();

        BankAccount savedBankAccount = bankAccountRepository.save(bankAcoount);
        BankAccountResponseDTO bankAccountResponseDTO = BankAccountResponseDTO.builder()
                .id(UUID.randomUUID().toString())
                .type(savedBankAccount.getType())
                .balance(savedBankAccount.getBalance())
                .createdAt(new Date())
                .currency(savedBankAccount.getCurrency())

                .build();
        return bankAccountResponseDTO;
    }

    @Override
    public BankAccountResponseDTO updateAccount(String id, BankAccountRequestDTO bankAccountRequestDTO) {
        BankAccount bankAcoount = BankAccount.builder()
                .id(id)
                .createdAt(new Date())
                .balance(bankAccountRequestDTO.getBalance())
                .type(bankAccountRequestDTO.getType())
                .currency(bankAccountRequestDTO.getCurrency())
                .build();

        BankAccount savedBankAccount = bankAccountRepository.save(bankAcoount);
        BankAccountResponseDTO bankAccountResponseDTO = BankAccountResponseDTO.builder()
                .id(UUID.randomUUID().toString())
                .type(savedBankAccount.getType())
                .balance(savedBankAccount.getBalance())
                .createdAt(new Date())
                .currency(savedBankAccount.getCurrency())

                .build();
        return bankAccountResponseDTO;
    }
}