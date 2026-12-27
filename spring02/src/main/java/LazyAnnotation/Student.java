package LazyAnnotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Lazy
@Data
@PropertySource({"classpath:LazyAnnotation/application.properties"})
public class Student {
	
	@Value("${studentId}")
	private int studentId;
	
	@Value("${studentName}")
	private String studentName;
	
	@Autowired
	private Courses courses;
}
