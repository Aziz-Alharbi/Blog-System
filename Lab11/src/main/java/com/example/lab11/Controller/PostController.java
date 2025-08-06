package com.example.lab11.Controller;

import com.example.lab11.Api.ApiResponse;
import com.example.lab11.Model.Post;
import com.example.lab11.Service.PostService;
import jakarta.servlet.http.PushBuilder;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/post")
public class PostController {

    private final PostService postService;

    @GetMapping("/get")
    public ResponseEntity<?> getPosts() {
        return ResponseEntity.status(200).body(postService.getPosts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addPost(@RequestBody @Valid Post post, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        postService.addPost(post);
        return ResponseEntity.status(200).body(new ApiResponse("Post has been added successfully!"));
    }

    @PutMapping("/update/{postId}")
    public ResponseEntity<?> updatePost(@RequestBody @Valid Post post, Errors errors, @PathVariable Integer postId) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        postService.updatePost(postId, post);
        return ResponseEntity.status(200).body(new ApiResponse("Post has been updated successfully!"));
    }

    @DeleteMapping("/delete/{postId}")
    public ResponseEntity<?> deletePost(@PathVariable Integer postId) {
        postService.deletePost(postId);
        return ResponseEntity.status(200).body(new ApiResponse("Post has been deleted successfully!"));
    }

    @GetMapping("/getPostsByCategory/{categoryId}")
    public ResponseEntity<?> getPostsByCategory(@PathVariable Integer categoryId) {
        return ResponseEntity.status(200).body(postService.getPostsByCategory(categoryId));
    }

    @GetMapping("/getPostsByTitle/{title}")
    public ResponseEntity<?> getPostsByTitle(@PathVariable String title) {
        return ResponseEntity.status(200).body(postService.getPostsByTitle(title));
    }

    @GetMapping("/getPostsByUser/{userId}")
    public ResponseEntity<?> getPostsByUser(@PathVariable Integer userId) {
        return ResponseEntity.status(200).body(postService.getPostsByUser(userId));
    }

    @GetMapping("/getPostsByDate/{publishDate}")
    public ResponseEntity<?> getPostsByDate(@PathVariable LocalDate publishDate) {
        return ResponseEntity.status(200).body(postService.getPostsPublished(publishDate));
    }


}
