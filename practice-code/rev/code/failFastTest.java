package rev.code;
import java.util.*;
public class failFastTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer>list=new ArrayList<>(Arrays.asList(1,2,4,5,6,7,8));
		
		Iterator<Integer> i=list.iterator();
		int sum=0;
		while(i.hasNext()) {
			Object obj=i.next();
			 if (obj instanceof Integer) {
				sum+= (Integer) obj;
				
			}
		}
	System.out.println(sum);
	}
}
