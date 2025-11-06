package com.dilyana.bank_wallet_api.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String username;

    @OneToOne(
            fetch = FetchType.LAZY,
            cascade=CascadeType.ALL)
    @JoinColumn(name="wallet_id")
    private Wallet wallet;
}
