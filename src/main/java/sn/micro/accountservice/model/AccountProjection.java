package sn.micro.accountservice.model;

import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.data.rest.core.config.Projection;
import sn.micro.accountservice.enums.AccountType;

import java.util.List;

@Projection(types = BankAccount.class,name = "p1")
public interface AccountProjection {
    @RestResource(path = "/byType")
     List<BankAccount> findByType(@Param("t")AccountType type);

    public String getId();
    public AccountType getType();
    public Double getBalance();
}
