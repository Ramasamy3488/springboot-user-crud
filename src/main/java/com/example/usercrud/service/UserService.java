package com.example.usercrud.service;

import com.example.usercrud.model.User;
import com.example.usercrud.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User createUser(User user) {
//        return userRepository.save(user);
    	
    	  // 1️ Check if email already exists
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists: " + user.getEmail());
        }
        
//        if (userRepository.existsByUsername(user.getUsername())) {
//            throw new RuntimeException("Username already exists: " + user.getUsername());
//        }

        // 2️ Check if age is valid
        if (user.getAge() < 18) {
            throw new RuntimeException("Age must be 18 or above");
        }

        return userRepository.save(user);
    }

    public User updateUser(Long id, User userDetails) {
    	
    	
//        User user = userRepository.findById(id).orElse(null);
//        if (user != null) {
//            user.setUsername(userDetails.getUsername());
//            user.setEmail(userDetails.getEmail());
//            user.setAge(userDetails.getAge());
//            user.setPhone(userDetails.getPhone());
//            user.setCity(userDetails.getCity());
//            return userRepository.save(user);
//        }
//        return null;
    	
    	
    	 User existingUser = userRepository.findById(id)
                 .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));

         // Check unique email (excluding current user)
         if (!existingUser.getEmail().equals(userDetails.getEmail()) &&
                 userRepository.existsByEmail(userDetails.getEmail())) {
             throw new RuntimeException("Email already exists: " + userDetails.getEmail());
         }

//         // Check unique username (excluding current user)
//         if (!existingUser.getUsername().equals(userDetails.getUsername()) &&
//                 userRepository.existsByUsername(userDetails.getUsername())) {
//             throw new RuntimeException("Username already exists: " + userDetails.getUsername());
//         }

         // Age validation
         if (userDetails.getAge() < 18) {
             throw new RuntimeException("Age must be 18 or above");
         }

         // Update fields
         existingUser.setUsername(userDetails.getUsername());
         existingUser.setEmail(userDetails.getEmail());
         existingUser.setAge(userDetails.getAge());
         existingUser.setPhone(userDetails.getPhone());
         existingUser.setCity(userDetails.getCity());

         return userRepository.save(existingUser);
    }

    public String deleteUser(Long id) {
        userRepository.deleteById(id);
        return "User deleted with ID: " + id;
    }
}
