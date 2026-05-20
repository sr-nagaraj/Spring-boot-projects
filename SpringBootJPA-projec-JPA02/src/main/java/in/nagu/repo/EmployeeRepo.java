package in.nagu.repo;
import java.util.List;
import org.springframework.data.repository.CrudRepository;

import in.nagu.entity.Employee;

public interface EmployeeRepo extends CrudRepository<Employee,Integer>{

	
	public List<Employee> findB yEmpDepmt(String dept);
}
