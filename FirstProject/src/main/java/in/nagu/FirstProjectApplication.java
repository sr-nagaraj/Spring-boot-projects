package in.nagu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.nagu.userservice.UserService;

@SpringBootApplication
public class FirstProjectApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context =
				SpringApplication.run(FirstProjectApplication.class, args);
		
	UserService service =	context.getBean(UserService.class);
		 service.getUserName(100);
		 service.getUserName(200);
		// service.getName("ks");
	}
	
   
}
