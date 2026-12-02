
package com.banco.sistema_bancario.service;

import com.banco.sistema_bancario.dto.user.UserLoginDTO;
import com.banco.sistema_bancario.dto.user.UserResponseDTO;
import com.banco.sistema_bancario.entities.Account;
import com.banco.sistema_bancario.entities.Client;
import com.banco.sistema_bancario.entities.User;
import com.banco.sistema_bancario.enums.AccountStatus;
import com.banco.sistema_bancario.exception.BusinessException;
import com.banco.sistema_bancario.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponseDTO login(UserLoginDTO dto) {

        User user = userRepository.findByClient_Cpf(dto.getCpf())
                .orElseThrow(() -> new BusinessException(
                        "INVALID_CREDENTIALS",
                        "CPF ou senha inválidos.",
                        HttpStatus.UNAUTHORIZED
                ));

        if (!user.getPassword().equals(dto.getPassword())) {
            throw new BusinessException(
                    "INVALID_CREDENTIALS",
                    "CPF ou senha inválidos.",
                    HttpStatus.UNAUTHORIZED
            );
        }

        Client client = user.getClient();
        Account account = client.getAccount();

        if (account.getStatus() == AccountStatus.CLOSED) {
            throw new BusinessException(
                    "ACCOUNT_CLOSED",
                    "Esta conta foi encerrada e não permite mais acesso.",
                    HttpStatus.FORBIDDEN
            );
        }

        return new UserResponseDTO(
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
