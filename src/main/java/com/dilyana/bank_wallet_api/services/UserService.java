package com.dilyana.bank_wallet_api.services;

import com.dilyana.bank_wallet_api.dtos.UserDto;
import com.dilyana.bank_wallet_api.dtos.UserDtoResponse;
import com.dilyana.bank_wallet_api.entities.User;
import com.dilyana.bank_wallet_api.entities.Wallet;
import com.dilyana.bank_wallet_api.repositories.UserRepository;
import com.dilyana.bank_wallet_api.repositories.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;

    /// create new User and a Wallet associated with that user

    public User createUser(UserDto userDto){
        User newUser = new User();
        newUser.setName(userDto.getName());
        newUser.setUsername(userDto.getUsername());

        Wallet newWallet = new Wallet();
        newWallet.setUser(newUser);
        newUser.setWallet(newWallet);

        userRepository.save(newUser);
        walletRepository.save(newWallet);

        return newUser;
    }

    public List<UserDtoResponse> getAllUsers(){
        List<User> users =  userRepository.findAll();
        List<UserDtoResponse> userList = new ArrayList<>();
        for(User user : users){
            UserDtoResponse value = new UserDtoResponse();
            value.setName(user.getName());
            value.setUsername(user.getUsername());
            value.setBalance(user.getWallet().getBalance());

            userList.add(value);
        }

        return userList;
    }

}
