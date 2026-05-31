package learning_jdbc;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Connection;

public class createtable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://localhost:5432/learning_adv_java?user=postgres&password=root";
			Connection connection=DriverManager.getConnection(url);
			String sql="create table students(sid integer primary key,Name character varying,mobile bigint)";
			Statement statement=connection.createStatement();
			statement.execute(sql);
			System.out.println("table created successfully");
			connection.close();
			}
			catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		  catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		  }
	}

}
