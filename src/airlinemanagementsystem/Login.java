package airlinemanagementsystem;
// used comments for better understanding of the code written by Regan :)
import javax.swing.*; // used for frame
import java.awt.*;// used for color
import java.awt.event.*; //used for perform actions or interacton of buttons in the login bttns
import java.sql.*;

public class Login extends JFrame implements ActionListener{ // action listener - listens for action 
    JButton Submit,reset,close; // global decalaration.
    JTextField tfusername;
    JPasswordField tfpassword;
    
    public Login(){
        getContentPane().setBackground(Color.WHITE); // bg colour for the frame
        setLayout(null);
        
        JLabel lblusername = new JLabel("Username"); // this adds a text in the frame
        lblusername.setBounds(20,20,100,20);// (x axis, y axis, width ,height)
        add(lblusername); // adds the label username in the frame.
        
        tfusername=new JTextField(); // it creates a empty text field & allows user to enter text field
        tfusername.setBounds(130,20,200,20);
        add(tfusername);
        
        JLabel lblpassword = new JLabel("Password"); // adds a label of text in the frame
        lblpassword.setBounds(20,60,100,20); // (x axis, y axis, width ,height)
        add(lblpassword);
        
        tfpassword=new JPasswordField(); // allows user to enter text & it hides the entered characters.
        tfpassword.setBounds(130,60,200,20);
        add(tfpassword);
        
        reset = new JButton("Reset"); // creates a button field in the frame 
        reset.setBounds(40,120,120,20);
        reset.addActionListener(this);
        add(reset);
        
        Submit = new JButton("Submit");// creates a button field in the frame
        Submit.setBounds(190,120,120,20);
        Submit.addActionListener(this);
        add(Submit);
        
        close = new JButton("Close");// creates a button field in the frame
        close.setBounds(120,160,120,20);
        close.addActionListener(this);
        add(close);
        
        setTitle("Airline Reservation - Login");
        setSize(400,250); // frame size
        setLocationRelativeTo(null); // automatic center of the frame
        setVisible(true); 
    }
    
    public void actionPerformed(ActionEvent ae){ // action performed 90() executes when action occurs &action event-represents the action event
        if(ae.getSource()==Submit){
            String username=tfusername.getText(); // this func extracts the value is getText()
            String password=tfpassword.getText();//this extracts the value of password.
            
            try{
                Conn c = new Conn();
                
                String query= "select * from login where username = '"+username+"' and password = '"+password+"'";
                ResultSet rs = c.s.executeQuery(query);
                
                if(rs.next()){
                    new Home(); // access the Home Page when logged in 
                    setVisible(false); // closes the login frame and open Home Frame
                }else{
                    JOptionPane.showMessageDialog(null,"Invalid Username or Password"); // message box which pops up when password is incorrect
                    setVisible(true); // true -  still has the frame 
                }
                
            }catch(Exception e){
                e.printStackTrace();
            }
    }
        else if(ae.getSource()==close){
        setVisible(false); // closes the frame of login tab
    }
        else if(ae.getSource()==reset){
            tfusername.setText(""); // when reset btn clicked it makes the text field empty
            tfpassword.setText(""); // when reset btn clicked it makes the password field empty
    }
    }
    public static void main(String args[]){
        new Login();
    }
}
