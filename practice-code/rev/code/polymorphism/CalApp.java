package rev.code.polymorphism;

public class CalApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 * Addition a=new Addition(); a.SetValue(10, 20);
		 * 
		 * Calc c=new Calc(); c.performOpration(a);
		 * 
		 * Multiptication mul=new Multiptication(); mul.setValue(10, 10);
		 * 
		 * c.performOpration(mul);
		 */
		Value v=null;
		v=new Addition();
		
		v.setValue(2, 2);
		Calc c=new Calc();
		c.performOpration(v);
		
		v=new Multiptication();
		v.setValue(5, 5);
		c.performOpration(v);
		
		

	}

}
