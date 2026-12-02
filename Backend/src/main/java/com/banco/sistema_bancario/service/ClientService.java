package com.banco.sistema_bancario.service;

import com.banco.sistema_bancario.dto.client.ClientRegistrationRequestDTO;
import com.banco.sistema_bancario.dto.client.ClientRegistrationResponseDTO;
import com.banco.sistema_bancario.entities.Account;
import com.banco.sistema_bancario.entities.Client;
import com.banco.sistema_bancario.entities.User;
import com.banco.sistema_bancario.exception.BusinessException;
import com.banco.sistema_bancario.repository.AccountRepository;
import com.banco.sistema_bancario.repository.ClientRepository;
import com.banco.sistema_bancario.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClientService {

    private final ClientRepository clientRepository;
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;

    private final AccountNumberGenerator accountNumberGenerator;

    public ClientService(
            ClientRepository clientRepository,
            UserRepository userRepository,
            AccountRepository accountRepository, AccountNumberGenerator accountNumberGenerator) {

        this.clientRepository = clientRepository;
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.accountNumberGenerator = accountNumberGenerator;
    }


    @Transactional
    public ClientRegistrationResponseDTO register(ClientRegistrationRequestDTO dto) {

        if (clientRepository.existsByCpf(dto.getCpf())) {
            throw new BusinessException(
                    "CPF_ALREADY_EXISTS",
                    "Já existe um cliente cadastrado com este CPF.",
                    HttpStatus.CONFLICT
            );
        }

        if (clientRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException(
                    "EMAIL_ALREADY_EXISTS",
                    "Já existe um cliente cadastrado com este e-mail.",
                    HttpStatus.CONFLICT
            );
        }

        Client client = new Client(
                dto.getName(),
                dto.getEmail(),
                dto.getCpf(),
                dto.getBirthDate(),
                dto.getMotherName(),
                dto.getMobileNumber()
        );

        client = clientRepository.save(client);// utiliza diretamente a entidade retornada pelo repositório, já persistida e com o ID gerado

        User user = new User(dto.getPassword(), client);

        Account account = new Account(accountNumberGenerator.generate(client.getId()), client);

        client.setUser(user);
        client.setAccount(account);

        userRepository.save(user);
        accountRepository.save(account);

        return new ClientRegistrationResponseDTO(
                client.getId(),
                client.getName(),
                client.getMotherName(),
                client.getEmail(),
                client.getCpf(),
                account.getAccountNumber(),
                account.getAgency(),
                account.getBalance(),
                account.getStatus()
        );
    }
}
