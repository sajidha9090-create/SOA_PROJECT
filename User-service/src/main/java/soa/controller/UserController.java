package soa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import soa.dto.LoginRequest;
import soa.dto.LoginResponse;
import soa.entity.User;
import soa.service.JwtService;
import soa.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    UserService US;
    JwtService JS;

    public UserController(UserService US, JwtService JS) {
        this.US = US;
        this.JS = JS;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return US.register(user);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        User user = US.login(request);

        if (user == null) {
            throw new RuntimeException("Invalid email or password");
        }

        String token = JS.generateToken(
                user.getId(),
                user.getEmail(),
                user.getRole()
        );

        return new LoginResponse(token);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return US.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return US.getUserById(id);
    }
}