package com.dilyana.bank_wallet_api.controllers;

import com.dilyana.bank_wallet_api.services.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/balance")
public class WalletController {

    private final WalletService walletService;
}
