package practice.code;
import java.util.*;
public class MaxNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer>list=Arrays.asList(1,22,111,4,3);
		
		int max=list.get(0);
		
		for(int num:list) {
			if(num >max) {
				max=num;
			}
		}
		System.out.print(max);
		
	}

}
