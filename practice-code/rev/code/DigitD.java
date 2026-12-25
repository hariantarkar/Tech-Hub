package rev.code;

public class DigitD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num=1012;
		
		int count=0,temp=num;
		while(temp>0) {
			
			int digit=temp%10;
			if(digit!=0 && num%digit==0) {
				count++;
			}
			temp=temp/10;
		}
		System.out.print(count);
		
	}

}
