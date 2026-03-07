package com.example.demo.model;
import  jakarta.persistence.*;
import lombok.* ;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="users")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
        private String username;
        private String email;


        @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
        private List<Wallet> wallets  = new ArrayList<>();
}
