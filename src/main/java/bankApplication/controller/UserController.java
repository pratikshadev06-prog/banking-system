package bankApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import bankApplication.model.User;
import bankApplication.service.UserService;

@RestController
@CrossOrigin("*")
public class UserController {

	@Autowired
	UserService userservice;

	@PostMapping("/user-register")
	public User registerUser(@RequestBody User user) {
		return userservice.registerUser(user);

	}

	@GetMapping("/users")
	public List<User> getAllUsers(User user) {
		return userservice.getAllUsers(user);

	}
	@PutMapping("/add-balance")
	public String  addBalance(@RequestParam("accountno")Integer accountno,
			@RequestParam("amount")Integer amount) {
		return userservice.addBalance(accountno, amount);
		
	}
	
	@PutMapping("/withdraw-Balance")
	public String withdrawBalance(@RequestParam ("accountno")Integer accountno,
			@RequestParam ("amount")Integer amount) {
		return userservice.withdrawBalance(accountno,amount);
		
	}
	@PutMapping("/transfer-amount")
	public String TransferAmount(@RequestParam("fromAccountno")Integer fromAccountno,
			@RequestParam("toAccountno")Integer toAccountno ,
			@RequestParam("amount")Integer amount) {
		return userservice.TransferAmount(fromAccountno,toAccountno,amount);
		
	}
	@GetMapping("/user/{accountno}")
	public User getUserData(@PathVariable ("accountno")Integer accountno) {
		
		return userservice.getUserData(accountno);
		
	}

}
