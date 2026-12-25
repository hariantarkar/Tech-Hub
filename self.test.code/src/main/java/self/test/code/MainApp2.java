package self.test.code;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;

public class MainApp2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ApplicationContext context=new ClassPathXmlApplicationContext("coon.xml");
		
		JdbcTemplate template=(JdbcTemplate)context.getBean("template");
		
		if(template!=null) {
			System.out.println("database is contected...");
			
			Scanner sc=new Scanner(System.in);
			try {
				
				/*
				 * int
				 * result=template.update("insert into company values('2','Wipro','pune','IT')"
				 * );
				 * 
				 * if(result>0) { System.out.print("new company added ...."); }
				 */
				
				/*
				 * Scanner sc=new Scanner(System.in);
				 * System.out.println("enter employee company id and name and location and type"
				 * ); int id=sc.nextInt(); sc.nextLine(); String name=sc.nextLine(); String
				 * location=sc.nextLine(); String type=sc.nextLine();
				 * 
				 * 
				 * int results=template.update("insert into company values(?,?,?,?)",new
				 * PreparedStatementSetter() {
				 * 
				 * public void setValues(PreparedStatement ps)throws SQLException {
				 * 
				 * ps.setLong(1,id); ps.setNString(2,name); ps.setString(3,location);
				 * ps.setString(4,type);
				 * 
				 * } }); if(results >0) {
				 * System.out.println("new company added successful at run time paramter");
				 * 
				 * }
				 */
				
				
				/*
				 * String sql="select *from employee";
				 * 
				 * RowMapper<Employee>mapper=(rs,rowNum)->{
				 * 
				 * Employee e=new Employee();
				 * 
				 * e.setId(rs.getInt("id")); e.setEmp_name(rs.getString("emp_name"));
				 * e.setSal(rs.getInt("sal")); e.setCom_id(rs.getInt("com_id")); return e;
				 * 
				 * 
				 * };
				 * 
				 * List<Employee>list=template.query(sql, mapper);
				 * 
				 * for(Employee emp:list) {
				 * System.out.println(emp.getId()+"\t"+emp.getEmp_name()+"\t"+emp.getSal()+"\t"+
				 * emp.getCom_id()); }
				 */
				
				System.out.println("enter company name and new location which you want update company location using the name" );
				String name=sc.nextLine();
				String newLocation=sc.nextLine();
				int result=template.update("update company set location=? where name=?",newLocation,name);
				if(result >0) {
					System.out.print("company location updated");
					
				}
			}catch(Exception e) {
				System.out.println("Erorr:- "+e.getMessage());
				
			}
			
			
			
			
			
			
		}
		else {
			System.out.print("database is not contect..");
		}
	}

}
