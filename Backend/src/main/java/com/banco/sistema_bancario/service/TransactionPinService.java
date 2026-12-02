
package com.banco.sistema_bancario.service;

import com.banco.sistema_bancario.entities.Account;
import com.banco.sistema_bancario.exception.BusinessException;
import com.banco.sistema_bancario.repository.AccountRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransactionPinService {

    private final AccountRepository accountRepository;

    public TransactionPinService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void registerTransactionPin(String originCpf, String pin) {

        Account account = accountRepository.findByClient_Cpf(originCpf)
                .orElseThrow(() -> new BusinessException(
                        "ACCOUNT_NOT_FOUND",
                        "Conta não encontrada.",
                        HttpStatus.NOT_FOUND
                ));

        if (account.getTransactionPin() != null) {
            throw new BusinessException(
                    "PIN_ALREADY_REGISTERED",
                    "Já existe um PIN cadastrado para esta conta.",
                    HttpStatus.CONFLICT
            );
        }

        account.setTransactionPin(pin);

        accountRepository.save(account);
    }
}
