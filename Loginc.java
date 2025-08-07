import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;
import java.awt.color.*;
import java.awt.*;

public class Loginc extends JFrame{
	Loginc(){
		JLabel text = new JLabel("PLEASE REGISTER FIRST");
        text.setFont(new Font("Cambria Math", Font.BOLD, 38));
        text.setBounds(40, 80, 40, 40);
        add(text);
	    
	    setSize(600, 200);
	    setVisible(true);
	    setLocation(150, 200);
	}
	public static void main(String args[]){
		new Loginc();
	}
}