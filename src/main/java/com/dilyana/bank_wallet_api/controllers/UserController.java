package com.dilyana.bank_wallet_api.controllers;

import com.dilyana.bank_wallet_api.dtos.UserDto;
import com.dilyana.bank_wallet_api.dtos.UserDtoResponse;
import com.dilyana.bank_wallet_api.entities.User;
import com.dilyana.bank_wallet_api.services.UserService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/all")
    public ResponseEntity<List<UserDtoResponse>> getAllUsers(){
        return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
    }

    @PostMapping("/create")
    public ResponseEntity<UserDtoResponse> createUser(@RequestBody UserDto userDto){

        User newUser = userService.createUser(userDto);

        UserDtoResponse returnValue = new UserDtoResponse();
        returnValue.setName(newUser.getName());
        returnValue.setUsername(newUser.getUsername());
        returnValue.setBalance(newUser.getWallet().getBalance());

        return new ResponseEntity<>(returnValue, HttpStatus.CREATED);
    }

}
