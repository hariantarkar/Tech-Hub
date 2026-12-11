package practice.code;
import java.util.*;
public class MinNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer>list=Arrays.asList(11,44,7,9);
		
		int min=list.get(0);
		
		for(int num:list) {
			
			if(num < min) {
				min=num;
			}
		}
		System.out.print(min);
		
	}
	

}
