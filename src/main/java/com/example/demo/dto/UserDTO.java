package com.example.demo.dto;
import lombok.* ;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
  private long id ;
  @NotBlank(message= "Username is required")
  @Size(min=3 ,max=25 , message = "Username must be between 3 and 25 characters")
  private String username;
  @NotBlank(message = "Email is required")
  @Email(message = "Email should be valid")
  private String email;

  

}
