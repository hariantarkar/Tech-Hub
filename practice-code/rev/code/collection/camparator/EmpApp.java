package rev.code.collection.camparator;
import java.util.*;
public class EmpApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Employee>al=new ArrayList<Employee>();
		Employee e=new Employee();
		
		e.setId(01);
		e.setName("manesh");
		e.setAge(100);
		
		Employee e2=new Employee();
		
		e2.setId(02);
		e2.setName("ganesh");
		e2.setAge(10);
		
		al.add(e);
		al.add(e2);
		
		for(Object obj:al) {
			Employee emp1=(Employee)obj;
			
			System.out.println(emp1.getId()+"\t"+emp1.getName()+"\t"+emp1.getAge());
		}
		
		System.out.println("after sort by employee age :");
		
		Comparator<Employee> c=new EmployeeSortByAge();
		
		Collections.sort(al,c);
		
		for(Object obj:al) {
			Employee emp1=(Employee)obj;
			
			System.out.println(emp1.getId()+"\t"+emp1.getName()+"\t"+emp1.getAge());
		}
	}

}

