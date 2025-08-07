import javax.swing.*;
import java.awt.event.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.*;

public class Register3 extends JFrame implements ActionListener {
	String username;
	JComboBox qua1,com1,state1,dis1,tal1,name1,cour1,uni1,yearc1,yearp1,res1;
	Register3(String username){
		this.username = username;
		
		setTitle("REGISTER");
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
        
		JLabel head = new JLabel("EDUCATION QUALIFICATION DETAILS");
		head.setFont(new Font("Cambria Math",Font.BOLD,38));
		head.setBounds(230, 12, 700, 50);
        head.setForeground(new Color(13, 71, 161));
		headpanel.add(head);

        JLabel qua =new JLabel("Qualification Level:");
        qua.setFont(new Font("Calibri",Font.PLAIN,28));
        qua.setBounds(30, 80, 400, 40);
        headpanel.add(qua);
        String s1[] = {"Select Option","12th","1st Year","2nd Year","3rd Year","4th Year"};
        qua1 = new JComboBox(s1);;
        qua1.setBackground(Color.WHITE);
        qua1.setBounds(0, 0, 300, 40);
        qua1.setFont(new Font("Raleway", Font.BOLD, 18));
        JPanel quap = new JPanel();
        quap.setLayout(null);
        quap.setBounds(260, 80, 300, 40);
        quap.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        headpanel.add(quap);
        quap.add(qua1);
        
        JLabel com =new JLabel("Completed:");
        com.setFont(new Font("Calibri",Font.PLAIN,28));
        com.setBounds(630, 80, 400, 40);
        headpanel.add(com);
        String s2[] = {"Select Option","Completed","Pursuing"};
        com1 = new JComboBox(s2);
        com1.setBackground(Color.WHITE);
        com1.setBounds(0, 0, 300, 40);
        com1.setFont(new Font("Raleway", Font.BOLD, 18));
        JPanel comp = new JPanel();
        comp.setLayout(null);
        comp.setBounds(830, 80, 300, 40);
        comp.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        headpanel.add(comp);
        comp.add(com1);
        
        JLabel state =new JLabel("Institute State:");
        state.setFont(new Font("Calibri",Font.PLAIN,28));
        state.setBounds(30, 160, 400, 40);
        headpanel.add(state);
        String s3[] = {"Select Option","Andhra Pradesh","Arunachal Pradesh","Assam","Bihar","Chhattisgarh","Goa","Gujarat","Haryana","Himachal Pradesh","Jharkhand","Karnataka","Kerala","Madhya Pradesh","Maharashtra","Manipur","Meghalaya","Mizoram","Nagaland","Odisha","Punjab","Rajasthan","Sikkim","Tamil Nadu","Telangana","Tripura","Uttar Pradesh","Uttarakhand","West Bengal"};
        state1 = new JComboBox(s3);
        state1.setBackground(Color.WHITE);
        state1.setBounds(0, 0, 300, 40);
        state1.setFont(new Font("Raleway", Font.BOLD, 18));
        JPanel statep = new JPanel();
        statep.setLayout(null);
        statep.setBounds(260, 160, 300, 40);
        statep.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        headpanel.add(statep);
        statep.add(state1);
        
        JLabel dis =new JLabel("Institute District:");
        dis.setFont(new Font("Calibri",Font.PLAIN,28));
        dis.setBounds(630, 160, 400, 40);
        headpanel.add(dis);
        String s4[] = {"Select Option","Amravati","Aurangabad","Nagpur","Nashik","Mumbai City","Mumbai Suburban","Palghar","Raigad","Ratnagiri","Sindhudurg","Thane","Pune"};
        dis1 = new JComboBox(s4);
        dis1.setBackground(Color.WHITE);
        dis1.setBounds(0, 0, 300, 40);
        dis1.setFont(new Font("Raleway", Font.BOLD, 18));
        JPanel disp = new JPanel();
        disp.setLayout(null);
        disp.setBounds(830, 160, 300, 40);
        disp.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        headpanel.add(disp);
        disp.add(dis1);
        
        JLabel tal =new JLabel("Institute Taluka:");
        tal.setFont(new Font("Calibri",Font.PLAIN,28));
        tal.setBounds(30, 240, 400, 40);
        headpanel.add(tal);
        String s5[] = {"Select Option","Ambarnath","Bhiwandi","Kalyan","Murbad","Shahapur","Thane","Ulhasnagar"};
        tal1 = new JComboBox(s5);
        tal1.setBackground(Color.WHITE);
        tal1.setBounds(0, 0, 300, 40);
        tal1.setFont(new Font("Raleway", Font.BOLD, 18));
        JPanel talp = new JPanel();
        talp.setLayout(null);
        talp.setBounds(260, 240, 300, 40);
        talp.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        headpanel.add(talp);
        talp.add(tal1);
        
        JLabel name =new JLabel("College Name:");
        name.setFont(new Font("Calibri",Font.PLAIN,28));
        name.setBounds(630, 240, 400, 40);
        headpanel.add(name);
        String s6[] = {"Select Option","Veermata Jijabai Technological Institute","K. J. Somaiya Institute of Technology","SVKM's Dwarkadas J. Sanghvi College of Engineering","Fr. Conceicao Rodrigues College of Engineering","Rajiv Gandhi Institute of Technology","Pillai College of Engineering","SIES Graduate School of Technology"};
        name1 = new JComboBox(s6);
        name1.setBackground(Color.WHITE);
        name1.setBounds(0, 0, 300, 40);
        name1.setFont(new Font("Raleway", Font.BOLD, 18));
        JPanel namep = new JPanel();
        namep.setLayout(null);
        namep.setBounds(830, 240, 300, 40);
        namep.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        headpanel.add(namep);
        namep.add(name1);
        
        JLabel cour =new JLabel("Course:");
        cour.setFont(new Font("Calibri",Font.PLAIN,28));
        cour.setBounds(30, 320, 400, 40);
        headpanel.add(cour);
        String s7[] = {"Select Option","Computer Science","Information Technology","Mechanical Engineering","Electrical Engineering","Electronic and Telecommunication"};
        cour1 = new JComboBox(s7);
        cour1.setBackground(Color.WHITE);
        cour1.setBounds(0, 0, 300, 40);
        cour1.setFont(new Font("Raleway", Font.BOLD, 18));
        JPanel courp = new JPanel();
        courp.setLayout(null);
        courp.setBounds(260, 320, 300, 40);
        courp.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        headpanel.add(courp);
        courp.add(cour1);
        
        JLabel uni =new JLabel("University:");
        uni.setFont(new Font("Calibri",Font.PLAIN,28));
        uni.setBounds(630, 320, 400, 40);
        headpanel.add(uni);
        String s8[] = {"Select Option","Maharashtra University of Health Sciences","Savitribai Phule Pune University","Solapur University","University of Mumbai","Yashwantrao Chavan Maharashtra Open University"};
        uni1 = new JComboBox(s8);
        uni1.setBackground(Color.WHITE);
        uni1.setBounds(0, 0, 300, 40);
        uni1.setFont(new Font("Raleway", Font.BOLD, 18));
        JPanel unip = new JPanel();
        unip.setLayout(null);
        unip.setBounds(830, 320, 300, 40);
        unip.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        headpanel.add(unip);
        unip.add(uni1);
        
        JLabel yearc =new JLabel("Admission year:");
        yearc.setFont(new Font("Calibri",Font.PLAIN,28));
        yearc.setBounds(30, 400, 400, 40);
        headpanel.add(yearc);
        String s9[] = {"Select Option","2021","2022","2023","2024","2025"};
        yearc1 = new JComboBox(s9);
        yearc1.setBackground(Color.WHITE);
        yearc1.setBounds(0, 0, 300, 40);
        yearc1.setFont(new Font("Raleway", Font.BOLD, 18));
        JPanel yearcp = new JPanel();
        yearcp.setLayout(null);
        yearcp.setBounds(260, 400, 300, 40);
        yearcp.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        headpanel.add(yearcp);
        yearcp.add(yearc1);
        
        JLabel yearp =new JLabel("Passing year:");
        yearp.setFont(new Font("Calibri",Font.PLAIN,28));
        yearp.setBounds(630, 400, 400, 40);
        headpanel.add(yearp);
        String s10[] = {"Select Option","2025","2026","2027","2028","2029"};
        yearp1 = new JComboBox(s10);
        yearp1.setBackground(Color.WHITE);
        yearp1.setBounds(0, 0, 300, 40);
        yearp1.setFont(new Font("Raleway", Font.BOLD, 18));
        JPanel yearpp = new JPanel();
        yearpp.setLayout(null);
        yearpp.setBounds(830, 400, 300, 40);
        yearpp.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        headpanel.add(yearpp);
        yearpp.add(yearp1);
        
        JLabel res =new JLabel("Result:");
        res.setFont(new Font("Calibri",Font.PLAIN,28));
        res.setBounds(30, 480, 400, 40);
        headpanel.add(res);
        String s11[] = {"Select Option","Passed","Failed","Re-Exam"};
        res1 = new JComboBox(s11);
        res1.setBackground(Color.WHITE);
        res1.setBounds(0, 0, 300, 40);
        res1.setFont(new Font("Raleway", Font.BOLD, 18));
        JPanel resp = new JPanel();
        resp.setLayout(null);
        resp.setBounds(260, 480, 300, 40);
        resp.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        headpanel.add(resp);
        resp.add(res1);
        
        JLabel per =new JLabel("Percentage:");
        per.setFont(new Font("Calibri",Font.PLAIN,28));
        per.setBounds(630, 480, 400, 40);
        headpanel.add(per);
        JTextField per1=new JTextField(15);
        per1.setBounds(830, 480, 300, 40);
        per1.setFont(new Font("Arial", Font.PLAIN, 20));
        headpanel.add(per1);
        
        JButton b1= new JButton("SAVE");
        b1.setBackground(new Color(67, 160, 71));
        b1.setForeground(Color.WHITE);
        b1.setFont(new Font("Arial", Font.BOLD, 20));
        b1.setBounds(560, 560, 130, 50);
        headpanel.add(b1);
        b1.addActionListener(this);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1300,800);
        setVisible(true);
        setLocation(150,200);
    }
	public void actionPerformed(ActionEvent ae){
        String s1 = (String)qua1.getSelectedItem(); 
        String s2 = (String)com1.getSelectedItem();
        String s3 = (String)state1.getSelectedItem();
        String s4 = (String)dis1.getSelectedItem();
        String s5 = (String)tal1.getSelectedItem();
        String s6 = (String)name1.getSelectedItem();
        String s7 = (String)cour1.getSelectedItem();
        String s8 = (String)uni1.getSelectedItem();
        String s9 = (String)yearc1.getSelectedItem();
        String s10 = (String)yearp1.getSelectedItem();
        String s11 = (String)res1.getSelectedItem();
        
        if (s1.equals("Select Option") || s2.equals("Select Option") || s3.equals("Select Option") || s4.equals("Select Option") || s5.equals("Select Option") || s6.equals("Select Option") || s7.equals("Select Option") || s8.equals("Select Option") || s9.equals("Select Option") || s10.equals("Select Option") || s11.equals("Select Option")) {
        	JOptionPane.showMessageDialog(this, "Please select all fields.");
        } 
        else {
        	String folderPath = "UserData";
        	File folder = new File(folderPath);
        	if (!folder.exists()) {
        		folder.mkdirs();
            }
        	String filePath = folderPath + "/" + username + ".txt";
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath, true))) {
                writer.write("16.Qualification Level: " + s1 + "\n");
                writer.write("17.Completed: " + s2 + "\n");
                writer.write("18.Institute State: " + s3 + "\n");
                writer.write("19.Institute District: " + s4 + "\n");
                writer.write("20.Institute Taluka: " + s5 + "\n");
                writer.write("21.College Name: " + s6 + "\n");
                writer.write("22.Course: " + s7 + "\n");
                writer.write("23.University: " + s8 + "\n");
                writer.write("24.Admission Year: " + s9 + "\n");
                writer.write("25.Passing Year: " + s10 + "\n");
                writer.write("26.Result: " + s11 + "\n");
                writer.newLine();
                JOptionPane.showMessageDialog(this, "Data saved successfully!");
            } 
            catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "An error occurred while saving data.");
                ex.printStackTrace();
            }
        }
	}
	public static void main(String args[]){
		new Register3();
	}
}