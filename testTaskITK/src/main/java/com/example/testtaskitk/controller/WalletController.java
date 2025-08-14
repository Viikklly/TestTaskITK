package com.example.testtaskitk.controller;

import com.example.testtaskitk.dto.WalletDto;
import com.example.testtaskitk.dto.WalletRequestDto;
import com.example.testtaskitk.service.WalletService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.async.DeferredResult;

import java.util.UUID;
import java.util.concurrent.ForkJoinPool;

@AllArgsConstructor
@RestController
@RequestMapping()
public class WalletController {
    // без этой аннотации при сборке .jar файла, когда приложение
    // разворачивается в контейнере не видны спринговые бины
    @Autowired
    private WalletService walletService;

    @GetMapping("/wallets/{wallet_UUID}")
    public WalletDto getBalance(@PathVariable UUID wallet_UUID) {
        return walletService.getBalance(wallet_UUID);
    }

    // При тестах на jMetter реализация getBalanceDR показала более стабильный
    // результат при 1000 запросах/с
    @GetMapping("/walletsDR/{wallet_UUID}")
    public DeferredResult<WalletDto> getBalanceDR(@PathVariable UUID wallet_UUID) {

        DeferredResult<WalletDto> output = new DeferredResult<>();

        ForkJoinPool.commonPool().submit(() -> {
            WalletDto result = walletService.getBalance(wallet_UUID);
            output.setResult(result);
        });
        return output;
    }


    @PostMapping("/wallet")
    public WalletDto changeBalance(@RequestBody WalletRequestDto walletRequestDto) {
        return walletService.changeBalance(walletRequestDto);
    }

    @PostMapping
    public WalletDto createWallet(@RequestBody WalletDto walletDto){
        return walletService.createWallet(walletDto);
    }


}
