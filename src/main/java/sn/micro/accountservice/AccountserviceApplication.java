package sn.micro.accountservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import sn.micro.accountservice.DAO.BankAccountRepository;
import sn.micro.accountservice.DAO.CustomerRepository;
import sn.micro.accountservice.enums.AccountType;
import sn.micro.accountservice.model.BankAccount;
import sn.micro.accountservice.model.Customer;

import java.util.Date;
import java.util.UUID;
import java.util.stream.Stream;

@SpringBootApplication
public class AccountserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountserviceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(CustomerRepository customerRepository,BankAccountRepository bankAccountRepository){
		return args -> {

			Stream.of("Mohamed", "Cheikhna","papa", "Assa","Marro", "maman").forEach(c->{
				Customer customer =Customer.builder()
						.name(c)
						.build();
				customerRepository.save(customer);
			});
			customerRepository.findAll().forEach(customer -> {
				for (int i = 0; i <10 ; i++) {
					BankAccount bankAcoount = BankAccount.builder()
							.id(UUID.randomUUID().toString())
							.type(Math.random()>0.5? AccountType.CURRENT_ACCOUNT:AccountType.SAVING_ACCOUNT)
							.balance(10000+Math.random() * 90000)
							.createdAt(new Date())
							.currency("CFA")
							.customer(customer)
							.build();
					bankAccountRepository.save(bankAcoount);


				}

			});

		};
	}

}
