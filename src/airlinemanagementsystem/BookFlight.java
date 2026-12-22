package airlinemanagementsystem;

import javax.swing.*; // used for frame (Swing libraries)
import java.awt.*; // used to import colors
import java.awt.event.*; // used to perform actions
import java.sql.*; // sql db connection
import com.toedter.calendar.JDateChooser; // // Imports JDateChooser to display a calendar for selecting dates
import java.util.*;

public class BookFlight extends JFrame implements ActionListener{ // used to perform action on buttons
    // global decalaration
    JTextField tfaadhar;
    JLabel tfname,tfnationality,tfaddress,tfgender,tfflightname,tfflightcode;
    JButton fetchButton,bookflight,flight;
    Choice source,dest;
    JDateChooser dcdate;
    
    public BookFlight(){
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Book Flight");
        heading.setBounds(300,20,500,35);
        heading.setHorizontalAlignment(JLabel.CENTER);
        heading.setFont(new Font("Poppins",Font.BOLD,30)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        heading.setForeground(Color.BLACK); // color of the font can be given through this
        add(heading);
        
        JLabel lblaadhar = new JLabel("Aadhar Number");
        lblaadhar.setBounds(60,80,150,25);
        lblaadhar.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblaadhar.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblaadhar);
        
        tfaadhar = new JTextField();
        tfaadhar.setBounds(220,80,150,25); // label cooridnates
        add(tfaadhar);
        
        fetchButton = new JButton("Fetch User");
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
        
        JLabel lblnationaltiy = new JLabel("Nationality");
        lblnationaltiy.setBounds(60,180,150,25);
        lblnationaltiy.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblnationaltiy.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblnationaltiy);
        
