package com.example.lab11.Service;

import com.example.lab11.Api.ApiException;
import com.example.lab11.Model.Category;
import com.example.lab11.Model.Post;

import com.example.lab11.Model.User;
import com.example.lab11.Repository.CategoryRepository;
import com.example.lab11.Repository.PostRepository;
import com.example.lab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    private final UserRepository userRepository;

    private final CategoryRepository categoryRepository;

    public List<Post> getPosts(){
        return postRepository.findAll();
    }

    public void addPost(Post post){
        User user = userRepository.findByUserId(post.getUserId());
        Category category = categoryRepository.findByCategoryId(post.getCategoryId());
        if (user == null){
            throw new ApiException("User not found !");
        }
        if (category == null){
            throw new ApiException("Category not found !");
        }

        postRepository.save(post);
    }

    public void updatePost(Integer postId, Post post) {
        Post oldPost = postRepository.getById(postId);

        if (oldPost == null) {
            throw new ApiException("post not found !");
        }

        oldPost.setCategoryId(post.getCategoryId());
        oldPost.setContent(post.getContent());
        oldPost.setPublishDate(post.getPublishDate());
        oldPost.setTitle(post.getTitle());
        oldPost.setUserId(post.getUserId());

        postRepository.save(oldPost);

    }

    public void deletePost(Integer id) {
        Post post = postRepository.getById(id);

        if (post == null) {
            throw new ApiException("post not found !");
        }


        postRepository.delete(post);
    }

    public List<Post> getPostsByCategory(Integer categoryId){
        return postRepository.findAllByCategoryId(categoryId);
    }

    public List<Post> getPostsByTitle(String title){
        return postRepository.findAllByTitle(title);
    }

    public List<Post> getPostsPublished(LocalDate publishDate){
        return postRepository.findAllByPublishDate(publishDate);
    }

    public List<Post> getPostsByUser(Integer userId){
        return postRepository.findAllByUserId(userId);
    }


}
