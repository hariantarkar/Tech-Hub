package spring.practice.code.Nov;

import java.util.Date;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"spring.practice.code.Nov"})
public class Config {

	@Bean(name="d")
	public Date getDate()
	{
		return new Date();
	}
}
