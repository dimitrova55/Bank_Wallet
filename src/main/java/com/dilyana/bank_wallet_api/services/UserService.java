package com.dilyana.bank_wallet_api.services;

import com.dilyana.bank_wallet_api.repositories.UserRepository;
import com.dilyana.bank_wallet_api.repositories.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
}
