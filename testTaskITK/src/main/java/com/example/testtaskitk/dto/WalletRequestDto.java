package com.example.testtaskitk.dto;

import com.example.testtaskitk.enums.OperationType;

import java.math.BigDecimal;
import java.util.UUID;


// При формировании .jar файла не видны методы lombok,
// поэтому конструктор, геттеры и сеттеры прописаны явно
// не успела разобраться почему
public class WalletRequestDto {
    private UUID valletId;
    private OperationType operationType;
    private BigDecimal amount;


    public WalletRequestDto(UUID valletId, OperationType operationType, BigDecimal amount) {
        this.valletId = valletId;
        this.operationType = operationType;
        this.amount = amount;
    }

    public UUID getValletId() {
        return valletId;
    }

    public void setValletId(UUID valletId) {
        this.valletId = valletId;
    }

    public OperationType getOperationType() {
        return operationType;
    }

    public void setOperationType(OperationType operationType) {
        this.operationType = operationType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
