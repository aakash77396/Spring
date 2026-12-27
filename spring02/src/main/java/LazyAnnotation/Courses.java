package LazyAnnotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class Courses {
	
	@Value("${courseId}")
	private int courseId;
	
	@Value("${courseName}")
	private String courseName;
}
