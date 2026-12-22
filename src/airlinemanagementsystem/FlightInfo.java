package airlinemanagementsystem;

import javax.swing.*; // swing frames
import java.awt.*; // used for color
import java.sql.*; // used for sql connection
import net.proteanit.sql.DbUtils; // DbUtils is a utility class used to display database records inside a Java Swing JTable.

public class FlightInfo extends JFrame{
    
     public FlightInfo(){
         
         getContentPane().setBackground(Color.WHITE);
         setLayout(null);
         
         JTable table = new JTable();
         
         try{
             Conn conn = new Conn();
             
             // Executes the SELECT query and stores the retrieved flight records in a ResultSet
             ResultSet rs = conn.s.executeQuery("select * from flight"); // ResultSet is a container that holds the data returned by a SQL SELECT query.
             
             table.setModel(DbUtils.resultSetToTableModel(rs)); // // Converts the database ResultSet into a table model so the records can be displayed in a JTable.
         
         }catch(Exception e){
             e.printStackTrace();
         }
         
         JScrollPane jsp = new JScrollPane(table); // Adds a scroll bar to the JTable so we can scroll through the records
         jsp.setBounds(0,0,800,500);
         add(jsp);
         
         setSize(700,500);
         setLocationRelativeTo(null);
         setVisible(true);
     }
             
    public static void main(String args[]){
        new FlightInfo();

    }
}