package sn.micro.accountservice.service;

import org.springframework.graphql.data.method.annotation.Argument;
import sn.micro.accountservice.dto.BankAccountRequestDTO;
import sn.micro.accountservice.dto.BankAccountResponseDTO;

public interface AccountService  {

    public BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountRequestDTO);

    BankAccountResponseDTO updateAccount(@Argument String id, @Argument BankAccountRequestDTO bankAccountRequestDTO);


}
