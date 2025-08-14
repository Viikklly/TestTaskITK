package com.example.testtaskitk.model;


import com.example.testtaskitk.dto.WalletDto;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.UUID;


// При формировании .jar файла не видны методы lombok,
// поэтому конструктор, геттеры и сеттеры прописаны явно
// не успела разобраться почему
@Entity
@Table(name = "wallets")
//@Data
//@NoArgsConstructor
//@Builder
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    @Column(name = "balance", nullable = false)
    private BigDecimal balance;


    public Wallet(UUID id, BigDecimal balance) {
        this.id = id;
        this.balance = balance;
    }

    public Wallet() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public WalletDto toDto() {
        WalletDto dto = new WalletDto();
        dto.setId(id.toString());
        dto.setBalance(balance);

//        return WalletDto.builder()
//                .id(id.toString())
//                .balance(balance)
//                .build();
        return dto;
    }
}
