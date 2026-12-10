package OnlineExamApplication;

public class OnlineExam {
	private String studentName;
	private String subjectName;
	
	public OnlineExam() {
		System.out.println("Online Exam Object Created");
	}
	
	public void init() {
		System.out.println("Exam Environment Initialized");
	}
	
	public void destroy() {
		System.out.println("Exam Environment Closed");
	}
	
	public void startExam() {
		System.out.println("Student Name: "+ this.studentName);
		System.out.println("Subject Name: "+ this.subjectName);
	}
	
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	
	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}
	
	@Override
	public String toString() {
		return "OnlineExam [studentName=" + studentName + ", subjectName=" + subjectName + "]";
	}
	
	
}
