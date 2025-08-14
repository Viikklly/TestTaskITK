package com.example.testtaskitk.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;


// При формировании .jar файла не видны методы lombok,
// поэтому геттеры и сеттеры прописаны явно
// не успела разобраться почему
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class WalletDto {

    private String id;

    private BigDecimal balance;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
