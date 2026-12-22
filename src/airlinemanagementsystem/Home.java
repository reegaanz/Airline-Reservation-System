package airlinemanagementsystem;
// used comments for better understanding of the code written by Regan :)
import javax.swing.*; // used for frame
import java.awt.*;// used for color
import java.awt.event.*; //used for perform actions or interacton of buttons in the login bttns
import java.sql.*; // sql connection.

public class Home extends JFrame implements ActionListener{ // action listener - listens for action 
    
    public Home(){
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("airlinemanagementsystem/icons/airfront.jpg")); // IMAGE LOCATION TO ACCESS THE JPG
        Image img = i1.getImage().getScaledInstance(1920, 1080, Image.SCALE_SMOOTH); // getimage retrieves the actual image &  INSTANCE resizes the image
        // SMOOTH makes resizing smoother and reduces rough edges
        JLabel image = new JLabel(new ImageIcon(img)); // converts resized image into an icon
        image.setBounds(0, 0, 1920,1000); // position and size of image
        add(image);
        
        JLabel heading =new JLabel(" AIR INDIA WELCOMES YOU "); // HEADING OF THE HOME PAGE
        heading.setBounds(460, 40, 1000, 40); // FONT CORDINATES
        heading.setHorizontalAlignment(JLabel.CENTER);
        heading.setForeground(Color.BLACK); // FONT COLOR 
        heading.setFont(new Font ("Montserrat",Font.BOLD,40)); // FONT, FONT STYLES, FONT SIZE
        image.add(heading); // ADDS the heading to the frame of the image
        
        JMenuBar menubar = new JMenuBar();// genrates a Menu Bar
        setJMenuBar(menubar);
        
        JMenu details = new JMenu("Details"); // generates a MENU
        menubar.add(details);
         
        // genrates the item in the mean Bar 
        
        JMenuItem FlightDetails = new JMenuItem("Flight Details"); // genrates the item in the mean Bar
        FlightDetails.addActionListener(this);
        details.add(FlightDetails);
        
        JMenuItem CustomerDetails = new JMenuItem("Add Customer Details");
        CustomerDetails.addActionListener(this);
        details.add(CustomerDetails);
        
        JMenuItem bookFlight = new JMenuItem("Book Flight");
        bookFlight.addActionListener(this);
        details.add(bookFlight);
        
        JMenuItem journeydetails = new JMenuItem("Journey Details");
        journeydetails.addActionListener(this);
        details.add(journeydetails);
        
        JMenuItem ticketCancel = new JMenuItem("Cancel Ticket");
        ticketCancel.addActionListener(this);
        details.add(ticketCancel);
        
        // another Menu 
        JMenu ticket = new JMenu("Ticket");
        menubar.add(ticket);
        
        // Menu Item inside Menu bar
        
        JMenuItem boardingPass = new JMenuItem("Boarding Pass");
        boardingPass.addActionListener(this);
        ticket.add(boardingPass);
        
        setTitle("Airline Reservation - Login"); // title for the frame
        setExtendedState(JFrame.MAXIMIZED_BOTH); // frame size SETS TO FULL SCREEN
        setVisible(true); // OPENS THE FRAME
    }
    
    public void actionPerformed(ActionEvent ae){ // action performed 90() executes when action occurs &action event-represents the action event
        String text =ae.getActionCommand(); // // Gets the action command (usually the button text) of the clicked button and stores it in a String variable.
        
        // Opens the window which the string matches 
        if(text.equals("Add Customer Details")){
            new AddCustomer(); // if true that sting matches calls this function
        }else if(text.equals("Flight Details")){
            new FlightInfo(); // else if string matches this function is called.
        }else if(text.equals("Book Flight")){
            new BookFlight(); // calls this function is the string is matched and clicked 
        }else if (text.equals("Journey Details")){
            new JourneyDetails(); // calls the function if the string matches.
        }else if (text.equals("Cancel Ticket")){
            new Cancel();
        }else if (text.equals("Boarding Pass")){
        new BoardingPass();
    }
    }
    public static void main(String args[]){
        new Home();
    }
}
