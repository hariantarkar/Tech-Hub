package rev.code.collection;
import java.util.*;
public class EmpApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Employee>emp=new ArrayList<Employee>();
		
		Employee e1=new Employee();
		e1.setId(25);
		e1.setName("sham");
		e1.setAge(23);
		
		Employee e2=new Employee();
		e2.setId(20);
		e2.setName("ram");
		e2.setAge(20);
		
		emp.add(e1);
		emp.add(e2);
		
		for(Object obj:emp) {
			Employee e=(Employee)obj;
			System.out.println(e.getId()+"\t"+e.getName()+"\t"+e.getAge());
			
			
		}
		Collections.sort(emp);
		System.out.print("After shorting:\n");
		
		for(Object obj:emp) {
			Employee e=(Employee)obj;
			System.out.println(e.getId()+"\t"+e.getName()+"\t"+e.getAge());
			
			
		}
		
	}

}
