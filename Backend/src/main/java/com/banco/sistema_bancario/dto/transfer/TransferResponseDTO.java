
package com.banco.sistema_bancario.dto.transfer;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransferResponseDTO {

    private final Long id;
    private final BigDecimal amount;
    private final String description;
    private final LocalDateTime transferDate;
    private final String originAccountNumber;
    private final String destinationAccountNumber;

    public TransferResponseDTO(
            Long id,
            BigDecimal amount,
            String description,
            LocalDateTime transferDate,
            String originAccountNumber,
            String destinationAccountNumber) {

        this.id = id;
        this.amount = amount;
        this.description = description;
        this.transferDate = transferDate;
        this.originAccountNumber = originAccountNumber;
        this.destinationAccountNumber = destinationAccountNumber;
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getTransferDate() {
        return transferDate;
    }

    public String getOriginAccountNumber() {
        return originAccountNumber;
    }

    public String getDestinationAccountNumber() {
        return destinationAccountNumber;
    }
}
