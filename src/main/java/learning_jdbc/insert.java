package learning_jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class insert{

    public static void main(String[] args) {

        try {
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/learning_adv_java?user=postgres&password=root";

            Connection connection = DriverManager.getConnection(url);

            String sql = "insert into students values(1,'Viswa',9876543210)";

            Statement statement = connection.createStatement();

            statement.executeUpdate(sql);

            System.out.println("Data Inserted Successfully");

            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}