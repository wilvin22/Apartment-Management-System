package ApartmentManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class TenantOrWorkerOrAdmin extends JFrame implements ActionListener, MouseListener {
    JPanel tenantPanel, workerPanel, adminPanel;
    JButton backButton;
    JLabel tenantLabel, workerLabel, adminLabel;
    ImageIcon tenantIcon1, tenantIcon2, workerIcon1, workerIcon2, adminIcon1, adminIcon2;
    TenantOrWorkerOrAdmin(){
        this.setTitle("Apartment Management System");
        this.setSize(1080, 720);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        // Left panel
        tenantPanel = new JPanel();
        tenantPanel.setBounds(0, 0, 360, 720);
        tenantPanel.setBackground(new Color(0xedc479));
        tenantPanel.setLayout(null);
        tenantPanel.addMouseListener(this);
        this.add(tenantPanel);

        // Middle panel
        workerPanel = new JPanel();
        workerPanel.setBounds(360, 0, 360, 720);
        workerPanel.setBackground(new Color(0xedc15a));
        workerPanel.setLayout(null);
        workerPanel.addMouseListener(this);
        this.add(workerPanel);

        // Right panel
        adminPanel = new JPanel();
        adminPanel.setBounds(720, 0, 360, 720);
        adminPanel.setBackground(new Color(0xdb9e23));
        adminPanel.setLayout(null);
        adminPanel.addMouseListener(this);
        this.add(adminPanel);



        tenantIcon1 = new ImageIcon("src\\TenantIcon1.png");
        tenantIcon2 = new ImageIcon("src\\TenantIcon2.png");
        workerIcon1 = new ImageIcon("src\\workerIcon1.png");
        workerIcon2 = new ImageIcon("src\\workerIcon2.png");
        adminIcon1 = new ImageIcon("src\\adminIcon1.png");
        adminIcon2 = new ImageIcon("src\\adminIcon2.png");

        tenantLabel = new JLabel();
        tenantLabel.setText("I am a Tenant");
        tenantLabel.setHorizontalTextPosition(JLabel.CENTER);
        tenantLabel.setVerticalTextPosition(JLabel.BOTTOM);
        tenantLabel.setFont(new Font(null, Font.PLAIN, 45));
        tenantLabel.setBounds(40,150, 320,320);
        tenantLabel.setIcon(tenantIcon1);
        tenantPanel.add(tenantLabel);

        workerLabel = new JLabel();
        workerLabel.setText("I am a Worker");
        workerLabel.setHorizontalTextPosition(JLabel.CENTER);
        workerLabel.setVerticalTextPosition(JLabel.BOTTOM);
        workerLabel.setFont(new Font(null, Font.PLAIN, 45));
        workerLabel.setBounds(30,150, 320,320);
        workerLabel.setIcon(workerIcon1);
        workerPanel.add(workerLabel);

        adminLabel = new JLabel();
        adminLabel.setText("I am an Admin");
        adminLabel.setHorizontalTextPosition(JLabel.CENTER);
        adminLabel.setVerticalTextPosition(JLabel.BOTTOM);
        adminLabel.setFont(new Font(null, Font.PLAIN, 45));
        adminLabel.setBounds(35,150, 320,320);
        adminLabel.setIcon(adminIcon1);
        adminPanel.add(adminLabel);


        backButton = new JButton("Go Back to Log-in Page");
        backButton.setBounds(40, 600, 300, 30);
        backButton.addActionListener(this);
        backButton.setBackground(new Color(0xfff1d1));
        backButton.setFocusable(false);
        tenantPanel.add(backButton);

        this.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==backButton){
            this.dispose();
            LoginFrame loginFrame = new LoginFrame();
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if(e.getSource()==tenantPanel){
            this.dispose();
            TenantHome tenantHome = new TenantHome();
        }
        if (e.getSource()==adminPanel){
            this.dispose();
            AdminHome adminHome = new AdminHome();
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        if(e.getSource()==tenantPanel){
            tenantLabel.setIcon(tenantIcon2);
        }
        if(e.getSource()==workerPanel){
            workerLabel.setIcon(workerIcon2);
        }
        if(e.getSource()==adminPanel){
            adminLabel.setIcon(adminIcon2);
        }

    }

    @Override
    public void mouseExited(MouseEvent e) {
        if (e.getSource()==tenantPanel){
            tenantLabel.setIcon(tenantIcon1);
        }
        if(e.getSource()==workerPanel){
            workerLabel.setIcon(workerIcon1);
        }
        if(e.getSource()==adminPanel){
            adminLabel.setIcon(adminIcon1);
        }
    }
}
