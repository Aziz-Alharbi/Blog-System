package com.example.lab11.Controller;

import com.example.lab11.Api.ApiResponse;
import com.example.lab11.Model.Comment;
import com.example.lab11.Service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/comment")
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/get")
    public ResponseEntity<?> getComments() {
        return ResponseEntity.status(200).body(commentService.getComments());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addComment(@RequestBody @Valid Comment comment, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        commentService.addComment(comment);
        return ResponseEntity.status(200).body(new ApiResponse("Comment has been added successfully!"));
    }

    @PutMapping("/update/{commentId}")
    public ResponseEntity<?> updateComment(@RequestBody @Valid Comment comment, Errors errors, @PathVariable Integer commentId) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        commentService.updateComment(commentId, comment);
        return ResponseEntity.status(200).body(new ApiResponse("Comment has been updated successfully!"));
    }

    @DeleteMapping("/delete/{commentId}")
    public ResponseEntity<?> deleteComment(@PathVariable Integer commentId) {
        commentService.deleteComment(commentId);
        return ResponseEntity.status(200).body(new ApiResponse("Comment has been deleted successfully!"));
    }

    @GetMapping("/getCommentByUser/{userId}")
    public ResponseEntity<?> getCommentByUser(@PathVariable Integer userId){
        return ResponseEntity.status(200).body(commentService.getCommentByUser(userId));
    }

    @GetMapping("/getCommentByPost/{postId}")
    public ResponseEntity<?> getCommentByPost(@PathVariable Integer postId){
        return ResponseEntity.status(200).body(commentService.getCommentByPost(postId));
    }

    @GetMapping("/getCommentByDate/{commentDate}")
    public ResponseEntity<?> getCommentByDate(@PathVariable LocalDate commentDate){
        return ResponseEntity.status(200).body(commentService.getCommentByDate(commentDate));
    }

}
