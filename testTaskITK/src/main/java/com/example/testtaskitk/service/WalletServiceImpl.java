package com.example.testtaskitk.service;


import com.example.testtaskitk.dto.WalletDto;
import com.example.testtaskitk.dto.WalletRequestDto;
import com.example.testtaskitk.enums.OperationType;
import com.example.testtaskitk.exceptions.*;
import com.example.testtaskitk.model.Wallet;
import com.example.testtaskitk.repository.WalletRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.async.DeferredResult;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
@Service
@Transactional
public class WalletServiceImpl implements WalletService {
    @Autowired
    private WalletRepository walletRepository;




    @Override
    public WalletDto getBalance(UUID id) {
        Optional<Wallet> byIdWallet = walletRepository.findById(id);
        Wallet walletById = byIdWallet.orElseThrow(() -> new WalletNotFoundException("Wallet with id " + id + " not found"));
        return walletById.toDto();
    }


    @Transactional
    @Override
    public WalletDto changeBalance(WalletRequestDto walletRequestDto) {

        UUID id = walletRequestDto.getValletId();
        OperationType operationType = walletRequestDto.getOperationType();
        BigDecimal amount = walletRequestDto.getAmount();


        Wallet walletById = walletRepository.findById(id)
                .orElseThrow(() -> new WalletNotFoundException("Wallet with id " + id + " not found"));

        // проверяем, null ли amount
        if (amount == null) {
            throw new NullAmountException("Amount cannot be null");
        }

        // проверяем, положительный ли amount
        if (amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new NegativeAmountException("Amount must be positive (received: " + amount + ")");
        }

        if (operationType == null) {
            throw new NullOperationType("Operation type cannot be null");
        }
        switch (operationType) {
            case DEPOSIT:
                deposit(walletById, amount);
                break;
            case WITHDRAW:
                withdraw(walletById, amount);
                break;
            default:
                throw new UnknownTypeOfOperation("Operation type not supported: " + operationType);
        }

        walletRepository.saveAndFlush(walletById);

        return walletById.toDto();
    }

    @Override
    public WalletDto createWallet(WalletDto walletDto) {
//        Wallet wallet = new Wallet().builder()
//                .balance(walletDto.getBalance())
//                .build();
//        wallet = walletRepository.save(wallet);
//        return wallet.toDto();
        Wallet walletNew = new Wallet();

        walletNew.setBalance(walletDto.getBalance());
        walletNew = walletRepository.save(walletNew);

        return walletNew.toDto();
    }

    @Override
    public DeferredResult<WalletDto> getBalanceDR(WalletDto walletDto) {
        return null;
    }


    private void withdraw(Wallet wallet, BigDecimal amount) {
        BigDecimal balance = wallet.getBalance();

        // Проверяем достаточно ли средств
        if (balance.compareTo(amount) < 0) {
            throw new InsufficientFundsException("Insufficient funds. Current balance: " + balance);
        }

        BigDecimal newBalance = balance.subtract(amount);
        wallet.setBalance(newBalance);
    }


    private void deposit(Wallet wallet, BigDecimal amount) {
        BigDecimal balance = wallet.getBalance();

        BigDecimal newBalance = balance.add(amount);
        wallet.setBalance(newBalance);
    }


}
