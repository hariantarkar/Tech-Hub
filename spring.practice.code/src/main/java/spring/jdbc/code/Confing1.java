package spring.jdbc.code;
import java.util.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
@ComponentScan(basePackages = {"spring.jdbc.code"})
public class Confing1 {

	@Bean(name="dataSource")
	public  DriverManagerDataSource getDataSource() {
		
		DriverManagerDataSource dataSource=new DriverManagerDataSource();
		
		dataSource.setUsername("root");
		dataSource.setPassword("root");
		dataSource.setUrl("jdbc:mysql://localhost:3607/mysql");
		dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
		
		
		
		return dataSource;
		
	}
	@Bean(name="template")
	public JdbcTemplate getTemplate() {
		
		JdbcTemplate template=new JdbcTemplate();
		
		template.setDataSource(this.getDataSource());
		
		return template;
		
	}
	
}
