package in.nagu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.nagu.service.EmployeeService;

@SpringBootApplication
public class SpringBootJpaProjectApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context =
				SpringApplication.run(SpringBootJpaProjectApplication.class, args);
		
		EmployeeService Service=
				context.getBean(EmployeeService.class);
		
		Service.saveEmployee();
	}

}
