import java.sql.*;
public class mainn {
    public static void main(String[] args)throws ClassNotFoundException {
        try{
            Class.forName("oracle.jdbc.OracleDriver");
            System.out.println("Driver loaded successfully.");
        }
        catch(ClassNotFoundException e){
            System.out.println("Driver not found: " + e.getMessage());
            return;
        }
        String url = "jdbc:oracle:thin:@db.freesql.com:1521/23ai_34ui2";
        String user = "[Oracle Username]";      //use your Credentials
        String password = "[Oracle password]";  //use your password else regenerate in oracle and use it
        String sele ="INSERT INTO users (id, name, email,password) VALUES (1,'Ram', 'New Delhi','nani123')";
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to the database successfully.");
            Statement stmt = conn.createStatement();
            // stmt.executeUpdate();---- to update
            // stmt.executeQuery(); ---- to fetch
            int rowsAffected = stmt.executeUpdate(sele);
            if (rowsAffected > 0) {
                System.out.println("Record inserted successfully."+ rowsAffected + " row(s) affected.");
            } else {
                System.out.println("Insertion failed.");
            }

            stmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }

    }
}