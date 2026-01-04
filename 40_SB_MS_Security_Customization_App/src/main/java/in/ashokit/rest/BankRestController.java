package in.ashokit.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankRestController {

	@GetMapping("/balance")
	public String getBalance() {
		// logic to check balance
		return "your balance :: 7893.25 INR";
	}
	
	@GetMapping("/transfer")
	public String amtTransfer() {
		// logic to transfer amount
		return "your amount transfer successfully";
	}
	
	@GetMapping("/login-check")
	public String getLogin() {
		// logic to login
		return "your account login sucessfully";
	}
	
	@GetMapping("/contact")
	public String getContactInfo() {
		// logic to check balance
		return "Contact Us :: abc@bank.com";
	}
}
