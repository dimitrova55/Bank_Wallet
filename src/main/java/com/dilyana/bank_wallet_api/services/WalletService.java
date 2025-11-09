package com.dilyana.bank_wallet_api.services;

import com.dilyana.bank_wallet_api.dtos.DepositDto;
import com.dilyana.bank_wallet_api.dtos.MoneyTransferDto;
import com.dilyana.bank_wallet_api.entities.User;
import com.dilyana.bank_wallet_api.repositories.UserRepository;
import com.dilyana.bank_wallet_api.repositories.WalletRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class WalletService {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final ExchangeRateService exchangeRateService;

    @Transactional
    public void depositMoney(DepositDto depositDto) {

        if(depositDto.getAmount() == null || depositDto.getAmount() <= 0){
            throw new IllegalArgumentException("Invalid amount.");
        }

        User user = userRepository.findUserByUsername(depositDto.getUsername())
                .orElseThrow(() -> new EntityNotFoundException("User not found."));

        Double currentBalance = user.getWallet().getBalance();


        if(!depositDto.getCurrency().equals("EUR")){
            Double usdEuroRate = exchangeRateService.getUsdToEurRate(depositDto.getCurrency());
            Double euroDeposit = depositDto.getAmount() * usdEuroRate;
            Double newBalance = currentBalance + euroDeposit;
            user.getWallet().setBalance(newBalance);
        }
        else {
            Double newBalance = currentBalance + depositDto.getAmount();
            user.getWallet().setBalance(newBalance);
        }
    }

    @Transactional
    public void withdrawMoney(DepositDto depositDto) {

        User user = userRepository.findUserByUsername(depositDto.getUsername())
                .orElseThrow(() -> new EntityNotFoundException("User not found."));

        Double currentBalance = user.getWallet().getBalance();

        if(depositDto.getAmount() == null || depositDto.getAmount() <= 0){
            throw new IllegalArgumentException("Invalid amount.");
        } else if (depositDto.getAmount() > currentBalance) {
            throw new IllegalArgumentException("Insufficient balance.");
        }

        Double newBalance = currentBalance - depositDto.getAmount();
        user.getWallet().setBalance(newBalance);
    }


    @Transactional
    public void transferMoney(MoneyTransferDto moneyTransferDto) {

        User userFrom = userRepository.findUserByUsername(moneyTransferDto.getUsernameFrom())
                .orElseThrow(() -> new EntityNotFoundException("User not found."));

        User userTo = userRepository.findUserByUsername(moneyTransferDto.getUsernameTo())
                .orElseThrow(() -> new EntityNotFoundException("User not found."));

        Double userFromCurrentBalance = userFrom.getWallet().getBalance();
        Double userToCurrentBalance = userTo.getWallet().getBalance();

        if(moneyTransferDto.getAmount() == null || moneyTransferDto.getAmount() <= 0){
            throw new IllegalArgumentException("Invalid amount.");
        } else if (moneyTransferDto.getAmount() > userFromCurrentBalance) {
            throw new IllegalArgumentException("Insufficient balance.");
        }

        Double newBalanceUserFrom = userFromCurrentBalance - moneyTransferDto.getAmount();
        Double newBalanceUserTo = userToCurrentBalance + moneyTransferDto.getAmount();

        userFrom.getWallet().setBalance(newBalanceUserFrom);
        userTo.getWallet().setBalance(newBalanceUserTo);
    }

}
