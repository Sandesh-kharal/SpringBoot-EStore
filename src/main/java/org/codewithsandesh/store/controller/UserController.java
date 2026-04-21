package org.codewithsandesh.store.controller;
import lombok.AllArgsConstructor;
import org.codewithsandesh.store.entities.User;
import org.codewithsandesh.store.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class UserController {
    private final UserRepository userRepository;



    @GetMapping("/user")
    public Iterable<User> getAllUsers(){
        return userRepository.findAll();
    }


}
