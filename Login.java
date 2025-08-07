import javax.swing.*;
import java.io.*;
import java.awt.event.*;
import java.awt.*;
import java.util.Scanner;

public class Login extends JFrame implements ActionListener{
	JButton b1,b2,b3;
	JLabel text,title,name,Gmail,pass;
	JTextField nametf,gmailtf;
	JPasswordField passtf;
    Login() {
    	setTitle("SCHOLARSHIP PORTAL");
        setLayout(null);

        ImageIcon i1 = new ImageIcon(getClass().getResource("/icon/studentlogin-background.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1300, 800, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel Label1 = new JLabel(i3);
        Label1.setBounds(0,0,1300,800);
        setContentPane(Label1);

        ImageIcon i4 = new ImageIcon(getClass().getResource("/icon/images.png"));
        Image i5 = i4.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        ImageIcon i6 = new ImageIcon(i5);
        JLabel Label = new JLabel(i6);
        System.out.println("ImageIcon");
        Label.setBounds(500, 50, 100, 100);
        Label1.add(Label);

        text = new JLabel("SCHOLARSHIP PORTAL");
        text.setFont(new Font("Cambria Math", Font.BOLD, 38));
        text.setBounds(670, 80, 600, 40);
        Label1.add(text);
        
        JPanel loginPanel = new JPanel();
        loginPanel.setBounds(650, 200, 600, 500);
        loginPanel.setBackground(new Color(187, 222, 251, 150));
        loginPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        loginPanel.setLayout(null);
        setContentPane(Label1);
        Label1.add(loginPanel);
        
        title = new JLabel(" Login Details");
        title.setFont(new Font("Calibri", Font.PLAIN, 32));
        title.setBounds(190, 20, 400, 40);
        loginPanel.add(title);

        name = new JLabel(" Username:");
        name.setFont(new Font("Calibri", Font.PLAIN, 28));
        name.setBounds(20, 80, 400, 40);
        loginPanel.add(name);
        nametf = new JTextField(15);
        nametf.setBounds(230, 85, 320, 40);
        nametf.setFont(new Font("Arial", Font.PLAIN, 20));
        loginPanel.add(nametf);

        Gmail = new JLabel("Email ID:");
        Gmail.setFont(new Font("Calibri", Font.PLAIN, 28));
        Gmail.setBounds(20, 160, 400, 40);
        loginPanel.add(Gmail);
        gmailtf = new JTextField(15);
        gmailtf.setBounds(230, 165, 320, 40);
        gmailtf.setFont(new Font("Arial", Font.PLAIN, 20));
        loginPanel.add(gmailtf);

        pass = new JLabel("Password:");
        pass.setFont(new Font("Calibri", Font.PLAIN, 28));
        pass.setBounds(20, 240, 400, 40);
        loginPanel.add(pass);
        passtf = new JPasswordField(15);
        passtf.setFont(new Font("Arial", Font.PLAIN, 20));
        passtf.setBounds(230, 245, 320, 40);
        loginPanel.add(passtf);

        b1 = new JButton("Login");
        b1.setBounds(70, 320, 130, 50);
        b1.setFont(new Font("Arial", Font.BOLD, 20));
        b1.setBackground(new Color(56, 142, 60));
        b1.setForeground(Color.WHITE);
        loginPanel.add(b1);

        b2 = new JButton("Clear");
        b2.setBounds(380, 320, 130, 50);
        b2.setFont(new Font("Arial", Font.BOLD, 20));
        b2.setBackground(new Color(211, 47, 47));
        b2.setForeground(Color.WHITE);
        loginPanel.add(b2);

        b3 = new JButton("Register");
        b3.setBounds(190, 410, 200, 50);
        b3.setFont(new Font("Arial", Font.BOLD, 20));
        b3.setBackground(new Color(0, 151, 167));
        b3.setForeground(Color.WHITE);
        loginPanel.add(b3);
        
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1300, 800);
        setVisible(true);
        setLocation(150, 200);
    }
    public void actionPerformed(ActionEvent e) {
    	if(e.getSource() ==b2) {
    		nametf.setText("");
    		gmailtf.setText("");
            passtf.setText("");
        }
    	else if(e.getSource()==b3){
    		new Register1();
            dispose();
    	}
    	else if (e.getSource() == b1) {
            log();
        }
    }
    private void log() {
    	String username = nametf.getText();
    	String password = new String(passtf.getPassword());
    	String gmail = gmailtf.getText();
    	
    	String folderPath = "UserData";
    	String filePath = folderPath + "/" + username + ".txt";
    	File file = new File(filePath);
    	if (!file.exists()) {
    	    JOptionPane.showMessageDialog(this, "User does not exist. Please register first.");
    	    return;
    	}
    	try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
    		String line;
    		String savedUsername = "";
    	    String savedPassword = "";
    	    String savedGmail = "";

    	    while ((line = reader.readLine()) != null) {
    	        if (line.startsWith("1. ")) {
    	            savedUsername = line.substring(3).trim();
    	        }
    	        if (line.startsWith("2. ")) {
    	            savedPassword = line.substring(3).trim();
    	        }
    	        if (line.startsWith("5. ")) {
    	            savedGmail = line.substring(3).trim();
    	        }
    	    }

    	    if (username.equals(savedUsername) && password.equals(savedPassword) && gmail.equals(savedGmail)) {
    	        JOptionPane.showMessageDialog(this, "Login Successful!");
    	        new Register2(username);
    	        dispose();
    	    } else {
    	        JOptionPane.showMessageDialog(this, "Invalid username, password, or gmail!");
    	    }
    	} 
    	catch (IOException ex) {
    		ex.printStackTrace();
    	}
    }
    public static void main(String args[]){
		new Login();
	}
}