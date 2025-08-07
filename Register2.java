import javax.swing.*;
import java.awt.event.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.*;

public class Register2 extends JFrame implements ActionListener {
	JComboBox rel1,cat1;
	JButton b1;
	JTextField t1,t2,t3,t4,t5,t61,t62,t63,t7,t8;
	JRadioButton r1,r2,r3,r4,r5;
	String username;
	Register2(String username) { 
        this.username = username;
        
		setTitle("Personal details");
		setLayout(null);
		
		ImageIcon i1 = new ImageIcon(getClass().getResource("/icon/studentlogin-background.jpg"));
        Image i2 = i1.getImage().getScaledInstance(1300, 800, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel Label1 = new JLabel(i3);
        Label1.setBounds(0,0,1300,800);
        setContentPane(Label1);
		
		JPanel headpanel = new JPanel();
        headpanel.setLayout(null);
        headpanel.setBounds(50, 50, 1180, 650);
        headpanel.setBackground(new Color(224, 247, 250, 200));
        headpanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        Label1.add(headpanel);
        
		JLabel head = new JLabel("PERSONAL DETAILS");
		head.setFont(new Font("Cambria Math",Font.BOLD,38));
		head.setBounds(400, 12, 400, 50);
        head.setForeground(new Color(13, 71, 161));
		headpanel.add(head);
		
		JLabel sch =new JLabel("Scholarship Name:");
        sch.setFont(new Font("Calibri",Font.PLAIN,28));
        sch.setBounds(30, 70, 400, 40);
        headpanel.add(sch);
        t1=new JTextField(15);
        t1.setBounds(260, 70, 700, 40);
        t1.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(t1);
		
		JLabel name =new JLabel("Name:");
        name.setFont(new Font("Calibri",Font.PLAIN,28));
        name.setBounds(30, 130, 250, 40);
        headpanel.add(name);
        t2=new JTextField(15);
        t2.setBounds(120, 130, 350, 40);
        t2.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(t2);
        
        JLabel mname =new JLabel("Mother's Name:");
        mname.setFont(new Font("Calibri",Font.PLAIN,28));
        mname.setBounds(615, 130, 250, 40);
        headpanel.add(mname);
        t3=new JTextField(15);
        t3.setBounds(815, 130, 350, 40);
        t3.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(t3);
        
        JLabel add =new JLabel("Addhar Number:");
        add.setFont(new Font("Calibri",Font.PLAIN,28));
        add.setBounds(30, 200, 250, 40);
        headpanel.add(add);
        t4=new JTextField(15);
        t4.setBounds(240, 200, 350, 40);
        t4.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(t4);
        
        JLabel age =new JLabel("Age:");
        age.setFont(new Font("Calibri",Font.PLAIN,28));
        age.setBounds(615, 200, 250, 40);
        headpanel.add(age);
        t5=new JTextField(15);
        t5.setBounds(815, 200, 350, 40);
        t5.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(t5);
        
        JLabel marstat=new JLabel("Martial Status:");
        marstat.setFont(new Font("Calibri",Font.PLAIN,28));
        marstat.setBounds(30, 270, 250, 40);
        headpanel.add(marstat);
        r1=new JRadioButton("Married");
        r1.setBounds(210, 266, 130, 50);
        r1.setBackground(new Color(0, 0, 0, 0));
        r1.setOpaque(false);
        r1.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(r1);
        r2=new JRadioButton("Unmarried");
        r2.setBounds(360, 266, 130, 50);
        r2.setOpaque(false);
        r2.setBackground(new Color(0, 0, 0, 0));
        r2.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(r2);
        ButtonGroup groupmarstat = new ButtonGroup();
        groupmarstat.add(r1);
        groupmarstat.add(r2);
        
        JLabel gender =new JLabel("Gender:");
        gender.setFont(new Font("Calibri",Font.PLAIN,28));
        gender.setBounds(615, 270, 250, 40);
        headpanel.add(gender);
        r3=new JRadioButton("Female");
        r3.setBounds(730, 266, 130, 50);
        r3.setBackground(new Color(0, 0, 0, 0));
        r3.setOpaque(false);
        r3.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(r3);
        r4=new JRadioButton("Male");
        r4.setBounds(870, 266, 130, 50);
        r4.setBackground(new Color(0, 0, 0, 0));
        r4.setOpaque(false);
        r4.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(r4);
        r5=new JRadioButton("Others");
        r5.setBounds(1000, 266, 130, 50);
        r5.setBackground(new Color(0, 0, 0, 0));
        r5.setOpaque(false);
        r5.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(r5);
        ButtonGroup groupgender = new ButtonGroup();
        groupgender.add(r3);
        groupgender.add(r4);
        groupgender.add(r5);
        
        JLabel dob =new JLabel("Date Of Birth:");
        dob.setFont(new Font("Calibri",Font.PLAIN,28));
        dob.setBounds(30, 340, 400, 40);
        headpanel.add(dob);
        t61=new JTextField(2);
        t61.setBounds(200, 340, 80, 40);
        t61.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(t61);
        t62=new JTextField(2);
        t62.setBounds(300, 340, 80, 40);
        t62.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(t62);
        t63=new JTextField(4);
        t63.setBounds(400, 340, 80, 40);
        t63.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(t63);
        
        JLabel date =new JLabel("(date)");
        date.setFont(new Font("Calibri",Font.PLAIN,14));
        date.setBounds(220, 375, 400, 40);
        headpanel.add(date);
        JLabel month =new JLabel("(month)");
        month.setFont(new Font("Calibri",Font.PLAIN,14));
        month.setBounds(315, 375, 400, 40);
        headpanel.add(month);
        JLabel year =new JLabel("(year)");
        year.setFont(new Font("Calibri",Font.PLAIN,14));
        year.setBounds(425, 375, 400, 40);
        headpanel.add(year);
        
        JLabel rel =new JLabel("Religion:");
        rel.setFont(new Font("Calibri",Font.PLAIN,28));
        rel.setBounds(615, 340, 250, 40);
        headpanel.add(rel);
        String s1[] = {"Select Option","Christian","Muslim","Hindu","Jain","Sikh","Parsi","Jew"};
        rel1 = new JComboBox(s1);;
        rel1.setBackground(Color.WHITE);
        rel1.setBounds(0, 0, 350, 40);
        rel1.setFont(new Font("Raleway", Font.BOLD, 18));
        JPanel relp = new JPanel();
        relp.setLayout(null);
        relp.setBounds(730, 340, 350, 40);
        relp.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        headpanel.add(relp);
        relp.add(rel1);
        
        JLabel caste =new JLabel("Caste:");
        caste.setFont(new Font("Calibri",Font.PLAIN,28));
        caste.setBounds(30, 420, 250, 40);
        headpanel.add(caste);
        t7=new JTextField(15);
        t7.setBounds(140, 420, 350, 40);
        t7.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(t7);
        
        JLabel cat =new JLabel("Category:");
        cat.setFont(new Font("Calibri",Font.PLAIN,28));
        cat.setBounds(615, 420, 250, 40);
        headpanel.add(cat);
        String s2[] = {"Select Option","Open","OBC","SBC/VJNT","SC/ST","EWS","TFWS"};
        cat1 = new JComboBox(s2);;
        cat1.setBackground(Color.WHITE);
        cat1.setBounds(0, 0, 350, 40);
        cat1.setFont(new Font("Raleway", Font.BOLD, 18));
        JPanel catp = new JPanel();
        catp.setLayout(null);
        catp.setBounds(740, 420, 350, 40);
        catp.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        headpanel.add(catp);
        catp.add(cat1);
        
        JLabel address=new JLabel("Address:");
        address.setFont(new Font("Calibri",Font.PLAIN,28));
        address.setBounds(30, 490, 400, 40);
        headpanel.add(address);
        t8=new JTextField(15);
        t8.setBounds(150, 490, 790, 50);
        t8.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(t8);
        
        b1= new JButton("NEXT");
        b1.setBackground(new Color(67, 160, 71));
        b1.setForeground(Color.WHITE);
        b1.setFont(new Font("Arial", Font.BOLD, 20));
        b1.setBounds(500, 560, 150, 50);
        headpanel.add(b1);
        b1.addActionListener(this);
        
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1300,800);
        setVisible(true);
        setLocation(150,200);
	}
	public void actionPerformed(ActionEvent ae){
        String s1 = (String)rel1.getSelectedItem(); 
        String s2 = (String)cat1.getSelectedItem();
    	if (ae.getSource()==b1){
    		next();
    		new Register3(username);
    	}
    }
	private void next() {
		String status = null;
        if (r1.isSelected()) {
            status = "Married";
        } else if (r2.isSelected()) {
            status = "Unmarried";
        }
        String gender = null;
        if (r3.isSelected()) {
            gender = "Female";
        } else if (r4.isSelected()) {
            gender = "Male";
        } else if (r5.isSelected()) {
            gender = "Other";
        }
        
        if (t1.getText().isEmpty() || t2.getText().isEmpty() || t3.getText().isEmpty() || t4.getText().isEmpty() || t5.getText().isEmpty() || t61.getText().isEmpty() ||  t62.getText().isEmpty() ||  t63.getText().isEmpty() || t7.getText().isEmpty()|| t8.getText().isEmpty() || gender==null || status==null) {
        	JOptionPane.showMessageDialog(this, "Fields cannot be empty!");
        	return;
        }
        String schname = t1.getText();
        String name = t2.getText();
        String mothers_name = t3.getText();
        long adhar_no;
        int age;
        int date;
        int month;
        int year;
        try {
            adhar_no = Long.parseLong(t4.getText());
            age = Integer.parseInt(t5.getText());
            date = Integer.parseInt(t61.getText());
            month = Integer.parseInt(t62.getText());
            year = Integer.parseInt(t63.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers in Age, Date, Month, Year and Addhar No.!");
            return;
        }

        String caste = t7.getText();
        String add = t8.getText();
        
        String folderPath = "UserData";
        File folder = new File(folderPath);
        if (!folder.exists()) {
            folder.mkdirs();
        }
        String filePath = folderPath + "/" + username + ".txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
        	writer.write("6.Scholarship Name: " + schname + "\n");
        	writer.write("7.Name: " + name + "\n");
        	writer.write("8.Mothers Name: " + mothers_name + "\n");
        	writer.write("9.Adhaar no.: " + adhar_no + "\n");
        	writer.write("10.Age: " + age + "\n");
        	writer.write("11.Gender: " + gender + "\n");
        	writer.write("12.Martial Status: " + status + "\n");
        	writer.write("13.DOB: " + date + " " + month + " " + year + "\n");
        	writer.write("14.Caste: " + caste + "\n");
        	writer.write("15.Address: " + add + "\n");
        	writer.newLine();
        	JOptionPane.showMessageDialog(this, "Data Saved Successful!");
        	new Register3(username);
        	dispose();
        } 
        catch (IOException ex) {
        	JOptionPane.showMessageDialog(this, "An error occurred while saving data.");
        	ex.printStackTrace();
        }
    }
	public static void main(String args[]){
			new Register2();	
	}
}