        tfnationality = new JLabel();
        tfnationality.setBounds(220,180,150,25);
        add(tfnationality);
        
       
        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(60,230,150,25);
        lbladdress.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lbladdress.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lbladdress);
        
        tfaddress = new JLabel();
        tfaddress.setBounds(220,230,150,25); // label cooridnates
        add(tfaddress);
        
        
        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(60,280,150,25);
        lblgender.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblgender.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblgender);
        
        tfgender = new JLabel();
        tfgender.setBounds(220,280,150,25);
        add(tfgender);
        
        
        JLabel lblsource = new JLabel("Source");
        lblsource.setBounds(60,330,150,25);
        lblsource.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblsource.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblsource);
        
        // to implement drop down there are two ways combo box in swing and choice in awt
        source = new Choice();
        source.setBounds(220,330,150,25);
        source.add("Choose Source"); // to add text inside the drop down
        add(source);
      
        JLabel lbldest = new JLabel("Destination");
        lbldest.setBounds(60,380,150,25);
        lbldest.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lbldest.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lbldest);
        
        dest = new Choice();
        dest.setBounds(220,380,150,25);
        dest.add("Choose Destination");
        add(dest);
        
         // DB connection 
        try{
            Conn c = new Conn();
            String query = "select * from flight";
            ResultSet rs = c.s.executeQuery(query);
            
            // text for the dropdown to let the user choose 
            while(rs.next()){
                // Retrieves the source and destination values from the current flight record and adds them to their respective dropdown menus
                source.add(rs.getString("source")); // source column name in sql
                dest.add(rs.getString("dest")); // dest column name in sql
            }
            
        }catch(Exception e){
            e.printStackTrace();
        }
                
        flight = new JButton("Fetch Flight");
        flight.setBackground(Color.BLACK);
        flight.setForeground(Color.WHITE);
        flight.setBounds(380,380,100,25);
        flight.addActionListener(this); // performs fetch flight button action which fetch the flight details
        add(flight);
       
        
        JLabel lblflightname = new JLabel("Flight Name");
        lblflightname.setBounds(60,480,150,25);
        lblflightname.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblflightname.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblflightname);
        
        tfflightname = new JLabel();
        tfflightname.setBounds(220,480,150,25); // label cooridnates
        add(tfflightname);
        
        JLabel lblflightcode = new JLabel("Flight code");
        lblflightcode.setBounds(60,430,150,25);
        lblflightcode.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblflightcode.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblflightcode);
        
        tfflightcode = new JLabel();
        tfflightcode.setBounds(220,430,150,25); // label cooridnates
        add(tfflightcode);
        
        JLabel lbldate = new JLabel("Date of Travel");
        lbldate.setBounds(60,530,150,25);
        lbldate.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lbldate.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lbldate);
        
        dcdate = new JDateChooser();
        dcdate.setBounds(220,530,150,25); // label cooridnates
        add(dcdate);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/details.jpg")); // image locator to access the image via address
        Image i2 = i1.getImage().getScaledInstance(450,320,Image.SCALE_DEFAULT);
        ImageIcon image = new ImageIcon(i2);
        JLabel lblimage = new JLabel(image);
        lblimage.setBounds(550,80,500,410);
        add(lblimage);
        
        bookflight = new JButton("Book Flight");
        bookflight.setBackground(Color.BLACK);
        bookflight.setForeground(Color.WHITE);
        bookflight.setBounds(220,580,150,25);
        bookflight.addActionListener(this);
        add(bookflight);
        
        setSize(1100,800);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        
        if(ae.getSource()== fetchButton){ // Checks whether the Fetch button was clicked if clicked the below info will be called
        String aadhar = tfaadhar.getText();
        
        try{
            Conn conn = new Conn();
            
            // inserts the data into the database 
            
            String query = "select* from passenger where aadhar ='"+aadhar+"'";
            
            //// Executes the SQL query and stores the retrieved records in the ResultSet
           ResultSet rs = conn.s.executeQuery(query); // statement s - obj created in Conn.java file
           
           if(rs.next()){
               tfname.setText(rs.getString("name"));
               tfnationality.setText(rs.getString("nationality"));
               tfaddress.setText(rs.getString("address"));
               tfgender.setText(rs.getString("gender"));
           }else{
               JOptionPane.showMessageDialog(null,"User Does not Exist"); // // Displays a popup message confirms that user doesn't exist.
           }                 
        }catch(Exception e){
            e.printStackTrace();
        }
        }else if (ae.getSource()== flight){ // Checks whether the Flight was clicked if clicked the below info will be called
            
        String src = source.getSelectedItem();
        String desti = dest.getSelectedItem();
        
        try{
            Conn conn = new Conn();
            
            // inserts the data into the database 
            
            String query = "select* from flight where source ='"+src+"'and dest ='"+desti+"'";
            
            //// Executes the SQL query and stores the retrieved records in the ResultSet
           ResultSet rs = conn.s.executeQuery(query); // statement s - obj created in Conn.java file
           
           if(rs.next()){
               tfflightname.setText(rs.getString("f_name"));
               tfflightcode.setText(rs.getString("f_code"));
           }else{
               JOptionPane.showMessageDialog(null,"No Flights Found"); // // Displays a popup message confirms that no flights found.
           }                 
        }catch(Exception e){
            e.printStackTrace();
        }
        }else{
            //// Retrieves all passenger, flight, source, destination, and travel date details entered or selected by the user and stores them in variables
            Random  random =new Random(); // generates a random number
            
            
            String aadhar =tfaadhar.getText();
            String name =tfname.getText();
            String nationality =tfnationality.getText();
            String address =tfaddress.getText();
            String gender=tfgender.getText();
            String flightname=tfflightname.getText();
            String flightcode=tfflightcode.getText();
            String src= source.getSelectedItem();
            String des= dest.getSelectedItem();
            String ddate=((JTextField)dcdate.getDateEditor().getUiComponent()).getText(); // // Retrieves the selected travel date from JDateChooser and stores it as a String
            
            try{
                Conn conn = new Conn();
            
                // inserts the data into the database 
            
                String query = "insert into reservation values('PNR-"+random.nextInt(1000000)+"','TIC-"+random.nextInt(10000)+"','"+aadhar+"','"+name+"','"+nationality+"','"+flightname+"','"+flightcode+"','"+src+"','"+des+"','"+ddate+"')";
            
                //// Executes the SQL query and stores the retrieved records in the ResultSet
                conn.s.executeUpdate(query); // statement s - obj created in Conn.java file
           
           
               JOptionPane.showMessageDialog(null,"Tickets Booked Successfully"); // // Displays a popup message confirms that Tickets booked.
               setVisible(false); // closes the frame
            }catch(Exception e){
            e.printStackTrace();
        } // close catch 
    } // closes else block
} // closes the action performed
    
    public static void main(String args[]){
        new BookFlight();
    }
}
