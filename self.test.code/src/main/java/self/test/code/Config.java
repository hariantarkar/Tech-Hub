package self.test.code;

import java.sql.DriverManager;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

public class Config {

	@Bean(name="dataSource")
	public DriverManagerDataSource getDataSource() {
		
		DriverManagerDataSource data=new DriverManagerDataSource();
		data.setUsername("root");
		data.setPassword("root");
		data.setUrl("jdbc:mysql://localhost:3307/jdbcRevApp");
		data.setDriverClassName("com.mysql.cj.jdbc.Driver");
		
		
		return data;
	}
	
	
	@Bean(name="template")
	JdbcTemplate getJdbcTemplate() {
		JdbcTemplate template=new  JdbcTemplate();
		
		template.setDataSource(getDataSource());
		
		return template;
	}
	
}
