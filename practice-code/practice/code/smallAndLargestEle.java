package practice.code;
import java.util.*;
public class smallAndLargestEle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Integer a[]= {12,2,11,4,7,10,25};
		
		Set<Integer>set=new TreeSet<Integer>(Arrays.asList(a));
		
		List<Integer>list=new ArrayList<Integer>(set);
		System.out.println("smallest num: "+list.get(0));
		
		System.out.print("largest num: "+list.get(list.size()-1));
		
	}

}

