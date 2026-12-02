
package com.banco.sistema_bancario.config;

import com.banco.sistema_bancario.entities.Account;
import com.banco.sistema_bancario.entities.Client;
import com.banco.sistema_bancario.entities.User;
import com.banco.sistema_bancario.repository.AccountRepository;
import com.banco.sistema_bancario.repository.ClientRepository;
import com.banco.sistema_bancario.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    private final ClientRepository clientRepository;
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;

    public TestConfig(
            ClientRepository clientRepository,
            UserRepository userRepository,
            AccountRepository accountRepository) {

        this.clientRepository = clientRepository;
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public void run(String... args) {

        if (clientRepository.count() > 0) {
            return;
        }

        createClient(
                "João Silva",
                "joao@email.com",
                "11111111111",
                "Maria Silva",
                "82999990001",
                "123456",
                "00000001-8",
                "15000.00"
        );

        createClient(
                "Pedro Santos",
                "pedro@email.com",
                "22222222222",
                "Ana Santos",
                "82999990002",
                "123456",
                "00000002-6",
                "8500.00"
        );

        createClient(
                "Lucas Oliveira",
                "lucas@email.com",
                "33333333333",
                "Carla Oliveira",
                "82999990003",
                "123456",
                "00000003-4",
                "2500.00"
        );
    }

    private void createClient(
            String name,
            String email,
            String cpf,
            String motherName,
            String mobileNumber,
            String password,
            String accountNumber,
            String balance) {

        Client client = new Client();

        client.setName(name);
        client.setEmail(email);
        client.setCpf(cpf);
        client.setBirthDate(LocalDate.of(1998, 5, 15));
        client.setMotherName(motherName);
        client.setMobileNumber(mobileNumber);

        clientRepository.save(client);

        User user = new User();
        user.setPassword(password);
        user.setClient(client);

        Account account = new Account(accountNumber, client);
        account.setBalance(new BigDecimal(balance));

        client.setUser(user);
        client.setAccount(account);

        userRepository.save(user);
        accountRepository.save(account);
    }
}
