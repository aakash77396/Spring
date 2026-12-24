package designPattern;

public class PrototypeDesignPattern {
	public static void main(String[] args) throws CloneNotSupportedException {
		Employee e1 = new Employee("Aakash", 2000);
//		Employee e2 = e1;
		Employee e2 = e1.clone();
		e2.name = "rahul";
		
		System.out.println(e1);
		System.out.println("--------");
		System.out.println(e2);
	}
}

class Employee implements Cloneable
{
	String name;
	double salary;
	
	public Employee(String name, double salary) 
	{
		this.name=name;
		this.salary = salary;
	}
	
	public Employee clone() throws CloneNotSupportedException
	{
		return (Employee) super.clone();
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", salary=" + salary + "]";
	}
	
}
