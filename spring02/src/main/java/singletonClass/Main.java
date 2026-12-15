package singletonClass;


class singleton{
	
	private static singleton ref=null;
	
	private singleton() {
		
	}
	
	public static singleton getObject() {
		if(ref == null)
		{
			ref = new singleton();
		}
		return ref;
	}
	
}


public class Main {
	public static void main(String[] args) {
//		singleton s1 = new singleton();
		System.out.println(singleton.getObject().hashCode());
		
		System.out.println("------------");
		
//		singleton s2 = new singleton();
		System.out.println(singleton.getObject().hashCode());
	}
}
