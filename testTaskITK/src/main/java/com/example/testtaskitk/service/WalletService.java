package com.example.testtaskitk.service;

import com.example.testtaskitk.dto.WalletDto;
import com.example.testtaskitk.dto.WalletRequestDto;
import com.example.testtaskitk.enums.OperationType;
import org.springframework.web.context.request.async.DeferredResult;

import java.math.BigDecimal;
import java.util.UUID;

public interface WalletService {
    WalletDto getBalance(UUID id);
    WalletDto changeBalance(WalletRequestDto walletRequestDto);
    WalletDto createWallet(WalletDto walletDto);
    DeferredResult<WalletDto> getBalanceDR(WalletDto walletDto);
}
