package practice.code;
import java.util.*;
public class DuplicatEleArr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {1,2,2,3,4,5,4,3,4,4,4,4,4,4,4};
		
		List<Integer>list=new ArrayList<Integer>();
		for(int i=0;i<arr.length;i++) {
			
			if(!list.contains(arr[i])) {
				list.add(arr[i]);
				
			}
		}
		System.out.print(list);
		
	}
}


