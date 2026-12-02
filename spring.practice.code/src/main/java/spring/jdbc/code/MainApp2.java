package spring.jdbc.code;
import java.util.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

public class MainApp2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new AnnotationConfigApplicationContext(Confing1.class);
		
		//DriverManagerDataSource data=(DriverManagerDataSource)context.getBean("dataSource");
		JdbcTemplate template=(JdbcTemplate)context.getBean("template");
		if(template!=null) {
			System.out.print("database is connected....");
			template.execute("create database IF NOT EXISTS mydata");
		}
		else {
			System.out.print("database is not conntect...");
			
		}
		
	}

	

}
