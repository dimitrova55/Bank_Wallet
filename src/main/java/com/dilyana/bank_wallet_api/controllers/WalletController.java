package com.dilyana.bank_wallet_api.controllers;

import com.dilyana.bank_wallet_api.dtos.DepositDto;
import com.dilyana.bank_wallet_api.dtos.MoneyTransferDto;
import com.dilyana.bank_wallet_api.dtos.UserDtoResponse;
import com.dilyana.bank_wallet_api.services.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestController
@RequiredArgsConstructor
@RequestMapping("/balance")
public class WalletController {

    private final WalletService walletService;

    @PutMapping("/deposit")
    public ResponseEntity<Void> makeDeposit(@RequestBody DepositDto depositDto){

        walletService.depositMoney(depositDto);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/withdraw")
    public ResponseEntity<Void> withdrawMoney(@RequestBody DepositDto depositDto){

        walletService.withdrawMoney(depositDto);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/transfer")
    public ResponseEntity<Void> withdrawMoney(@RequestBody MoneyTransferDto moneyTransferDto){
        walletService.transferMoney(moneyTransferDto);
        return ResponseEntity.noContent().build();
    }

}
