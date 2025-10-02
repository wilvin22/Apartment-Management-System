package ApartmentManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SignUpFrame extends JFrame implements ActionListener {
    JPanel leftPanel, rightPanel;
    JLabel leftLabel, rightLabel, fullNameLabel, userNameLabel, passwordLabel, confirmPasswordLabel, emailLabel, contactNumLabel;
    JButton backButton, createAccButton;
    JTextField fullName, userName, email, contactNum;
    JPasswordField password, confirmPassword;


    SignUpFrame(){
        this.setTitle("Apartment Management System");
        this.setSize(1080, 720);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        //**************************************************************
        // Left panel
        leftPanel = new JPanel();
        leftPanel.setBounds(0, 0, 540, 720);
        leftPanel.setBackground(new Color(0xedc479));
        leftPanel.setLayout(null); // so we can position inside

        // Right panel
        rightPanel = new JPanel();
        rightPanel.setBounds(540, 0, 540, 720);
        rightPanel.setLayout(null);
        //**************************************************************
        // Label in panel1
        leftLabel = new JLabel("Create Account");
        leftLabel.setFont(new Font("Sans Serif", Font.BOLD, 25));
        leftLabel.setForeground(new Color(0x3b2c20));
        leftLabel.setBounds(175, 80, 450, 40);
        leftPanel.add(leftLabel);

        fullNameLabel = new JLabel("Full Name: (Dela Cruz, Juan D.)");
        fullNameLabel.setBounds(120, 150, 300, 30);
        leftPanel.add(fullNameLabel);

        userNameLabel = new JLabel("Username:");
        userNameLabel.setBounds(120, 200, 300, 30);
        leftPanel.add(userNameLabel);

        passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(120, 250, 300, 30);
        leftPanel.add(passwordLabel);

        confirmPasswordLabel = new JLabel("Confirm Password:");
        confirmPasswordLabel.setBounds(120, 300, 300, 30);
        leftPanel.add(confirmPasswordLabel);

        emailLabel = new JLabel("Email: (hello123@gmail.com)");
        emailLabel.setBounds(120, 350, 300, 30);
        leftPanel.add(emailLabel);

        contactNumLabel = new JLabel("Contact Number: (09xxxxxxxxx)");
        contactNumLabel.setBounds(120, 400, 300, 30);
        leftPanel.add(contactNumLabel);

        // Label2 for image
        rightLabel = new JLabel();
        rightLabel.setIcon(new ImageIcon("src\\LoginScreenImage.png"));
        rightLabel.setBounds(0, 0, 540, 720); // adjust size to fit your image
        rightPanel.add(rightLabel);
        //**************************************************************

        //TextFields
        fullName = new JTextField();
        fullName.setBounds(120, 175, 300, 30);
        leftPanel.add(fullName);

        userName = new JTextField();
        userName.setBounds(120, 225, 300, 30);
        leftPanel.add(userName);

        password = new JPasswordField();
        password.setBounds(120, 275, 300, 30);
        leftPanel.add(password);

        confirmPassword = new JPasswordField();
        confirmPassword.setBounds(120, 325, 300, 30);
        leftPanel.add(confirmPassword);

        email = new JTextField();
        email.setBounds(120, 375, 300, 30);
        leftPanel.add(email);

        contactNum = new JTextField();
        contactNum.setBounds(120, 425, 300, 30);
        leftPanel.add(contactNum);

        createAccButton = new JButton("Create Account");
        createAccButton.setBounds(120, 475, 300, 30);
        createAccButton.addActionListener(this);
        createAccButton.setBackground(new Color(0xfff1d1));
        createAccButton.setFocusable(false);
        leftPanel.add(createAccButton);

        backButton = new JButton("Back");
        backButton.setBounds(120, 550, 300, 30);
        backButton.addActionListener(this);
        backButton.setBackground(new Color(0xfff1d1));
        backButton.setFocusable(false);
        leftPanel.add(backButton);
        //**************************************************************

        this.add(leftPanel);
        this.add(rightPanel);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==backButton){
            this.dispose();
            LoginFrame tenantLoginFrame = new LoginFrame();
        }
    }
}
