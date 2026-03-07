package com.example.demo.controller;


import com.example.demo.dto.WalletDTO;
import com.example.demo.service.WalletService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/wallets")
public class WalletController {
    private final WalletService walletService ;
    public  WalletController(WalletService walletService){
        this.walletService = walletService;
    }

    @GetMapping
    public List <WalletDTO> getAllWallet(){
     return   walletService.getAllWallets();
    }

}
