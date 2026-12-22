package designPattern;

public class BuilderPattern {
	public static void main(String[] args) {
		Student s1 = new Student.Builder()
				.setName("Aakash").
				setId(101).
				setAge(23).
				build();
		System.out.println(s1);
	}
}


class Student {
	private String name;
	private int age;
	private int id;
	private String course;
	
	private Student(Builder b)
	{
		this.name= b.name;
		this.age = b.age;
		this.id = b.id;
		this.course = course;
	}
	
	public static class Builder
	{
		private String name;
		private int age;
		private int id;
		private String course;
		
		public Builder setName(String name)
		{
			this.name =name;
			return this;
		}
		
		public Builder setAge(int age)
		{
			this.age = age;
			return this;
		}
		public Builder setId(int id)
		{
			this.id = id;
			return this;
		}
		
		public Builder setCourse(String course)
		{
			this.course = course;
			return this;
		}
		
		public Student build()
		{
			return new Student(this);
		}
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", id=" + id + ", course=" + course + "]";
	}
	
	
}
