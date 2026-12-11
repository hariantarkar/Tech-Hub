package self.test.code;

/**
 * timeInMinutes is a numeric value. Convert the numeric time in minutes to
 * string of format hours:minutes.
 * 
 * For example:
 * 
 * 126 minutes -> "2:6"
 * 60 minutes -> "1:0"
 * 35 minutes -> "0:35"
 */

public class TimeConvert {
	
	public String execute(int timeInminutes) {
		
		int hours=timeInminutes/60;
		int minutes=timeInminutes%60;
		
		
		return "\""+hours + ":"+ minutes +"\"";
		
	}
	
	public static void main(String x[]) {
		
		TimeConvert st=new TimeConvert();
		
		System.out.print(st.execute(90));
		
	}
}


