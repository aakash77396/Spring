package AbstractClass;

public class Main extends A  {
	
	void display() {System.out.println("display in main");}
	public static void main(String[] args) {
		A b = new Main();
		System.out.println(b.a * 2);
		b.display();
	}
}

abstract class A {
int a = 2;
	void display() {
		System.out.println("display in abstract");
	}
}




