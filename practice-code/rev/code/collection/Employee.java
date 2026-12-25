package rev.code.collection;

public class Employee implements Comparable<Object>{

	private int id;
	private String name;
	private int age;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	@Override
	public int compareTo(Object o) {
		// TODO Auto-generated method stub
		
		Employee  e=(Employee)o;
		if(this.id>e.id) {
			return 1;
		}
		else if(this.id<e.id) {
			return -1;
		}
		else {
			return 0;
		}
		
	}
	
	
	/*
	 * public String toString() {
	 * 
	 * return "Employee id:"+id+"\t name: "+name+"\t age: "+age; }
	 */
}
