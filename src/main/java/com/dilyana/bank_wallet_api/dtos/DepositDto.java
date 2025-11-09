package com.dilyana.bank_wallet_api.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
import org.springframework.beans.factory.annotation.Value;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepositDto {

    private String username;
    private Integer amount;

    @Schema(example = "EUR")
    private String currency = "EUR";
}
