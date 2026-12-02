package spring.practice.code.Nov;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
@Component("com")
@Scope("prototype")
public class Company {

	@Autowired
	Employee employee;
	public Company(Employee employee) {
		// TODO Auto-generated constructor stub
		this.employee=employee;
	}
	public void show() {
		System.out.println(employee.getId()+"\t"+employee.getName()+"\t"+employee.getAddress());
		
	}
	
}
