package ATMSimulatorSystem;
import java.sql.*; 

public class Conn {
    Connection c;
    Statement s;
    
    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            // Corrected URL to connect to a local MySQL server
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bankmanagementsystem", "root", "Pranit#6263");
            s = c.createStatement();
        } catch (Exception e) {
            System.out.println(e);
        } 
    }
}