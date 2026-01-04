package in.ashokit.rest;

import java.util.Collection;

 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.ashokit.binding.User;
import in.ashokit.service.UserService;

@RestController
public class UserRestController {

	private UserService userService;
	
	public UserRestController(UserService userService) {
		this.userService = userService;
	}
	
	@PostMapping("/user")
	public String add(@RequestBody User user) {
		return userService.addUser(user);
	}
	
	@GetMapping("/user/{userId}")
	public User getUser(@PathVariable String userId) {
		return userService.getUser(userId);
	}
	
	@GetMapping("/users")
	public Collection<User> getAllUser(){
		return userService.getAllUsers();
	}
}
