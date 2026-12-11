package practice.code;

public class MissingNumArr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int arr[]= {1,3,5,7,9};
		
		for(int i=1;i<10;i++) {
			
			boolean found=false;
			for(int j=0;j<arr.length;j++) {
				
				if(arr[j]==i) {
					found=true;
					
				}
			}
			if(!found) {
				System.out.print(i);
			}
		}
	}

}
