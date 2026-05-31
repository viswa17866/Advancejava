package learning_jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class drop {

    public static void main(String[] args) {

        try {
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/learning_adv_java?user=postgres&password=root";

            Connection connection = DriverManager.getConnection(url);

            String sql = "drop table students";

            Statement statement = connection.createStatement();

            statement.execute(sql);

            System.out.println("Table Dropped Successfully");

            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}