package ApartmentManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame implements ActionListener {
    JPanel leftPanel, rightPanel;
    JLabel leftLabel, rightLabel, usernameLabel, passwordLabel, noteLabel;
    JButton LogInbutton, SignUpbutton, forgotPass;
    JTextField username;
    JPasswordField password;

    LoginFrame() {
        this.setTitle("Apartment Management System");
        this.setSize(1080, 720);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        // Left panel
        leftPanel = new JPanel();
        leftPanel.setBounds(0, 0, 540, 720);
        leftPanel.setBackground(new Color(0xedc479));
        leftPanel.setLayout(null); // so we can position inside

        // Right panel
        rightPanel = new JPanel();
        rightPanel.setBounds(540, 0, 540, 720);
        rightPanel.setLayout(null);

        // Label in panel1
        leftLabel = new JLabel("Apartment Management System");
        leftLabel.setFont(new Font("Sans Serif", Font.BOLD, 25));
        leftLabel.setForeground(new Color(0x3b2c20));
        leftLabel.setBounds(80, 80, 450, 40);
        leftPanel.add(leftLabel);

        // Label2 for image
        rightLabel = new JLabel();
        rightLabel.setIcon(new ImageIcon("src\\LoginScreenImage.png"));
        rightLabel.setBounds(0, 0, 540, 720); // adjust size to fit your image
        rightPanel.add(rightLabel);

        // Username field
        username = new JTextField();
        username.setBounds(120, 200, 300, 30);
        username.setBackground(new Color(0xfcfaeb));
        leftPanel.add(username);


        usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(120, 170, 150, 30);
        leftPanel.add(usernameLabel);

        // Password field
        password = new JPasswordField();
        password.setBounds(120, 275, 300, 30);
        password.setBackground(new Color(0xfcfaeb));
        leftPanel.add(password);

        passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(120, 245, 150, 30);
        leftPanel.add(passwordLabel);

        // Button
        LogInbutton = new JButton("Log In");
        LogInbutton.setBounds(120, 375, 300, 30);
        LogInbutton.setFocusable(false);
        LogInbutton.setBackground(new Color(0xfff1d1));
        LogInbutton.addActionListener(this);
        leftPanel.add(LogInbutton);

        SignUpbutton = new JButton("Sign Up");
        SignUpbutton.setBounds(120, 425, 300, 30);
        SignUpbutton.setFocusable(false);
        SignUpbutton.setBackground(new Color(0xfff1d1));
        SignUpbutton.addActionListener(this);
        leftPanel.add(SignUpbutton);

        forgotPass = new JButton("Forgot Password?");
        forgotPass.setBounds(120, 315, 140, 20);
        forgotPass.setFocusable(false);
        forgotPass.setBackground(new Color(0xfff1d1));
        forgotPass.addActionListener(this);
        leftPanel.add(forgotPass);

        this.add(leftPanel);
        this.add(rightPanel);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==SignUpbutton){
            this.dispose();
            SignUpFrame signUpFrame = new SignUpFrame();
        }
        if(e.getSource()==LogInbutton){
            this.dispose();
            TenantOrWorkerOrAdmin ToWoA = new TenantOrWorkerOrAdmin();
        }
    }
}
