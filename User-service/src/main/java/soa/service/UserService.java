package soa.service;

import java.util.List;

import org.springframework.stereotype.Service;

import soa.entity.User;
import soa.repository.UserRepository;
import soa.dto.LoginRequest;

@Service
public class UserService {
  UserRepository UR;
	
	public UserService(UserRepository UR) {
		this.UR=UR;
	}
	 public User register(User user) {
	        user.setRole("USER");
	        return UR.save(user);
	    }

	    public List<User> getAllUsers() {
	        return UR.findAll();
	    }

	    public User getUserById(Long id) {
	        return UR.findById(id).orElse(null);
	    }
	    public User login(LoginRequest request) {

	        return UR.findAll()
	                .stream()
	                .filter(user -> user.getEmail().equals(request.getEmail())
	                        && user.getPassword().equals(request.getPassword()))
	                .findFirst()
	                .orElse(null);
	    }

}
