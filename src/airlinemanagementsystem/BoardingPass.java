package airlinemanagementsystem;

import javax.swing.*; // used for frame (Swing libraries)
import java.awt.*; // used to import colors
import java.awt.event.*; // used to perform actions
import java.sql.*; // sql db connection
import java.util.*;

public class BoardingPass extends JFrame implements ActionListener{ // used to perform action on buttons
    // global decalaration
    JTextField tfpnr;
    JLabel tfname,tfnationality,tfsrc,tfdest,tfflightname,tfflightcode,labeldate;
    JButton fetchButton;
    
    public BoardingPass(){
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("AIR INDIA");
        heading.setBounds(250,10,450,35);
        heading.setHorizontalAlignment(JLabel.CENTER);
        heading.setFont(new Font("Poppins",Font.BOLD,32)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        heading.setForeground(Color.BLACK); // color of the font can be given through this
        add(heading);
        
        JLabel subheading = new JLabel("Boarding Pass");
        subheading.setBounds(250,50,450,35);
        subheading.setHorizontalAlignment(JLabel.CENTER);
        subheading.setFont(new Font("Poppins",Font.BOLD,24)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        subheading.setForeground(Color.BLUE); // color of the font can be given through this
        add(subheading);
        
        JLabel lblpnr = new JLabel("PNR DETAILS");
        lblpnr.setBounds(60,100,150,25);
        lblpnr.setFont(new Font("Tahoma",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblpnr.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblpnr);
        
        tfpnr = new JTextField();
        tfpnr.setBounds(220,100,150,25); // label cooridnates
        add(tfpnr);
        
        fetchButton = new JButton("Enter");
        fetchButton.setBackground(Color.BLACK);
        fetchButton.setForeground(Color.WHITE);
        fetchButton.setBounds(380,100,120,25);
        fetchButton.addActionListener(this); // performs fetch user button action which fetches the user details
        add(fetchButton);
        
        JLabel lblname = new JLabel("NAME");
        lblname.setBounds(60,140,150,25);
        lblname.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblname.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblname);
        
        tfname = new JLabel();
        tfname.setBounds(220,140,150,25);
        add(tfname);
        
        JLabel lblnationaltiy = new JLabel("NATIONALITY");
        lblnationaltiy.setBounds(60,180,150,25);
        lblnationaltiy.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblnationaltiy.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblnationaltiy);
        
        tfnationality = new JLabel();
        tfnationality.setBounds(220,180,150,25);
        add(tfnationality);
        
       
        JLabel lblsrc = new JLabel("SRC");
        lblsrc.setBounds(60,220,150,25);
        lblsrc.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblsrc.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblsrc);
        
        tfsrc= new JLabel();
        tfsrc.setBounds(220,220,150,25); // label cooridnates
        add(tfsrc);
        
        
        JLabel lbldest = new JLabel("DEST");
        lbldest.setBounds(380,220,150,25);
        lbldest.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lbldest.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lbldest);
        
        tfdest = new JLabel();
        tfdest.setBounds(540,220,150,25);
        add(tfdest);
        
        JLabel lblflightname = new JLabel("Flight Name");
        lblflightname.setBounds(60,260,150,25);
        lblflightname.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblflightname.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblflightname);
        
        tfflightname = new JLabel();
        tfflightname.setBounds(220,260,150,25); // label cooridnates
        add(tfflightname);
        
        JLabel lblflightcode = new JLabel("Flight code");
        lblflightcode.setBounds(380,260,150,25);
        lblflightcode.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblflightcode.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblflightcode);
        
        tfflightcode = new JLabel();
        tfflightcode.setBounds(540,260,150,25); // label cooridnates
        add(tfflightcode);
        
        JLabel lbldate = new JLabel("Date");
        lbldate.setBounds(60,300,150,25);
        lbldate.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lbldate.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lbldate);
        
        labeldate = new JLabel();
        labeldate.setBounds(220,300,150,25); // label cooridnates
        add(labeldate);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/airindia.png")); // image locator to access the image via address
        Image i2 = i1.getImage().getScaledInstance(300,230,Image.SCALE_DEFAULT);
        ImageIcon image = new ImageIcon(i2);
        JLabel lblimage = new JLabel(image);
        lblimage.setBounds(600,0,300,300);
        add(lblimage);
      
        setSize(1000,450); // Sets the frame width to 1000 pixels and height to 450 pixels
        setLocationRelativeTo(null);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        
        String pnr = tfpnr.getText();
        
        try{
            Conn conn = new Conn();
            
            // inserts the data into the database 
            
            String query = "select* from reservation where PNR ='"+pnr+"'";
            
            //// Executes the SQL query and stores the retrieved records in the ResultSet
           ResultSet rs = conn.s.executeQuery(query); // statement s - obj created in Conn.java file
           
           if(rs.next()){
               tfname.setText(rs.getString("name"));
               tfnationality.setText(rs.getString("nationality"));
               tfsrc.setText(rs.getString("src"));
               tfdest.setText(rs.getString("des"));
               tfflightcode.setText(rs.getString("flightcode"));
               tfflightname.setText(rs.getString("flightname"));
               labeldate.setText(rs.getString("ddate"));
           }else{
               JOptionPane.showMessageDialog(null,"Entered PNR is incorrect"); // // Displays a popup message confirms that user doesn't exist.
           }                 
        }catch(Exception e){
            e.printStackTrace();
        }
} // closes the action performed
    
    public static void main(String args[]){
        new BoardingPass();
    }
}
