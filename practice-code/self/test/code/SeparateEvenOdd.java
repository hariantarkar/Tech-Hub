package self.test.code;
import java.util.*;

/**
 
Write a program to seprate Even and Odd numbers.
    - Input will be an integer number.
    - Output must be a map containing 2 lists of even digits and odd digits.
    - Order of the digits given in the input must be same.
    - Ignore anything other than numers from the input.

Example	

Input: 482913
Output: [4, 8, 2], [9, 1, 3]

*/

public class SeparateEvenOdd {
	private static final String even="even";
	private static final String odd="odd";
	public Map<String,List<Integer>>execute(int num){
		
		List<Integer>even=new ArrayList<Integer>();
		List<Integer>odd=new ArrayList<Integer>();
		
		String str=String.valueOf(num);
		for(char ch:str.toCharArray()) {
			
			int digit=ch-'0';
			if(digit%2==0) {
				even.add(digit);
			}
			else {
				odd.add(digit);
			}
			
		}
		Map<String,List<Integer>>map=new LinkedHashMap<String, List<Integer>>();
		map.put(SeparateEvenOdd.even,even);
		map.put(SeparateEvenOdd.odd, odd);
		
		return map;
	}
	public static void main(String x[]) {
		
	
		SeparateEvenOdd sp=new SeparateEvenOdd();
	
	System.out.print(sp.execute(123456789));
	
		
	}
}


