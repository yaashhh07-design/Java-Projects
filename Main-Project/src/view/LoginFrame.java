package view;

import dao.UserDAO;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    JTextField txtUsername;
    JPasswordField txtPassword;

    JButton btnLogin;
    JButton btnClear;

    JCheckBox chkShow;

    JLabel lblRegister;

    JPanel mainPanel;
    JPanel loginPanel;

    public LoginFrame() 
    {

        setTitle("Movie Ticket Booking System - Login");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(30,30,45));

        loginPanel = new JPanel();
        loginPanel.setPreferredSize(new Dimension(450,450));
        loginPanel.setLayout(null);
        loginPanel.setBackground(Color.WHITE);
        loginPanel.setBorder(new LineBorder(new Color(52,152,219),3,true));

        JLabel title = new JLabel("USER LOGIN");
        title.setFont(new Font("Arial",Font.BOLD,28));
        title.setForeground(new Color(52,73,94));
        title.setBounds(130,30,220,35);
        loginPanel.add(title);

        JLabel l1 = new JLabel("Username");
        l1.setFont(new Font("Arial",Font.PLAIN,16));
        l1.setBounds(50,100,120,25);
        loginPanel.add(l1);

        txtUsername = new JTextField();
        txtUsername.setBounds(180,100,210,35);
        loginPanel.add(txtUsername);

        JLabel l2 = new JLabel("Password");
        l2.setFont(new Font("Arial",Font.PLAIN,16));
        l2.setBounds(50,160,120,25);
        loginPanel.add(l2);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(180,160,210,35);
        loginPanel.add(txtPassword);

        chkShow = new JCheckBox("Show Password");
        chkShow.setBackground(Color.WHITE);
        chkShow.setBounds(180,205,150,25);
        loginPanel.add(chkShow);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(80,270,120,40);
        btnLogin.setBackground(new Color(52,152,219));
        btnLogin.setForeground(Color.WHITE);
        loginPanel.add(btnLogin);

        btnClear = new JButton("Clear");
        btnClear.setBounds(240,270,120,40);
        btnClear.setBackground(new Color(231,76,60));
        btnClear.setForeground(Color.WHITE);
        loginPanel.add(btnClear);

        lblRegister = new JLabel("<HTML><U>Don't have an account? Register</U></HTML>");
        lblRegister.setForeground(Color.BLUE);
        lblRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblRegister.setBounds(115,340,250,25);
        loginPanel.add(lblRegister);
        
        chkShow.addActionListener(e -> 
        {

            if (chkShow.isSelected()) 
            {
                txtPassword.setEchoChar((char) 0);
            } 
            
            else 
            {
                txtPassword.setEchoChar('*');
            }

        });

        btnClear.addActionListener(e -> {

            txtUsername.setText("");
            txtPassword.setText("");
            txtUsername.requestFocus();

        });

        lblRegister.addMouseListener(new java.awt.event.MouseAdapter()
        {

            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) 
            {

                dispose();

                new RegisterFrame();

            }

        });

        btnLogin.addActionListener(e -> 
        {

            String username = txtUsername.getText().trim();
            String password = String.valueOf(txtPassword.getPassword());

            if (username.isEmpty() || password.isEmpty())
            {

                JOptionPane.showMessageDialog(LoginFrame.this,"Please enter Username and Password.");

                return;

            }

            UserDAO dao = new UserDAO();

            boolean status = dao.loginUser(username, password);

            if (status)
            {

                JOptionPane.showMessageDialog(
                        LoginFrame.this,
                        "Login Successful!");

                dispose();

                new DashboardFrame();

            } 
            
            else 
            {
                JOptionPane.showMessageDialog(
                        LoginFrame.this,
                        "Invalid Username or Password.");
            }

        });

        mainPanel.add(loginPanel);

        add(mainPanel);

        setVisible(true);

    }

    public static void main(String[] args)
    {

        SwingUtilities.invokeLater(() -> new LoginFrame());

    }

}