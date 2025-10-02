package ApartmentManagementSystem;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TenantHome extends JFrame implements ActionListener {
    TenantHome(){
        this.setTitle("Apartment Management System");
        this.setSize(1080, 720);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
        this.setLocationRelativeTo(null);



        this.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
