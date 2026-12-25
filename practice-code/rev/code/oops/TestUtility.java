package rev.code.oops;

public class TestUtility {

	private TestUtility() {
		System.out.println("test utility class private constructor called");
	}
	public static void Test() {
		TestUtility s=new TestUtility();
		System.out.print("hello....");
	}
	
}
