package practice.code;
import java.util.*;
public class CommonEleArr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Integer a[]= {1,2,3,4,5};
		int b[]= {2,3,4};
		
		Set<Integer>set=new HashSet<Integer>(Arrays.asList(a));
		Set<Integer>common=new LinkedHashSet<Integer>();
		
		for(int i:b) {
			if(set.contains(i)){
				common.add(i);
			}
			
		}
		System.out.print(common);
		
	}
}



