package ApartmentManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class AdminHome extends JFrame implements ActionListener, MouseListener {
    JButton backButton;
    AdminHome(){
        this.setTitle("Apartment Management System");
        this.setSize(1080, 720);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        backButton = new JButton("Go Back to Log-in Page");
        backButton.setBounds(120, 550, 300, 30);
        backButton.addActionListener(this);
        backButton.setBackground(new Color(0xfff1d1));
        backButton.setFocusable(false);
        this.add(backButton);

        this.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {

    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
