package rev.code;

public class EncapsulationApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Authenticate t=new Authenticate();
		Student s=new Student();
		Course c=new Course();
		
		s.setId(1);
		s.setName("sham");
		s.setAddress("beed");
		s.setAge(22);
		s.setContact(1234565453);
		
		c.setId(2);
		c.setName("Java");
		c.setFees(12000);
		c.setDuration("Nine months");
		
		t.setStudent(s);
		t.setCourse(c);
		t.UserVerify("admin");
		
	}

}
