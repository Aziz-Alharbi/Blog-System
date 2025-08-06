package com.example.lab11.Service;

import com.example.lab11.Api.ApiException;
import com.example.lab11.Model.User;
import com.example.lab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public void addUser(User user){
        userRepository.save(user);
    }

    public void updateUser(Integer userId, User user) {
        User oldUser = userRepository.getById(userId);

        if (oldUser == null) {
            throw new ApiException("User not found !");
        }

        oldUser.setEmail(user.getEmail());
        oldUser.setPassword(user.getPassword());
        oldUser.setPostId(user.getPostId());
        oldUser.setRegistrationDate(user.getRegistrationDate());
        oldUser.setUsername(user.getUsername());

        userRepository.save(oldUser);

    }

    public void deleteUser(Integer userId) {
        User user = userRepository.getById(userId);

        if (user == null) {
            throw new ApiException("User not found !");
        }


        userRepository.delete(user);
    }

    public User getUserByEmail(String email){
        User user = userRepository.findByEmail(email);
        if (user == null){
            throw new ApiException("User not found !");
        }
        return user;
    }

}
