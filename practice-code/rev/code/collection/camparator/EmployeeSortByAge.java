package rev.code.collection.camparator;

import java.util.Comparator;

public class EmployeeSortByAge implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		// TODO Auto-generated method stub
		Employee  e1=(Employee)o1;
		Employee e2=(Employee)o2;
		if(e1.getAge()>e2.getAge()) {
			return 1;
			
		}
		else if(e1.getAge()<e2.getAge()) {
			return -1;
		}
		else {
			return 0;
		}
	}

}
