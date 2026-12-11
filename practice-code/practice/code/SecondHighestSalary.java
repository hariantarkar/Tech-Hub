package practice.code;
import java.util.*;
public class SecondHighestSalary {

	
	public static void main(String[] args) {
		
			List<Integer>list=Arrays.asList(5000,20000,50000,50000,80000,10000);
			Integer a[]= {1,2,9,10,23,12,5,4};
			
			Set<Integer>set=new TreeSet<Integer>(list);
			List<Integer>list2=new ArrayList<Integer>(set);
			
			System.out.print(list2.get(list2.size()-2));
			
	}

}
