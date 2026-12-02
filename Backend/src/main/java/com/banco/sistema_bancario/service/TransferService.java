
package com.banco.sistema_bancario.service;

import com.banco.sistema_bancario.dto.transfer.TransferRequestDTO;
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

@Service
public class TransferService {

    private final TransferRepository transferRepository;
    private final AccountRepository accountRepository;
    private final TransactionPinService transactionPinService;

    public TransferService(
            TransferRepository transferRepository,
            AccountRepository accountRepository,
            TransactionPinService transactionPinService) {

        this.transferRepository = transferRepository;
        this.accountRepository = accountRepository;
        this.transactionPinService = transactionPinService;
    }

    public boolean hasTransactionPin(String originCpf) {
        Account account = accountRepository.findByClient_Cpf(originCpf)
                .orElseThrow(() -> new BusinessException(
                        "ACCOUNT_NOT_FOUND",
                        "Conta não encontrada.",
                        HttpStatus.NOT_FOUND
                ));

        return account.getTransactionPin() != null;
    }

    public boolean validateTransactionPin(String originCpf, String pin) {
        Account account = accountRepository.findByClient_Cpf(originCpf)
                .orElseThrow(() -> new BusinessException(
                        "ACCOUNT_NOT_FOUND",
                        "Conta não encontrada.",
                        HttpStatus.NOT_FOUND
                ));

        if (account.getTransactionPin() == null) {
            throw new BusinessException(
                    "PIN_NOT_REGISTERED",
                    "Esta conta ainda não possui PIN cadastrado.",
                    HttpStatus.CONFLICT
            );
        }

        return account.getTransactionPin().equals(pin);
    }

    @Transactional
    public void transfer(TransferRequestDTO dto) {

        Account originAccount = accountRepository.findByClient_Cpf(dto.getOriginCpf())
                .orElseThrow(() -> new BusinessException(
                        "ORIGIN_ACCOUNT_NOT_FOUND",
                        "Conta de origem não encontrada.",
                        HttpStatus.NOT_FOUND
                ));

        Account destinationAccount = accountRepository.findByClient_Cpf(dto.getDestinationCpf())
                .orElseThrow(() -> new BusinessException(
                        "DESTINATION_ACCOUNT_NOT_FOUND",
                        "Conta de destino não encontrada.",
                        HttpStatus.NOT_FOUND
                ));

        if (originAccount.getId().equals(destinationAccount.getId())) {
            throw new BusinessException(
                    "SAME_ACCOUNT_TRANSFER",
                    "Não é possível transferir para a própria conta.",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (originAccount.getStatus() != AccountStatus.ACTIVE ||
                destinationAccount.getStatus() != AccountStatus.ACTIVE) {
            throw new BusinessException(
                    "ACCOUNT_NOT_ACTIVE",
                    "As duas contas precisam estar ativas.",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (dto.getAmount().compareTo(new BigDecimal("0.01")) < 0) {
            throw new BusinessException(
                    "INVALID_TRANSFER_AMOUNT",
                    "O valor mínimo da transferência é R$ 0,01.",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (dto.getAmount().compareTo(new BigDecimal("250000.00")) > 0) {
            throw new BusinessException(
                    "TRANSFER_LIMIT_EXCEEDED",
                    "O valor máximo da transferência é R$ 250.000,00.",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (originAccount.getBalance().compareTo(dto.getAmount()) < 0) {
            throw new BusinessException(
                    "INSUFFICIENT_BALANCE",
                    "Saldo insuficiente.",
                    HttpStatus.BAD_REQUEST
            );
        }

        LocalDateTime twoMinutesAgo = LocalDateTime.now(ZoneId.of("America/Sao_Paulo")).minusMinutes(2);

        long duplicatedTransfers =
                transferRepository.countByOriginAccount_IdAndAmountAndTransferDateAfter(
                        originAccount.getId(),
                        dto.getAmount(),
                        twoMinutesAgo
                );

        if (duplicatedTransfers >= 2) {
            throw new BusinessException(
                    "DUPLICATE_TRANSFER_LIMIT",
                    "Limite de duas transferências do mesmo valor em dois minutos atingido.",
                    HttpStatus.BAD_REQUEST
            );
        }

        if (originAccount.getTransactionPin() == null) {

            if (dto.getTransactionPin() == null) {
                throw new BusinessException(
                        "PIN_NOT_REGISTERED",
                        "Esta conta ainda não possui PIN cadastrado.",
                        HttpStatus.CONFLICT
                );
            }

            transactionPinService.registerTransactionPin(
                    dto.getOriginCpf(),
                    dto.getTransactionPin()
            );

            originAccount.setTransactionPin(dto.getTransactionPin());

        } else {

            if (dto.getTransactionPin() == null ||
                    !validateTransactionPin(dto.getOriginCpf(), dto.getTransactionPin())) {
                throw new BusinessException(
                        "PIN_INVALID",
                        "O PIN informado é inválido.",
                        HttpStatus.BAD_REQUEST
                );
            }
        }

        originAccount.setBalance(
                originAccount.getBalance().subtract(dto.getAmount())
        );

        destinationAccount.setBalance(
                destinationAccount.getBalance().add(dto.getAmount())
        );

        accountRepository.save(originAccount);
        accountRepository.save(destinationAccount);

        Transfer transfer = new Transfer(
                dto.getAmount(),
                dto.getDescription(),
                originAccount,
                destinationAccount
        );

        transferRepository.save(transfer);
    }
}
