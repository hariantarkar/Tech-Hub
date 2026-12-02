package practice.code;

public class StringDigitSum {

	public static void main(String[] args) {

		String str="hari123antarkar";
		int sum=0;
		for(char c:str.toCharArray()) {
			int digit= c-'0';
			
			if(digit >= 0 && digit <=9) {

				sum=sum+digit;
			}
			
		}

		System.out.print(sum);

	}

}
