package rev.code.polymorphism;

public class Calc {

	/*
	 * public void performOpration(Addition ad) {
	 * 
	 * int result=ad.getResult(); System.out.println(result);
	 * 
	 * } public void performOpration(Multiptication mul) {
	 * 
	 * int result=mul.getResult(); System.out.print(result);
	 * 
	 * }
	 */
	public void performOpration(Value v) {
		
		int result=v.getResult();
		System.out.println(result);
		
	}
}
