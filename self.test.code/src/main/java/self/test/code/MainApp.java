package self.test.code;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new AnnotationConfigApplicationContext(Config.class);
		
		JdbcTemplate template=(JdbcTemplate)context.getBean("template");
		
		if(template!=null) {
			System.out.print("database is connected....");
		
			//template.execute("insert into company values('1','TCS','Pune')");
			//template.update("delete from company where id=0");
			
			//template.execute("alter table company add column type varchar(200)");
			//template.execute("update company set type='IT service'where id=1");
		
			try {
					int result=	template.update("insert into employee values('2','ram',30000,1)");
					if(result >0) {
						System.out.print("\n employee added successful");
						}
			}catch(Exception e) {
				System.out.print("\n employee not added "+e.getMessage());
				
			}
		}
		else {
			System.out.print("database is connect");
		}
		
	}

}
