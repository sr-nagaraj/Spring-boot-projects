package in.nagu.service;

import org.springframework.stereotype.Service;

import in.nagu.entity.NewEmployee;
import in.nagu.repo.EmployeeRepo;
@Service
public class EmployeeService {

	private EmployeeRepo empRepo;
	
	public EmployeeService(EmployeeRepo empRepo) {
		 this.empRepo=empRepo; 
		 System.out.println(this.empRepo.getClass().getName());
	}
	public void saveEmployee() {
		NewEmployee emp1 = new NewEmployee();
		
		emp1.setId(101);
		emp1.setName("Ajay");
		emp1.setSalary(3000.00);
		emp1.setEmpDept("SAP");
		empRepo.save(emp1);	
		
		NewEmployee emp2 = new NewEmployee();
		
		emp2.setId(102);
		emp2.setName("Kiran");
		emp2.setSalary(30000.00);
		emp2.setEmpDept("CA");
		empRepo.save(emp2);	
		
	}
}
