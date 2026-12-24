package PropertySourceLoading;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
@PropertySource("classpath:PropertySourceLoading/employee.properties")
public class EmployeeConfiguration {
	
	@Value("${ID}")
	private int ID;
	@Value("${name}")
	private String name;
	@Value("${dept}")
	private String dept;
	@Value("${sal}")
	private double sal;
}
