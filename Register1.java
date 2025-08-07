import javax.swing.*;
import java.io.*;
import java.awt.event.*;
import java.awt.*;
import java.util.Scanner;

public class Register1 extends JFrame implements ActionListener {
	JButton b1;
	JTextField t11,t12,t13,t4,t5,t6,t8;
	JPasswordField t7,t9;
	Register1() {
		setTitle("REGISTER");
		setLayout(null);
		
		ImageIcon i1 = new ImageIcon(getClass().getResource("/icon/studentlogin-background.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1300, 800, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel Label1 = new JLabel(i3);
        Label1.setBounds(0,0,1300,800);
        setContentPane(Label1);
		
		JPanel regPanel = new JPanel();
        regPanel.setBounds(100, 50, 1090, 650);
        regPanel.setBackground(new Color(224, 247, 250, 200));
        regPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        regPanel.setLayout(null);
        Label1.add(regPanel);
        
        JLabel head = new JLabel("Register Here");
		head.setFont(new Font("Cambria Math",Font.BOLD,38));
		head.setBounds(450, 12, 400, 50);
        head.setForeground(new Color(13, 71, 161));
		regPanel.add(head);
		
        JLabel funame =new JLabel("Full Name:");
        funame.setFont(new Font("Calibri",Font.PLAIN,28));
        funame.setBounds(30, 70, 200, 40);
        regPanel.add(funame);
        t11=new JTextField();
        t11.setBounds(280, 70, 250, 40);
        t11.setFont(new Font("Arial", Font.PLAIN, 20));
        regPanel.add(t11);
        t12=new JTextField();
        t12.setBounds(550, 70, 250, 40);
        t12.setFont(new Font("Arial", Font.PLAIN, 20));
        regPanel.add(t12);
        t13=new JTextField();
        t13.setBounds(820, 70, 250, 40);
        t13.setFont(new Font("Arial", Font.PLAIN, 20));
        regPanel.add(t13);
        
        JLabel sur =new JLabel("(surname)");
        sur.setFont(new Font("Calibri",Font.PLAIN,14));
        sur.setBounds(380, 110, 100, 20);
        regPanel.add(sur);
        JLabel name =new JLabel("(name)");
        name.setFont(new Font("Calibri",Font.PLAIN,14));
        name.setBounds(660, 110, 100, 20);
        regPanel.add(name);
        JLabel faname =new JLabel("(father's name)");
        faname.setFont(new Font("Calibri",Font.PLAIN,14));
        faname.setBounds(910, 110, 100, 20);
        regPanel.add(faname);
        
        JLabel no =new JLabel("Phone Number:");
        no.setFont(new Font("Calibri",Font.PLAIN,28));
        no.setBounds(30, 140, 250, 40);
        regPanel.add(no);
        t4=new JTextField(15);
        t4.setBounds(280, 140, 350, 40);
        t4.setFont(new Font("Arial", Font.PLAIN, 20));
        regPanel.add(t4);
        
        JLabel mail =new JLabel("Email ID:");
        mail.setFont(new Font("Calibri",Font.PLAIN,28));
        mail.setBounds(30, 210, 250, 40);
        regPanel.add(mail);
        t5=new JTextField(15);
        t5.setBounds(280, 210, 350, 40);
        t5.setFont(new Font("Arial", Font.PLAIN, 20));
        regPanel.add(t5);
        
        JLabel user=new JLabel("Username:");
        user.setFont(new Font("Calibri",Font.PLAIN,28));
        user.setBounds(30, 280, 250, 40);
        regPanel.add(user);
        t6=new JTextField(15);
        t6.setBounds(280, 280, 350, 40);
        t6.setFont(new Font("Arial", Font.PLAIN, 20));
        regPanel.add(t6);
        
        JLabel pass=new JLabel("Password:");
        pass.setFont(new Font("Calibri",Font.PLAIN,28));
        pass.setBounds(30, 350, 250, 40);
        regPanel.add(pass);
        t7=new JPasswordField(15);
        t7.setBounds(280, 350, 350, 40);
        t7.setFont(new Font("Arial", Font.PLAIN, 20));
        regPanel.add(t7);
        
        JLabel userc=new JLabel("Confirm Username:");
        userc.setFont(new Font("Calibri",Font.PLAIN,28));
        userc.setBounds(30, 420, 280, 40);
        regPanel.add(userc);
        t8=new JTextField(15);
        t8.setBounds(280, 420, 350, 40);
        t8.setFont(new Font("Arial", Font.PLAIN, 20));
        regPanel.add(t8);
        
        JLabel passc=new JLabel("Confirm Password:");
        passc.setFont(new Font("Calibri",Font.PLAIN,28));
        passc.setBounds(30, 490, 280, 40);
        regPanel.add(passc);
        t9=new JPasswordField(15);
        t9.setBounds(280, 490, 350, 40);
        t9.setFont(new Font("Arial", Font.PLAIN, 20));
        regPanel.add(t9);
        
        b1= new JButton("SAVE");
        b1.setBackground(new Color(67, 160, 71));
        b1.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        b1.setFont(new Font("Arial", Font.BOLD, 20));
        b1.setBounds(500, 560, 150, 50);
        regPanel.add(b1);
        b1.addActionListener(this);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1300,800);
        setVisible(true);
        setLocationRelativeTo(null);
    }
	public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1){
        	finish();
        }
	}
    private void finish() {
        if (t11.getText().isEmpty() || t12.getText().isEmpty() || t13.getText().isEmpty() || t4.getText().isEmpty() || t5.getText().isEmpty() || t6.getText().isEmpty() ||  t7.getPassword().length == 0 || t8.getText().isEmpty() || t9.getPassword().length == 0) {
        	JOptionPane.showMessageDialog(this, "Fields cannot be empty!");
        	return;
        }
        String surname = t11.getText();
        String name = t12.getText();
        String fathers_name = t13.getText();
        long Phone_no;
        try {
            Phone_no = Long.parseLong(t4.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers in Phone fields!");
            return;
        }
        String gmail = t5.getText();
        String username = t6.getText();
        String password = new String(t7.getPassword());
        String confirmUsername = t8.getText();
        String confirmPassword = new String(t9.getPassword());
        if (!username.equals(confirmUsername)) {
            JOptionPane.showMessageDialog(this, "Username and Confirm Username do not match!");
            return;
        }
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Password and Confirm Password do not match!");
            return;
        }
        String folderPath = "UserData";
        File directory = new File(folderPath);
        if (!directory.exists()) {
            boolean created = directory.mkdirs();
            if (!created) {
                JOptionPane.showMessageDialog(this, "Failed to create user data folder!");
                return;
            }
        }
        String filePath = folderPath + "/" + username + ".txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
        	writer.write("1.Username: " + username + "\n");
        	writer.write("2.Password: " + password + "\n");
        	writer.write("3.Full name: " + surname + " " + name + " " + fathers_name + "\n");
        	writer.write("4.Phone no.: " + Phone_no + "\n");
        	writer.write("5.Email ID: " + gmail + "\n");
        	writer.newLine();
        	JOptionPane.showMessageDialog(this, "Registration Successful!");
        	new Login();
        	dispose();
        } 
        catch (IOException ex) {
        	JOptionPane.showMessageDialog(this, "An error occurred while saving data.");
        	ex.printStackTrace();
        }
    }
	public static void main(String args[]){
		new Register1();
	}
}