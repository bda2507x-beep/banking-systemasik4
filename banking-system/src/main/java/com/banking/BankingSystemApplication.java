package com.banking;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.banking.model.Customer;
import com.banking.model.Account;
import com.banking.repository.CustomerRepository;
import com.banking.repository.AccountRepository;

@SpringBootApplication
public class BankingSystemApplication {
	public static void main(String[] args) {
		SpringApplication.run(BankingSystemApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(CustomerRepository customerRepository,
								  AccountRepository accountRepository) {
		return args -> {
			System.out.println("=== Creating test data ===");

			// Клиенты
			Customer customer1 = new Customer("John Doe", "john@email.com", "+1234567890");
			Customer customer2 = new Customer("Jane Smith", "jane@email.com", "+0987654321");

			customerRepository.save(customer1);
			customerRepository.save(customer2);

			// Счета
			Account account1 = new Account("ACC001", 1000.50, "SAVINGS");
			account1.setCustomer(customer1);

			Account account2 = new Account("ACC002", 2500.75, "CHECKING");
			account2.setCustomer(customer1);

			Account account3 = new Account("ACC003", 5000.00, "SAVINGS");
			account3.setCustomer(customer2);

			accountRepository.save(account1);
			accountRepository.save(account2);
			accountRepository.save(account3);

			System.out.println("Test data created: 2 customers, 3 accounts");
		};
	}
}