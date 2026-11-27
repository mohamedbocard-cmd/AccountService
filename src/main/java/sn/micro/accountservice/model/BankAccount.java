package sn.micro.accountservice.model;

import jakarta.persistence.*;
import lombok.*;
import sn.micro.accountservice.enums.AccountType;

import java.util.Date;
@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BankAccount{
    @Id
    private String id;
    private Date createdAt;
    private Double balance;
    private String currency;
    @Enumerated(EnumType.STRING)
    private AccountType type;
    @ManyToOne
    private  Customer customer;
}
