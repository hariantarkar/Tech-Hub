package spring.practice.code.Nov;

import java.util.Date;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new AnnotationConfigApplicationContext(Config.class);
		
		Object obj=context.getBean("com");
		Company c=(Company)obj;
		c.show();
		Date d=(Date)context.getBean("d");
		System.out.print(d);
		
		
	}

}
