package RecordClass;

public class Record {
	public static void main(String[] args) {
		Student s1 = new Student(101,"AAKASH");
		System.out.println(s1);
	}
}

record Student(int id, String name){
//	if(id<=0)
//	{
//		 throw new IllegalArgumentException("Invalid Id");
//	}
}