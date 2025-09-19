package com.example.DWLP.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    private String username;

    @Column(unique = true, nullable = false)
    private String email;


    @Enumerated(EnumType.STRING)
    private Role role;

    public enum Role {
        OWNER, RENTER
    }
}
