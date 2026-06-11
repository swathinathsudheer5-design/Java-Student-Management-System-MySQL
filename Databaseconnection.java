import java.sql.Connection;
import java.sql.DriverManager;

public class Databaseconnection {

    public static void main(String[] args) {

        try {

            Connection con = DriverManager.getConnection(

    "jdbc:mysql://localhost:3306/studentdbs",
    "root",
    "YOUR PASSWORD"
);

String sql = "INSERT INTO students VALUES (2,'Arun',88)";

java.sql.Statement stmt = con.createStatement();

stmt.executeUpdate(sql);

System.out.println("Student Added Successfully!");

con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
