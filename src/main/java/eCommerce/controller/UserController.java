package eCommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import eCommerce.entity.User;

import eCommerce.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PutMapping("/{id}")
	public String updateUser(@RequestBody User user, @PathVariable Long id)
	{
		userService.updateUser(user, id);

		return "User with " + id + " updated successfully";
	}
	
	@PostMapping
	public String addUser(User user) {
		
		userService.createUser(user);

		return "User added successfully";
		
	}
	
	
	
	
    

}
