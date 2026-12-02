package com.banco.sistema_bancario.dto.account;

import com.banco.sistema_bancario.enums.AccountStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AccountResponseDTO {

        private final Long id;
        private final String accountNumber;
        private final String agency;
        private final BigDecimal balance;
        private final AccountStatus status;
        private final LocalDateTime openingDate;

        public AccountResponseDTO(
                Long id,
                String accountNumber,
                String agency,
                BigDecimal balance,
                AccountStatus status,
                LocalDateTime openingDate) {

            this.id = id;
            this.accountNumber = accountNumber;
            this.agency = agency;
            this.balance = balance;
            this.status = status;
            this.openingDate = openingDate;
        }

        public Long getId() {
            return id;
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

        public LocalDateTime getOpeningDate() {
            return openingDate;
        }
}
