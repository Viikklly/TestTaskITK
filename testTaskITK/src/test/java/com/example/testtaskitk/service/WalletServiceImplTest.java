package com.example.testtaskitk.service;

import com.example.testtaskitk.dto.WalletDto;
import com.example.testtaskitk.dto.WalletRequestDto;
import com.example.testtaskitk.enums.OperationType;
import com.example.testtaskitk.exceptions.*;
import com.example.testtaskitk.model.Wallet;
import com.example.testtaskitk.repository.WalletRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class WalletServiceImplTest {

    @Mock
    private WalletRepository walletRepository;

    @InjectMocks
    private WalletServiceImpl walletService;



    @Test
    void getBalanceShouldReturnWalletDto() {
        UUID walletId = UUID.randomUUID();
        Wallet wallet = new Wallet();
        wallet.setId(walletId);
        wallet.setBalance(BigDecimal.valueOf(12345.50));

        when(walletRepository.findById(walletId)).thenReturn(Optional.of(wallet));


        WalletDto result = walletService.getBalance(walletId);


        assertNotNull(result, "Result should not be null");
        assertEquals(walletId.toString(), result.getId(), "Wallet ID should match");
        assertEquals(BigDecimal.valueOf(12345.50), result.getBalance(), "Balance should match");

        verify(walletRepository, times(1)).findById(walletId);
        verifyNoMoreInteractions(walletRepository);
    }


    @Test
    void getBalanceWalletNotFoundException() {

        UUID nonExistentWalletId = UUID.randomUUID();

        when(walletRepository.findById(nonExistentWalletId)).thenReturn(Optional.empty());

        // вызов и проверка исключения
        WalletNotFoundException exception = assertThrows(
                WalletNotFoundException.class,
                () -> walletService.getBalance(nonExistentWalletId),
                "Should throw WalletNotFoundException"
        );

        verify(walletRepository, times(1)).findById(nonExistentWalletId);
        verifyNoMoreInteractions(walletRepository);
    }


    @Test
    void getBalanceWhenRepositoryThrowsException() {

        UUID walletId = UUID.randomUUID();

        when(walletRepository.findById(walletId)).thenThrow(new RuntimeException("Database error"));

        // проверка исключения при доступе к несуществующей записи бд
        assertThrows(
                RuntimeException.class,
                () -> walletService.getBalance(walletId),
                "Should propagate repository exception"
        );

        verify(walletRepository, times(1)).findById(walletId);
        verifyNoMoreInteractions(walletRepository);
    }


    @Test
    void changeBalanceDepositSuccessful() {
        Wallet wallet = new Wallet(UUID.randomUUID(), BigDecimal.valueOf(100));
        WalletRequestDto request = new WalletRequestDto(wallet.getId(), OperationType.DEPOSIT, BigDecimal.valueOf(50));

        when(walletRepository.findById(wallet.getId())).thenReturn(Optional.of(wallet));
        when(walletRepository.saveAndFlush(any())).thenReturn(wallet);

        WalletDto result = walletService.changeBalance(request);

        assertEquals(BigDecimal.valueOf(150), result.getBalance());
    }

    @Test
    void changeBalanceWithdrawSuccessful() {
        Wallet wallet = new Wallet(UUID.randomUUID(), BigDecimal.valueOf(100));
        WalletRequestDto request = new WalletRequestDto(wallet.getId(), OperationType.WITHDRAW, BigDecimal.valueOf(30));

        when(walletRepository.findById(wallet.getId())).thenReturn(Optional.of(wallet));

        WalletDto result = walletService.changeBalance(request);

        assertEquals(BigDecimal.valueOf(70), result.getBalance());
    }

    @Test
    void changeBalanceInsufficientFunds() {
        Wallet wallet = new Wallet(UUID.randomUUID(), BigDecimal.valueOf(100));
        WalletRequestDto request = new WalletRequestDto(wallet.getId(), OperationType.WITHDRAW, BigDecimal.valueOf(150));

        when(walletRepository.findById(wallet.getId())).thenReturn(Optional.of(wallet));

        assertThrows(InsufficientFundsException.class, () -> walletService.changeBalance(request));
    }

    @Test
    void changeBalanceNegativeAmount() {
        Wallet wallet = new Wallet(UUID.randomUUID(), BigDecimal.valueOf(100));
        WalletRequestDto request = new WalletRequestDto(wallet.getId(), OperationType.DEPOSIT, BigDecimal.valueOf(-10));

        when(walletRepository.findById(wallet.getId())).thenReturn(Optional.of(wallet));

        assertThrows(NegativeAmountException.class, () -> walletService.changeBalance(request));
    }


    @Test
    void changeBalanceNullAmount() {
        Wallet wallet = new Wallet(UUID.randomUUID(), BigDecimal.valueOf(100));

        WalletRequestDto request = new WalletRequestDto(wallet.getId(), OperationType.DEPOSIT, null);

        when(walletRepository.findById(wallet.getId())).thenReturn(Optional.of(wallet));

        assertThrows(NullAmountException.class, () -> walletService.changeBalance(request));
    }


    @Test
    void changeBalanceNullOperationType() {
        Wallet wallet = new Wallet(UUID.randomUUID(), BigDecimal.valueOf(100));
        WalletRequestDto request = new WalletRequestDto(wallet.getId(), null, BigDecimal.TEN);

        when(walletRepository.findById(wallet.getId())).thenReturn(Optional.of(wallet));

        assertThrows(NullOperationType.class, () -> walletService.changeBalance(request));
    }



    @Test
    void changeBalanceNonExistentWallet() {
        UUID fakeId = UUID.randomUUID();
        WalletRequestDto request = new WalletRequestDto(fakeId, OperationType.DEPOSIT, BigDecimal.TEN);

        when(walletRepository.findById(fakeId)).thenReturn(Optional.empty());

        assertThrows(WalletNotFoundException.class, () -> walletService.changeBalance(request));
    }

    @Test
    void changeBalanceSaveToRepository() {
        Wallet wallet = new Wallet(UUID.randomUUID(), BigDecimal.ZERO);
        WalletRequestDto request = new WalletRequestDto(wallet.getId(), OperationType.DEPOSIT, BigDecimal.TEN);

        when(walletRepository.findById(wallet.getId())).thenReturn(Optional.of(wallet));

        walletService.changeBalance(request);

        verify(walletRepository).saveAndFlush(wallet);
    }
}