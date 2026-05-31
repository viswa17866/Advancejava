package learning_jdbc;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Properties;

public class JdbcConnection {

    public static void main(String[] args) {

        try {

            // Load properties file
            FileInputStream fis =
                    new FileInputStream("db.properties");

            Properties properties = new Properties();
            properties.load(fis);

            // Read values from properties file
            String driver = properties.getProperty("driver");
            String url = properties.getProperty("url");
            String username = properties.getProperty("username");
            String password = properties.getProperty("password");

            // Load Driver
            Class.forName(driver);

            // Create Connection
            Connection connection =
                    DriverManager.getConnection(url, username, password);

            // SQL Query
            String sql =
                    "insert into student values(5,'Viswa',50,true,'2002-05-10')";

            // Create Statement
            Statement statement = connection.createStatement();

            int rows = statement.executeUpdate(sql);

            System.out.println(rows + " Row Inserted Successfully!");

            // Close Resources
            statement.close();
            connection.close();
            fis.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}