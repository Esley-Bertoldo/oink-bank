
package com.banco.sistema_bancario.service;

import com.banco.sistema_bancario.dto.account.AccountResponseDTO;
import com.banco.sistema_bancario.dto.transfer.TransferStatementDTO;
import com.banco.sistema_bancario.entities.Account;
import com.banco.sistema_bancario.entities.Transfer;
import com.banco.sistema_bancario.enums.AccountStatus;
import com.banco.sistema_bancario.exception.BusinessException;
import com.banco.sistema_bancario.repository.AccountRepository;
import com.banco.sistema_bancario.repository.TransferRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    private final TransferRepository transferRepository;

    public AccountService(AccountRepository accountRepository, TransferRepository transferRepository) {
        this.accountRepository = accountRepository;
        this.transferRepository = transferRepository;
    }

    public AccountResponseDTO findByClientCpf(String cpf) {

        Account account = accountRepository.findByClient_Cpf(cpf)
                .orElseThrow(() -> new BusinessException(
                        "ACCOUNT_NOT_FOUND",
                        "Conta não encontrada.",
                        HttpStatus.NOT_FOUND
                ));

        return new AccountResponseDTO(
                account.getId(),
                account.getAccountNumber(),
                account.getAgency(),
                account.getBalance(),
                account.getStatus(),
                account.getOpeningDate()
        );
    }


    public List<TransferStatementDTO> getStatement(String cpf) {

        Account account = accountRepository.findByClient_Cpf(cpf)
                .orElseThrow(() -> new BusinessException(
                        "ACCOUNT_NOT_FOUND",
                        "Conta não encontrada.",
                        HttpStatus.NOT_FOUND
                ));

        List<Transfer> transfers =
                transferRepository
                        .findByOriginAccount_IdOrDestinationAccount_IdOrderByTransferDateDesc(
                                account.getId(),
                                account.getId()
                        );

        return transfers.stream()
                .map(transfer -> {

                    boolean sent = transfer.getOriginAccount()
                            .getId()
                            .equals(account.getId());

                    String type = sent ? "SENT" : "RECEIVED";

                    String otherClientName = sent ? transfer.getDestinationAccount().getClient().getName() : transfer.getOriginAccount().getClient().getName();

                    return new TransferStatementDTO(
                            transfer.getId(),
                            type,
                            transfer.getAmount(),
                            transfer.getDescription(),
                            transfer.getTransferDate(),
                            otherClientName
                    );
                }).toList();
    }


    @Transactional
    public void deactivateAccount(String cpf) {

        Account account = accountRepository.findByClient_Cpf(cpf)
                .orElseThrow(() -> new BusinessException(
                        "ACCOUNT_NOT_FOUND",
                        "Conta não encontrada.",
                        HttpStatus.NOT_FOUND
                ));

        if (account.getStatus() != AccountStatus.ACTIVE) {
            throw new BusinessException(
                    "ACCOUNT_NOT_ACTIVE",
                    "A conta não está ativa.",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (account.getBalance().compareTo(BigDecimal.ZERO) != 0) {
            throw new BusinessException(
                    "ACCOUNT_WITH_BALANCE",
                    "Não é possível desativar uma conta com saldo.",
                    HttpStatus.BAD_REQUEST
            );
        }

        account.setStatus(AccountStatus.DEACTIVATED);
        account.setDeactivationDate(LocalDateTime.now(ZoneId.of("America/Sao_Paulo")));

        accountRepository.save(account);
    }


    @Transactional
    public void reactivateAccount(String cpf) {

        Account account = accountRepository.findByClient_Cpf(cpf)
                .orElseThrow(() -> new BusinessException(
                        "ACCOUNT_NOT_FOUND",
                        "Conta não encontrada.",
                        HttpStatus.NOT_FOUND
                ));

        if (account.getStatus() != AccountStatus.DEACTIVATED) {
            throw new BusinessException(
                    "ACCOUNT_NOT_DEACTIVATED",
                    "A conta não está desativada.",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (account.getDeactivationDate() == null) {
            throw new BusinessException(
                    "INVALID_DEACTIVATION_DATE",
                    "Não foi possível identificar a data de desativação da conta.",
                    HttpStatus.CONFLICT
            );
        }

        LocalDateTime deadline = account.getDeactivationDate().plusDays(7);

        if (LocalDateTime.now(ZoneId.of("America/Sao_Paulo")).isAfter(deadline)) {
            throw new BusinessException(
                    "REACTIVATION_PERIOD_EXPIRED",
                    "O prazo de 7 dias para reativação da conta expirou.",
                    HttpStatus.CONFLICT
            );
        }

        account.setStatus(AccountStatus.ACTIVE);
        account.setDeactivationDate(null);

        accountRepository.save(account);
    }


}
