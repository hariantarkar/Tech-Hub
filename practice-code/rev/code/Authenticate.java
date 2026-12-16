package rev.code;

public class Authenticate {
	Student std;
	Course c;
	public void setStudent(Student std) {
		this.std=std;
	}
	public void setCourse(Course c) {
		this.c=c;
	}
	
	void UserVerify(String user) {
		
		if(user.equals("admin")) {
			System.out.println(std.getId()+"\t"+std.getName()+"\t"+std.getAddress()+"\t"+std.getAge()+"\t"+std.getContact());
			System.out.print(c.getId()+"\t"+c.getName()+"\t"+c.getDuration()+"\t"+c.getFees());
			
		}
		else if(user.equals("teacher")) {
			System.out.println(std.getId()+"\t"+std.getName());
			System.out.print(c.getId()+"\t"+c.getName()+"\t"+c.getDuration());
		}
		else if(user.equals("studentManager")) {
			System.out.println(std.getId()+"\t"+std.getName()+"\t"+std.getAddress()+"\t"+std.getAge()+"\t"+std.getContact());
			
		}
	}
	
}
