package com.example.demo.service;


import com.example.demo.dto.WalletDTO;
import com.example.demo.enums.CurrencyType;
import com.example.demo.enums.WalletStatus;
import com.example.demo.model.User;
import com.example.demo.model.Wallet;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.WalletRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class WalletService {
    private final WalletRepository walletrepository ;
    private final  UserRepository userRepository;

    public WalletService(WalletRepository walletrepository , UserRepository userRepository){
          this.walletrepository = walletrepository ;
          this.userRepository =userRepository ;
        }
    @Transactional
    public WalletDTO createWallet(  WalletDTO dto ){
        User user = userRepository.findById(dto.getUserId()).orElseThrow(
                ()-> new RuntimeException("user not found")
        );
        Wallet saved =walletrepository.save(  builderWallet(user,dto.getBalance(),
                dto.getStatus(),dto.getCurrency()));
        WalletDTO result = new WalletDTO();
        result.setId(saved.getId());
        result.setUserId(saved.getUser().getId());
        result.setBalance(saved.getBalance());
        result.setStatus(saved.getStatus());
        result.setCurrency(saved.getCurrency());
        return result;

    }

    public void createDafaultWallet(User user){
        walletrepository.save(
                builderWallet(user , BigDecimal.ZERO ,WalletStatus.ACTIVE,CurrencyType.SAR)
        );
    }

    public List<WalletDTO> getAllWallets(){
      List <Wallet> wallets = walletrepository.findAll();

      return wallets.stream()
              .map(
              wallet ->  new WalletDTO(
                      wallet.getId(),
                      wallet.getUser().getId(),
                      wallet.getBalance(),
                      wallet.getStatus(),
                      wallet.getCurrency()
              )
              ).toList();
    }

    private Wallet builderWallet(User user ,BigDecimal balance , WalletStatus status ,CurrencyType currency){
        Wallet wallet =  new Wallet();
        wallet.setUser(user);
        wallet.setBalance(balance);
        wallet.setCurrency(currency);
        wallet.setStatus(status);
        return wallet ;

    }
}
