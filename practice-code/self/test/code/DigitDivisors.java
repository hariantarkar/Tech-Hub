package self.test.code;
/*
Question:
Given a positive integer, count how many of its digits **evenly divide** the number itself.

A digit evenly divides a number if the number modulo digit equals 0.
Ignore any zero digits.

Examples:
Input: 1012 → Output: 3 (1, 1, 2 divide 1012)
Input: 1234 → Output: 2 (1 and 2 divide 1234)
Input: 111 → Output: 3 (all 1s divide 111)

Return:
- An integer representing the count of digits that divide the original number.

Input: 1012
Output: 3
*/
public class DigitDivisors {
	
	public int CountDigitD(int num) {
		
		String str=String.valueOf(num);
		int count=0;
		for(char ch:str.toCharArray()) {
			
			int digit=ch-'0';
			if(digit !=0 && num%digit==0) {
				count++;
			}
		}
		return count;
	}
	
	public static void main(String x[]) {
		
		DigitDivisors digitd=new DigitDivisors();
		
		System.out.print(digitd.CountDigitD(1012));
		
		
	}
	
}

