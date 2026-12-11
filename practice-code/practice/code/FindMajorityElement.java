package practice.code;

public class FindMajorityElement {
	
	public static void main(String x[]) {
	
	
		int a[]= {1,2,2,2,2,2,2,2,3,4,2,5,2,6,2};
		int element=-1;boolean found=false;
		for(int i=0;i<a.length;i++ ) {
			int count=0;
			int majority=a[i];
			
			for(int j=i+1;j<a.length-1;j++) {
				if(majority==a[j]) {
					count++;
					majority=a[j];
					
					
				}
				if(count >a.length/2) {
					element=majority;
					found=true;
				}
			}
			
		}
		if(found) {
			System.out.print("majority element is:"+element);
		}
		else {
			System.out.print("majority element is:"+element);

		}
	}
}
