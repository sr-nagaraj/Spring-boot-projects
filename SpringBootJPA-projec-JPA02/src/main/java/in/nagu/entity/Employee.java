package in.nagu.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {

	@Id
	private Integer EmpId;
	private String EmpName;
	private Double EmpSalary;
	private String EmpDepmt;
	
	public Employee() {
		
	}
	public Integer getEmpId() {
		return EmpId;
	}
	public String getEmpName() {
		return EmpName;
	}
	public Double getEmpSalary() {
		return EmpSalary;
	}
	public String getEmpDepmt() {
		return EmpDepmt;
	}
	public void setEmpId(Integer empId) {
		EmpId = empId;
	}
	public void setEmpName(String empName) {
		EmpName = empName;
	}
	public void setEmpSalary(Double empSalary) {
		EmpSalary = empSalary;
	}
	public void setEmpDepmt(String empDepmt) {
		EmpDepmt = empDepmt;
	}
	public Employee(Integer empId, String empName, Double empSalary, String empDepmt) {
		super();
		EmpId = empId;
		EmpName = empName;
		EmpSalary = empSalary;
		EmpDepmt = empDepmt;
	}
	
	
	
	
}
