package com.example.demo.controller;

import com.example.demo.dto.UserDTO;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.example.demo.service.UserService;
import org.springframework.validation.annotation.Validated;

import java.util.List;
@RestController
@RequestMapping("/users")
@Validated
public class UserController {
   private final UserService userService;
   
   public UserController(UserService userService) {
      this.userService = userService;
   }

    @GetMapping
    public List<UserDTO> getAllUsers(){
     return userService.getAllUsers();
   }

    @PostMapping
    public UserDTO createUser(@RequestBody @Valid UserDTO userDTO)
    {
        return userService.createUser(userDTO);
    }

   @GetMapping(params = "id")
    public UserDTO getUserById(@RequestParam Long id ){
      return userService.getUserById(id);
   }

}
