package in.nagu.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MsgRestController {
	
	
	@GetMapping("/greet")
	public String getGreetMsg() {
	return "Good Morning";
	}
	
	@GetMapping("/welcome")
	public String getWelcomeMsg() {
		return "Welcome to wedding.com";
	}
	
	@GetMapping("/contact")
	public String ContactUS(){
		return "Gmail: srnagaraj098@gmail.com";
	} 
	
	@GetMapping("/nlogin")
	public String getnLoginMsg() {
		return "nlogin sucessful";
	}
	
}
