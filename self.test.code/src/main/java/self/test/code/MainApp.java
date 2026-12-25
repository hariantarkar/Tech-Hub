package self.test.code;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new AnnotationConfigApplicationContext(Config.class);
		
		JdbcTemplate template=(JdbcTemplate)context.getBean("template");
		
		if(template!=null) {
			System.out.print("database is connected....");
			try {
			//template.execute("insert into company values('1','TCS','Pune')");
			//template.update("delete from company where id=0");
			
			//template.execute("alter table company add column type varchar(200)");
			//template.execute("update company set type='IT service'where id=1");
		
			
			/*
			 * int result=
			 * template.update("insert into employee values('2','ram',30000,1)"); if(result
			 * >0) { System.out.print("\n employee added successful"); }
			 */
				
				Scanner sc=new Scanner(System.in);
				System.out.println("enter employee id ,name ,sal and company id");
				int id=sc.nextInt();
				String name=sc.nextLine();
				sc.nextLine();
				int sal=sc.nextInt();
				int com_id=sc.nextInt();
				
				
				int results =template.update("insert into employee value(?,?,?,?)",new PreparedStatementSetter() {

					@Override
					public void setValues(PreparedStatement ps) throws SQLException {
						// TODO Auto-generated method stub
						ps.setLong(1, id);
						ps.setNString(2, name);
						ps.setLong(3,sal);
						ps.setLong(4,com_id);
					}
					
				});
				if(results >0) {
					System.out.println("Run time employee information added...");
					
				}
				
				
				
				
			     String sql = "select * from employee";
				
				  RowMapper<Employee> mapper = (rs, rowNum) -> {

			            Employee emp = new Employee();

			            emp.setId(rs.getInt("id"));
			            emp.setEmp_name(rs.getString("emp_name"));
			            emp.setSal(rs.getInt("sal"));
			            emp.setCom_id(rs.getInt("com_id"));

			            return emp;
			        };
			        List<Employee>list=template.query(sql, mapper);
			        System.out.println("\nemployee details:...");
			        
			        for(Employee e:list) {
			        	System.out.println(e.getId()+"\t"+e.getEmp_name()+"\t"+e.getSal()+"\t"+e.getCom_id());
			        	
			        }
				
				
				
				
			}catch(Exception e) {
				System.out.print("\n Erorr : "+e.getMessage());
			    e.printStackTrace();

			}
		}
		else {
			System.out.print("database is connect");
		}
		
	}

}
