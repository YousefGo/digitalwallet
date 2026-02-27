package com.example.demo.model;


import com.example.demo.enums.CurrencyType;
import com.example.demo.enums.WalletStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;


@Entity
@Table(name="wallets")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Wallet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id", nullable=false)
    private User user ;
    private BigDecimal balance ;
    @Enumerated(EnumType.STRING)
    private WalletStatus status ;
    @Enumerated(EnumType.STRING)
    private CurrencyType currency ;


}
