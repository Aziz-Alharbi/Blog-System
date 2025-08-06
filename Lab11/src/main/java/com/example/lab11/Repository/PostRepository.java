package com.example.lab11.Repository;

import com.example.lab11.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {

    Post findByPostId(Integer postId);

    @Query("select p from Post p where p.categoryId=?1")
    List<Post> findAllByCategoryId(Integer categoryId);
    @Query("select p from Post p where p.title=?1")
    List<Post> findAllByTitle(String title);
    @Query("select p from Post p where p.publishDate=?1")
    List<Post> findAllByPublishDate(LocalDate publishDate);
    @Query("select p from Post p where p.userId=?1")
    List<Post> findAllByUserId(Integer userId);
}
