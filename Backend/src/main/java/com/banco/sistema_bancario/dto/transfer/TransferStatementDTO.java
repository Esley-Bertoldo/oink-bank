
package com.banco.sistema_bancario.dto.transfer;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransferStatementDTO {

    private final Long id;
    private final String type;
    private final BigDecimal amount;
    private final String description;
    private final LocalDateTime transferDate;
    private final String otherClientName;

    public TransferStatementDTO(
            Long id,
            String type,
            BigDecimal amount,
            String description,
            LocalDateTime transferDate,
            String otherClientName) {

        this.id = id;
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.transferDate = transferDate;
        this.otherClientName = otherClientName;
    }

    public Long getId() {
        return id;
    }

    public String getType() {
        return type;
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

    public String getOtherClientName() {
        return otherClientName;
    }
}
