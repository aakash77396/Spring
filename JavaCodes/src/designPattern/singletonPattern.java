package designPattern;

public class singletonPattern {
	public static void main(String[] args) {
		DatabaseConnection d1 = DatabaseConnection.getObj();
		DatabaseConnection d2 = DatabaseConnection.getObj();
		DatabaseConnection d3 = DatabaseConnection.getObj();
		
		System.out.println(d1==d2);
		System.out.println(d1==d3);
	}
}

class DatabaseConnection{

	private DatabaseConnection() {
		super();
	}
	
	private static class Connection{
		public static DatabaseConnection obj = new DatabaseConnection();
	}
	
	public static DatabaseConnection getObj()
	{
		return Connection.obj;
	}
	
	
}