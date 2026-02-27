package com.example.demo.service;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.example.demo.repository.UserRepository;
import com.example.demo.model.User;
import com.example.demo.dto.UserDTO;

import java.util.List;

@Service
public class UserService {
private  final  UserRepository userRepository ;
private final  WalletService walletService ;

public UserService(UserRepository userRepository,WalletService  walletService) {
    this.walletService = walletService;
    this.userRepository = userRepository;
}


@Transactional
public UserDTO createUser(UserDTO dto){

    User user = new User();
    user.setUsername(dto.getUsername());
    user.setEmail(dto.getEmail());

    User savedUser = userRepository.save(user);
    walletService.createDafaultWallet(savedUser);




    return new UserDTO(savedUser.getUsername(), savedUser.getEmail());
}

public List<UserDTO> getAllUsers(){
    List <User>users = userRepository.findAll();
    return users.stream().map(
            user ->new UserDTO(
             user.getUsername(),user.getEmail()
            )
    ).toList();

}



}
