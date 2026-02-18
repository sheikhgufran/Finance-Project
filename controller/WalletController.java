package com.finance.wallet.controller;

import com.finance.wallet.entity.Wallet;
import com.finance.wallet.service.WalletService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/{userId}")
    public Wallet createWallet(@PathVariable String userId) {
        return walletService.createWallet(userId);
    }

    @GetMapping("/{userId}")
    public Wallet getWallet(@PathVariable String userId) {
        return walletService.getWallet(userId);
    }
}
