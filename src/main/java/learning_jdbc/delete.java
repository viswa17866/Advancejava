package learning_jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class delete {

    public static void main(String[] args) {

        try {
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/learning_adv_java?user=postgres&password=root";

            Connection connection = DriverManager.getConnection(url);

            String sql = "delete from students where sid=1";

            Statement statement = connection.createStatement();

            int rows = statement.executeUpdate(sql);

            System.out.println(rows + " Row Deleted Successfully");

            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}