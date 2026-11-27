package sn.micro.accountservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Data
@Getter
@Setter
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name")
    private String name;
    @OneToMany(mappedBy = "customer")
    private List<BankAccount> bankAccounts;
}
