package com.banco.sistema_bancario.repository;

import com.banco.sistema_bancario.entities.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface TransferRepository extends JpaRepository<Transfer,Long> {

    List<Transfer> findByOriginAccount_IdOrDestinationAccount_IdOrderByTransferDateDesc(
            Long originAccountId,
            Long destinationAccountId
    );


    long countByOriginAccount_IdAndAmountAndTransferDateAfter(
            Long originAccountId,
            BigDecimal amount,
            LocalDateTime date
    );

}
