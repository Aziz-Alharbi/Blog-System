package com.example.lab11.Service;

import com.example.lab11.Api.ApiException;
import com.example.lab11.Model.Comment;
import com.example.lab11.Model.Post;
import com.example.lab11.Model.User;
import com.example.lab11.Repository.CommentRepository;
import com.example.lab11.Repository.PostRepository;
import com.example.lab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public List<Comment> getComments(){
        return commentRepository.findAll();
    }

    public void addComment(Comment comment){

        User user = userRepository.findByUserId(comment.getUserId());
        Post post = postRepository.findByPostId(comment.getPostId());

        if (user == null){
            throw new ApiException("User not found !");
        }
        if (post == null){
            throw new ApiException("Category not found !");
        }

        commentRepository.save(comment);
    }

    public void updateComment(Integer id, Comment comment) {
        Comment oldComment = commentRepository.getById(id);

        if (oldComment == null) {
            throw new ApiException("Comment not found !");
        }
        oldComment.setComment(comment.getComment());
        oldComment.setCommentDate(comment.getCommentDate());
        oldComment.setPostId(comment.getPostId());
        oldComment.setUserId(comment.getUserId());
        commentRepository.save(oldComment);

    }

    public void deleteComment(Integer id) {
        Comment comment = commentRepository.getById(id);

        if (comment == null) {
            throw new ApiException("Comment not found !");
        }


        commentRepository.delete(comment);
    }

    public List<Comment> getCommentByPost(Integer postId){
        return commentRepository.findAllByPostId(postId);
    }

    public List<Comment> getCommentByUser(Integer userId){
        return commentRepository.findAllByUserId(userId);
    }

    public List<Comment> getCommentByDate(LocalDate commentDate){
        return commentRepository.findAllByCommentDate(commentDate);
    }
}
