package in.nagu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class NewEmployee {

	public NewEmployee() {
		
	}
	@Id
	private Integer Id;
	private String Name;
	private String empDept;
	private Double Salary;
	
	
	public Integer getId() {
		return Id;
	}
	public String getName() {
		return Name;
	}
	public String getEmpDept() {
		return empDept;
	}
	public Double getSalary() {
		return Salary;
	}
	public void setId(Integer id) {
		Id = id;
	}
	public void setName(String name) {
		Name = name;
	}
	public void setEmpDept(String empDept) {
		this.empDept = empDept;
	}
	public void setSalary(Double salary) {
		Salary = salary;
	}
	
	public NewEmployee(Integer id, String name, String empDept, Double salary) {
		super();
		Id = id;
		Name = name;
		this.empDept = empDept;
		Salary = salary;
	}
	

}
