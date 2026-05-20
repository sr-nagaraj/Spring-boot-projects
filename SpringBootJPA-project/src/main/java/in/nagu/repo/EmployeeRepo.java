package in.nagu.repo;

import org.springframework.data.repository.CrudRepository;

import in.nagu.entity.NewEmployee;

public interface EmployeeRepo extends CrudRepository<NewEmployee,Integer> {
	
	

}
