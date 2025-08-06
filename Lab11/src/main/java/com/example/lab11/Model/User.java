package com.example.lab11.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class User {

    //• user_id
    //• username
    //• password
    //• email
    //• registration_date

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;
    @NotNull(message = "post ID can't be null")
    @Column(columnDefinition = "int not null")
    private Integer postId;
    @NotEmpty(message = "password can't be null")
    @Column(columnDefinition = "varchar(20) not null")
    private String password;
    @NotEmpty(message = "username can't be null")
    @Column(columnDefinition = "varchar(20) not null")
    private String username;
    @NotEmpty(message = "email can't be null")
    @Column(columnDefinition = "varchar(20) not null")
    @Email
    private String email;
    @NotNull(message = "registration date can't be null")
    @Column(columnDefinition = "Date not null")
    private LocalDate registrationDate;


}
