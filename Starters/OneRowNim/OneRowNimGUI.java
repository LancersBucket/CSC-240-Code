package Starters.OneRowNim;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class OneRowNimGUI extends JFrame implements ActionListener
{ 
    // Declare instance variables for the components
    private JLabel prompt;
    private JTextField inField;
    private JTextArea moveDisplay;
    private JButton goButton;
    private DrawSticksCanvas sticksDisplay;
    //private OneRowNim game;
        
    /* Constructor: set up GUI */
    public OneRowNimGUI()
    {
        // Instantiate the GUI components
        prompt = new JLabel("Please type your name here: ");
        inField = new JTextField(10);   // 10 chars wide
        moveDisplay = new JTextArea(5, 20);// 5 rows x 20 columns
        goButton = new JButton("Click here for a greeting!");
        new OneRowNim();
        sticksDisplay = new DrawSticksCanvas();

        // add the components
        setLayout(new BorderLayout());  
        add(prompt,BorderLayout.SOUTH);
        add(inField,BorderLayout.SOUTH);
        add(goButton,BorderLayout.SOUTH);
        add(moveDisplay,BorderLayout.CENTER);
        add(sticksDisplay,BorderLayout.WEST);
    
        // make go button clickable
        goButton.addActionListener(this);
        
        // widthxheight of window
        setSize(800,600);
        // display the JFrame    
        setVisible(true); 
    } 

    /* actionPerformed is called when the button is clicked */
    public void actionPerformed(ActionEvent e)
    { 
        String name = inField.getText();
        moveDisplay.setText("Hello " + name + "\n");
    } 
}
