package rev.code.polymorphism;

public class Addition extends Value{

	public void SetValue(int x,int y) {
		this.x=x;
		this.y=y;
	}
	int getResult() {
		return x+y;
	}
	
}
