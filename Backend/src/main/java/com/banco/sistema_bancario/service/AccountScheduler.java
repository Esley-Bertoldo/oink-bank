
package com.banco.sistema_bancario.service;

import com.banco.sistema_bancario.entities.Account;
import com.banco.sistema_bancario.enums.AccountStatus;
import com.banco.sistema_bancario.repository.AccountRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Component
public class AccountScheduler {

    private final AccountRepository accountRepository;

    public AccountScheduler(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Scheduled(fixedRate = 60000)
    @Transactional
    public void closeExpiredAccounts() {

        LocalDateTime deadline = LocalDateTime.now(ZoneId.of("America/Sao_Paulo")).minusDays(7);

        List<Account> accounts = accountRepository
                .findByStatusAndDeactivationDateLessThanEqual(
                        AccountStatus.DEACTIVATED,
                        deadline
                );

        for (Account account : accounts) {
            account.setStatus(AccountStatus.CLOSED);
        }

        accountRepository.saveAll(accounts);
    }
}
