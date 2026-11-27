package sn.micro.accountservice.dto;
import lombok.*;
import sn.micro.accountservice.enums.AccountType;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter @Builder
public class BankAccountRequestDTO {
    private Double balance;
    private String currency;
    private AccountType type;
}
