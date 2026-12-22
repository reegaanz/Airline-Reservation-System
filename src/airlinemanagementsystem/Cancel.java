package airlinemanagementsystem;

import javax.swing.*; // used for frame (Swing libraries)
import java.awt.*; // used to import colors
import java.awt.event.*; // used to perform actions
import java.sql.*; // sql db connection
import java.util.*;

public class Cancel extends JFrame implements ActionListener{ // used to perform action on buttons
    // global decalaration
    JTextField tfpnr;
    JLabel tfname,tfcancelno,tffcode,tfdateoftravel;
    JButton fetchButton,cancel;
    
    public Cancel(){
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        Random random = new Random();
        
        JLabel heading = new JLabel("CANCELLATION");
        heading.setBounds(180,20,250,35);
        heading.setHorizontalAlignment(JLabel.CENTER);
        heading.setFont(new Font("Poppins",Font.BOLD,30)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        heading.setForeground(Color.BLACK); // color of the font can be given through this
        add(heading);
        
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/cancel.jpg"));
        Image i2 = i1.getImage().getScaledInstance(250, 250,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(470,120,250,250);
        add(image);
        
        JLabel lblpnr = new JLabel("PNR Number");
        lblpnr.setBounds(60,80,150,25);
        lblpnr.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblpnr.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblpnr);
        
        tfpnr = new JTextField();
        tfpnr.setBounds(220,80,150,25); // label cooridnates
        add(tfpnr);
        
        fetchButton = new JButton("Show Details");
        fetchButton.setBackground(Color.BLACK);
        fetchButton.setForeground(Color.WHITE);
        fetchButton.setBounds(380,80,100,25);
        fetchButton.addActionListener(this); // performs fetch user button action which fetches the user details
        add(fetchButton);
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(60,130,150,25);
        lblname.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblname.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblname);
        
        tfname = new JLabel();
        tfname.setBounds(220,130,150,25);
        add(tfname);
        
        JLabel lblcancelno = new JLabel("Cancellation No");
        lblcancelno.setBounds(60,180,150,25);
        lblcancelno.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblcancelno.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblcancelno);
        
        tfcancelno = new JLabel("" + random.nextInt(1000000));
        tfcancelno.setBounds(220,180,150,25);
        add(tfcancelno);
        
       
        JLabel lblfcode = new JLabel("Flight code");
        lblfcode.setBounds(60,230,150,25);
        lblfcode.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblfcode.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblfcode);
        
        tffcode = new JLabel();
        tffcode.setBounds(220,230,150,25); // label cooridnates
        add(tffcode);
        
        
        JLabel lbldate = new JLabel("Date");
        lbldate.setBounds(60,280,150,25);
        lbldate.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lbldate.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lbldate);
        
        tfdateoftravel = new JLabel();
        tfdateoftravel.setBounds(220,280,150,25);
        add(tfdateoftravel);
         
        cancel = new JButton("Cancel");
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.setBounds(220,330,120,25);
        cancel.addActionListener(this); // performs fetch flight button action which fetch the flight details
        add(cancel);
       
        setSize(800,450);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        
        if(ae.getSource()== fetchButton){ // Checks whether the Fetch button was clicked if clicked the below info will be called
        String pnr = tfpnr.getText(); // gets the pnr number details
        
        try{
            Conn conn = new Conn();
            
            // inserts the data into the database 
            
            String query = "select* from reservation where PNR ='"+pnr+"'";
            
            //// Executes the SQL query and stores the retrieved records in the ResultSet
           ResultSet rs = conn.s.executeQuery(query); // statement s - obj created in Conn.java file
           
           if(rs.next()){
               tfname.setText(rs.getString("name"));
               tffcode.setText(rs.getString("flightcode"));
               tfdateoftravel.setText(rs.getString("ddate"));
           }else{
               JOptionPane.showMessageDialog(null,"Entered PNR is incorrect"); // // Displays a popup message confirms that user doesn't exist.
           }                 
        }catch(Exception e){
            e.printStackTrace();
        }
        }else if (ae.getSource()== cancel){ // Checks whether the cancel was clicked if clicked the below cancel will be called
            
        String name = tfname.getText();
        String pnr = tfpnr.getText();
        String cancelno = tfcancelno.getText();
        String fcode = tffcode.getText();
        String date = tfdateoftravel.getText();
        
        try{
            Conn conn = new Conn();
            
            // inserts the data into the database 
            
            String query = "insert into cancel values('"+pnr+"','"+name+"','"+cancelno+"','"+fcode+"','"+date+"')";
            
           conn.s.executeUpdate(query); // Executes the SQL query and retrieves the matching records from the database into the ResultSet
           conn.s.executeUpdate("delete from reservation where PNR='"+pnr+"'"); // Deletes the reservation record from the database that matches the entered PNR number
           
           
           JOptionPane.showMessageDialog(null,"Ticket Cancelled"); // // Displays a popup message confirms that no Ticket is cancelled
           setVisible(false);
        }catch(Exception e){
            e.printStackTrace();
        }
        }
    }
    
    public static void main(String args[]){
        new Cancel();
    }
}
