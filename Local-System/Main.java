import java.sql.*;
public class Main {
    public static void main(String[] args)throws ClassNotFoundException {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully.");
        }
        catch(ClassNotFoundException e){
            System.out.println("Driver not found: " + e.getMessage());
            return;
        }
        String url = "jdbc:mysql://localhost:3306/jdbc";
        String user = "root";             //use your username or "root"
        String password = "";         //use your password or ""
        String sele ="SELECT * FROM users";
        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to the database successfully.");
            Statement stmt = conn.createStatement();
            ResultSet rs=stmt.executeQuery(sele);
            while(rs.next()){
                int id=rs.getInt("id");
                String name=rs.getString("name");
                String email=rs.getString("email");
                String pass=rs.getString("password");
                System.out.println("ID: " + id + ", Name: " + name + ", email: " + email + ", password: " + pass);
            }
            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }

    }
}