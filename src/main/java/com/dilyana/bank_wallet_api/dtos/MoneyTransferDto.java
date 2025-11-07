package com.dilyana.bank_wallet_api.dtos;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MoneyTransferDto {

    private String usernameFrom;
    private String usernameTo;
    private Double amount;
}
