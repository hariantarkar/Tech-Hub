package self.test.code;

/*

Question: Reverse the characters of the following string and return the same back to the invoking class.

text="skcor avaj"
*/
public class StringReverse {

	public String execute(String str) {
		
		StringBuilder sb=new StringBuilder(str).reverse();
		
		return sb.toString();
		
		
		
		
	}
	
	public static void main(String x[]) {
		
	StringReverse st=new StringReverse();
	
	String str="hari";
	System.out.print(st.execute(str));
	
	

	

}
}

