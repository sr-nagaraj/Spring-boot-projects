package in.nagu.service;

import java.util.List;

import org.springframework.stereotype.Service;

import in.nagu.entity.Employee;
import in.nagu.repo.EmployeeRepo;

@Service
public class EmployeeService {

	private EmployeeRepo empRepo;
	
	public EmployeeService(EmployeeRepo empRepo) {

		this.empRepo = empRepo;
	}
	public void getEmpsByDept(String dept) {
		List<Employee> emps = empRepo.findByEmpDepmt(dept);
		emps.forEach(System.out::println);
	}
	
	public void saveEmployee() {
		Employee emp1 = new Employee();
		emp1.setEmpName("Nagu");
		emp1.setEmpId(101);
		emp1.setEmpSalary(20000.00);
		emp1.setEmpDepmt("Sales");
		
		empRepo.save(emp1);
	}
}
