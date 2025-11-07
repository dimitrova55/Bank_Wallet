package com.dilyana.bank_wallet_api.dtos;


import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDtoResponse {
    private String name;
    private String username;
    private Double balance;
}
