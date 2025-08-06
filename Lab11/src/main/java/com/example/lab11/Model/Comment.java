package com.example.lab11.Model;

import jakarta.persistence.*;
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
public class Comment {

    //• comment_id
    //• user_id
    //• post_id
    //• content
    //• comment_date

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer commentId;
    @NotNull(message = "user ID can't be null")
    @Column(columnDefinition = "int not null")
    private Integer userId;
    @NotNull(message = "post ID can't be null")
    @Column(columnDefinition = "int not null")
    private Integer postId;
    @NotEmpty(message = "comment can't be null")
    @Column(columnDefinition = "varchar(20) not null")
    private String comment;
    @NotNull(message = "name can't be null")
    @Column(columnDefinition = "Date not null")
    private LocalDate commentDate;

}
