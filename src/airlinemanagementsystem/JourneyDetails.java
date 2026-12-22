package airlinemanagementsystem;

import javax.swing.*; // swing frames
import java.awt.*; // used for color
import java.sql.*; // used for sql connection
import java.awt.event.*;
import net.proteanit.sql.DbUtils; // DbUtils is a utility class used to display database records inside a Java Swing JTable.

public class JourneyDetails extends JFrame implements ActionListener{
    JTable table;
    JTextField pnr;
    JButton show;
     public JourneyDetails(){
         
         getContentPane().setBackground(Color.WHITE);
         setLayout(null);
         
         JLabel lblpnr = new JLabel("PNR Details");
         lblpnr.setFont(new Font("Tahoma",Font.PLAIN,16));
         lblpnr.setBounds(50,50,100,25);
         add(lblpnr);
         
         pnr = new JTextField();
         pnr.setBounds(160,50,120,25);
         add(pnr);
         
         show = new JButton("Show Details");
         show.setBackground(Color.BLACK);
         show.setForeground(Color.WHITE);
         show.setBounds(290,50,120,25);
         show.addActionListener(this);
         add(show);
         
         
         table = new JTable();

         JScrollPane jsp = new JScrollPane(table); // Adds a scroll bar to the JTable so we can scroll through the records
         jsp.setBounds(0,100,800,150);
         jsp.setBackground(Color.WHITE);
         add(jsp);
         
         setSize(700,500);
         setLocationRelativeTo(null);
         setVisible(true);
     }
    public void actionPerformed(ActionEvent ae){
        try{
             Conn conn = new Conn();
             
             // Executes the SELECT query and stores the retrieved flight records in a ResultSet
             ResultSet rs = conn.s.executeQuery("select * from reservation where PNR='"+pnr.getText()+"'"); // ResultSet is a container that holds the data returned by a SQL SELECT query.
             
             // Checks whether the ResultSet is empty and displays an error message if no records are found
             if (!rs.isBeforeFirst()){
                 JOptionPane.showMessageDialog(null,"Information Not Found");
                 return;
             }
             table.setModel(DbUtils.resultSetToTableModel(rs)); // // Converts the database ResultSet into a table model so the records can be displayed in a JTable.
         
         }catch(Exception e){
             e.printStackTrace();
         }
    }
    public static void main(String args[]){
        new JourneyDetails();

    }
}