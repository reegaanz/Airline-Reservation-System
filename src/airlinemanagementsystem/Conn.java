package airlinemanagementsystem;
import java.sql.*; // DATABASE CONNECTION

public class Conn {
    
    Connection c;
    Statement s;
    
    public Conn(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver"); // LINK OF DRIVER FROM JAR FILE(LIBRARIES).
            c=DriverManager.getConnection("jdbc:mysql:///airlinemanagementsystem","root","Regan@2006"); // DATA BASE URL FOR DB CONNECTION // creeates the connect string
            s=c.createStatement(); // creates the statement
        }
        catch(Exception e){
            e.printStackTrace(); 
        }
}
}