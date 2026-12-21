package jdbcConnection;
import java.sql.*;

public class Main {
	public static void main(String[] args) throws SQLException {
		String url = "jdbc:mysql://127.0.0.1:3306/student";
		String username = "root";
		String password = "aakash@123";
		
		try {
			Connection con = DriverManager.getConnection(url, username, password);
			Statement st = con.createStatement();
			System.out.println("Database connect successfully");
		}catch (Exception e) {
			System.out.println(e);
		}
				
	}
}
