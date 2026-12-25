package rev.code;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MissingNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {1,2,4,7,8,10};
		int min=a[0];
		int max=a[0];
		for(int i=0;i<a.length;i++) {
		if(a[i]>max)
		{
			max=a[i];
		}
		if(a[i]<min) {
			min=a[i];
		}
		}
		
		for(int i=min;i<=max;i++) {
			boolean found=false;
			for(int j=0;j<a.length;j++) {
				
				if(a[j]==i) {
					found=true;
					break;
				}
			}
			if(!found) {
				System.out.print(i+"\t");
			}
			
		}
	}

}
