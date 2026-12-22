package airlinemanagementsystem;

import javax.swing.*; // used for frame (Swing libraries)
import java.awt.*; // used to import colors
import java.awt.event.*; // used to perform actions
import java.sql.*; // sql db connection

public class AddCustomer extends JFrame implements ActionListener{ // used to perform action on buttons
    // global decalaration
    JTextField tfname,tfnationality,tfaadhar,tfaddress,tfphone;
    JRadioButton rbmale,rbfemale;
    
    public AddCustomer(){
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("ADD CUSTOMER DETAILS");
        heading.setBounds(240,20,500,35);
        heading.setFont(new Font("Poppins",Font.BOLD,30)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        heading.setForeground(Color.BLACK); // color of the font can be given through this
        add(heading);
        
        JLabel lblname = new JLabel("Name");
        lblname.setBounds(60,80,150,25);
        lblname.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblname.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblname);
        
        tfname = new JTextField();
        tfname.setBounds(220,80,150,25);
        add(tfname);
        
        JLabel lblnationaltiy = new JLabel("Nationality");
        lblnationaltiy.setBounds(60,130,150,25);
        lblnationaltiy.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblnationaltiy.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblnationaltiy);
        
        tfnationality = new JTextField();
        tfnationality.setBounds(220,130,150,25);
        add(tfnationality);
        
        JLabel lblaadhar = new JLabel("Aadhar Number");
        lblaadhar.setBounds(60,180,150,25);
        lblaadhar.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblaadhar.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblaadhar);
        
        tfaadhar = new JTextField();
        tfaadhar.setBounds(220,180,150,25); // label cooridnates
        add(tfaadhar);
       
        JLabel lbladdress = new JLabel("Address");
        lbladdress.setBounds(60,230,150,25);
        lbladdress.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lbladdress.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lbladdress);
        
        tfaddress = new JTextField();
        tfaddress.setBounds(220,230,150,25); // label cooridnates
        add(tfaddress);
        
        JLabel lblgender = new JLabel("Gender");
        lblgender.setBounds(60,280,150,25);
        lblgender.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblgender.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblgender);
        
        // to create a check boc or radio buttons to select JRadioButton is used.
        
        ButtonGroup gendergroup = new ButtonGroup(); // this function helps to select only one checkboxes to avoid selecting multiple
        
        rbmale = new JRadioButton("Male");
        rbmale.setBounds(220,280,70,25);
        rbmale.setBackground(Color.WHITE);
        add(rbmale);
        
        rbfemale = new JRadioButton("Female");
        rbfemale.setBounds(300,280,70,25);
        rbfemale.setBackground(Color.WHITE);
        add(rbfemale);
        
        //Check Box Function is called to avoid multiple choices
        
        gendergroup.add(rbmale); // only one to be selected
        gendergroup.add(rbfemale); //// only one to be selected
        
        JLabel lblphone = new JLabel("Phone");
        lblphone.setBounds(60,330,150,25);
        lblphone.setFont(new Font("Montserrat",Font.PLAIN,16)); // font name(poppins) , Font thickness like bold , italic ,font size(32)
        lblphone.setForeground(Color.BLACK); // default color is black we can use it to change the text color if needed.
        add(lblphone);
        
        tfphone = new JTextField();
        tfphone.setBounds(220,330,150,25); // label cooridnates
        add(tfphone);
        
        JButton save = new JButton("Save");
        save.setBackground(Color.BLACK);
        save.setForeground(Color.WHITE);
        save.setBounds(220,380,150,30);
        save.addActionListener(this); // performs save button action
        add(save);
       
        ImageIcon image = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/emp.png")); // image locator to access the image via address
        JLabel lblimage = new JLabel(image);
        lblimage.setBounds(450,80,280,400);
        add(lblimage);
        
        setSize(900,600);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        String name = tfname.getText();
        String nationality = tfnationality.getText();
        String aadhar = tfaadhar.getText();
        String address = tfaddress.getText();
        String phone = tfphone.getText();
        String gender = null;
        
        if(rbmale.isSelected()){
                gender="Male";
            }else{
                gender="Female";
            }
        
        try{
            Conn conn = new Conn();
            
            // inserts the data into the database 
            
            String query = "insert into passenger values('"+name+"','"+nationality+"','"+phone+"','"+address+"','"+aadhar+"','"+gender+"')";
            
           conn.s.executeUpdate(query); // statement s - obj created in Conn.java file
           
           JOptionPane.showMessageDialog(null,"Customer Detatils Added Successfully"); // // Displays a popup message confirms that customer details have been successfully saved.
           
           setVisible(false); // closes the frame
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public static void main(String args[]){
        new AddCustomer();
    }
}
