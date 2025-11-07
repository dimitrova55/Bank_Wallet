package com.dilyana.bank_wallet_api.dtos;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepositDto {

    private String username;
    private Integer amount;
}
