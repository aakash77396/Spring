package autowiring01;
import java.util.Set;

public class Courses {
	public Set<String> courseName;

	public void setCourseName(Set<String> courseName) {
		this.courseName = courseName;
	}

	@Override
	public String toString() {
		return "Courses [courseName=" + courseName + "]";
	}
	
	
}
