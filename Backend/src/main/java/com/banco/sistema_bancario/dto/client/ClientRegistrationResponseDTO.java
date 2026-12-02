
package com.banco.sistema_bancario.dto.client;

import com.banco.sistema_bancario.enums.AccountStatus;

import java.math.BigDecimal;

public class ClientRegistrationResponseDTO {

    private final Long id;
    private final String name;
    private final String motherName;
    private final String email;
    private final String cpf;
    private final String accountNumber;
    private final String agency;
    private final BigDecimal balance;
    private final AccountStatus status;

    public ClientRegistrationResponseDTO(
            Long id,
            String name,
            String motherName,
            String email,
            String cpf,
            String accountNumber,
            String agency,
            BigDecimal balance,
            AccountStatus status) {

        this.id = id;
        this.name = name;
        this.motherName = motherName;
        this.email = email;
        this.cpf = cpf;
        this.accountNumber = accountNumber;
        this.agency = agency;
        this.balance = balance;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getMotherName() {
        return motherName;
    }

    public String getEmail() {
        return email;
    }

    public String getCpf() {
        return cpf;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAgency() {
        return agency;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public AccountStatus getStatus() {
        return status;
    }
}
