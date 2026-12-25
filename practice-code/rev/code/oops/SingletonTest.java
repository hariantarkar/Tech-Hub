package rev.code.oops;

public class SingletonTest {

	static SingletonTest test=null;
	private SingletonTest() {
		System.out.println("singleton class constructor");
	}
	
	public static SingletonTest getInstance() {
		
		if(test==null) {
			test=new SingletonTest();
			
		}
		return test;
	}
}
