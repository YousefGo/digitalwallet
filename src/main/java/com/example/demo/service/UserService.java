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

    return new UserDTO(savedUser.getId(),  savedUser.getUsername(), savedUser.getEmail());
}

public List<UserDTO> getAllUsers(){
    List <User>users = userRepository.findAll();
    return users.stream().map(
            user ->new UserDTO(
           user.getId() , user.getUsername(),user.getEmail()
            )
    ).toList();
}
public UserDTO getUserById(Long id ){
    User user = userRepository.findById(id).orElseThrow(
            ()->new RuntimeException("user not found")
    );
    return new UserDTO(
            user.getId() , user.getUsername() , user.getEmail()
    );
}
public UserDTO updateUser(Long id  , UserDTO dto){
    User user = userRepository.findById(id).orElseThrow(
            ()-> new RuntimeException("user not found ")
    );
    user.setUsername(dto.getUsername());
    user.setEmail(dto.getEmail());
    User savedUser = userRepository.save(user);

    return  new UserDTO(savedUser.getId(),savedUser.getUsername(),savedUser.getEmail());
}

public void deleteUserById(Long id ){
    User user = userRepository.findById(id).orElseThrow(
             ()->   new RuntimeException("user not found")
    );
    userRepository.deleteById(id);
}


}
