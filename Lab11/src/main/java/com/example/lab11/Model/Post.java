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
public class Post {

    //• post_id
    //• category_id
    //• title
    //• content
    //• user_id
    //• publish_date


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer postId;
    @NotNull(message = "category ID can't be null")
    @Column(columnDefinition = "int not null")
    private Integer categoryId;
    @NotNull(message = "user ID can't be null")
    @Column(columnDefinition = "int not null")
    private Integer userId;
    @NotEmpty(message = "title can't be null")
    @Column(columnDefinition = "varchar(20) not null")
    private String title;
    @NotNull(message = "publish date can't be null")
    @Column(columnDefinition = "Date not null")
    private LocalDate publishDate;
    @NotEmpty(message = "content can't be null")
    @Column(columnDefinition = "varchar(20) not null")
    private String content;

}
