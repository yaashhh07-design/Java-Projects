package view;

import dao.UserDAO;
import model.User;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class RegisterFrame extends JFrame 
{

    JTextField txtName;
    JTextField txtUsername;
    JTextField txtEmail;
    JTextField txtPhone;

    JTextArea txtAddress;

    JPasswordField txtPassword;
    JPasswordField txtConfirm;

    JRadioButton rbMale;
    JRadioButton rbFemale;
    JRadioButton rbOther;

    ButtonGroup genderGroup;

    JCheckBox chkShowPassword;

    JButton btnRegister;
    JButton btnClear;

    JLabel lblLogin;

    JPanel mainPanel;
    JPanel registerPanel;

    public RegisterFrame() 
    {

        setTitle("Movie Ticket Booking System - Register");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(30,30,45));

        registerPanel = new JPanel();
        registerPanel.setPreferredSize(new Dimension(650,700));
        registerPanel.setLayout(null);
        registerPanel.setBackground(Color.WHITE);
        registerPanel.setBorder(new LineBorder(new Color(52,152,219),3,true));

        JLabel title = new JLabel("USER REGISTRATION");
        title.setFont(new Font("Arial",Font.BOLD,28));
        title.setForeground(new Color(52,73,94));
        title.setBounds(160,20,350,35);
        registerPanel.add(title);

        JLabel lblName = new JLabel("Full Name");
        lblName.setFont(new Font("Arial",Font.PLAIN,16));
        lblName.setBounds(60,90,130,30);
        registerPanel.add(lblName);

        txtName = new JTextField();
        txtName.setBounds(220,90,340,35);
        registerPanel.add(txtName);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Arial",Font.PLAIN,16));
        lblUsername.setBounds(60,140,130,30);
        registerPanel.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setBounds(220,140,340,35);
        registerPanel.add(txtUsername);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setFont(new Font("Arial",Font.PLAIN,16));
        lblEmail.setBounds(60,190,130,30);
        registerPanel.add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(220,190,340,35);
        registerPanel.add(txtEmail);

        JLabel lblPhone = new JLabel("Phone Number");
        lblPhone.setFont(new Font("Arial",Font.PLAIN,16));
        lblPhone.setBounds(60,240,130,30);
        registerPanel.add(lblPhone);

        txtPhone = new JTextField();
        txtPhone.setBounds(220,240,340,35);
        registerPanel.add(txtPhone);

        JLabel lblGender = new JLabel("Gender");
        lblGender.setFont(new Font("Arial",Font.PLAIN,16));
        lblGender.setBounds(60,290,130,30);
        registerPanel.add(lblGender);

        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        rbOther = new JRadioButton("Other");

        rbMale.setBackground(Color.WHITE);
        rbFemale.setBackground(Color.WHITE);
        rbOther.setBackground(Color.WHITE);

        rbMale.setBounds(220,290,80,30);
        rbFemale.setBounds(320,290,100,30);
        rbOther.setBounds(440,290,80,30);

        genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);
        genderGroup.add(rbOther);

        registerPanel.add(rbMale);
        registerPanel.add(rbFemale);
        registerPanel.add(rbOther);

        JLabel lblAddress = new JLabel("Address");
        lblAddress.setFont(new Font("Arial",Font.PLAIN,16));
        lblAddress.setBounds(60,340,130,30);
        registerPanel.add(lblAddress);

        txtAddress = new JTextArea();
        txtAddress.setLineWrap(true);
        txtAddress.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(txtAddress);
        scroll.setBounds(220,340,340,80);
        registerPanel.add(scroll);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Arial",Font.PLAIN,16));
        lblPassword.setBounds(60,440,130,30);
        registerPanel.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(220,440,340,35);
        registerPanel.add(txtPassword);

        JLabel lblConfirm = new JLabel("Confirm Password");
        lblConfirm.setFont(new Font("Arial",Font.PLAIN,16));
        lblConfirm.setBounds(60,490,150,30);
        registerPanel.add(lblConfirm);

        txtConfirm = new JPasswordField();
        txtConfirm.setBounds(220,490,340,35);
        registerPanel.add(txtConfirm);
        
        chkShowPassword = new JCheckBox("Show Password");
        chkShowPassword.setBackground(Color.WHITE);
        chkShowPassword.setBounds(220,540,160,25);
        registerPanel.add(chkShowPassword);

        btnRegister = new JButton("Register");
        btnRegister.setBounds(170,590,130,40);
        btnRegister.setBackground(new Color(46,204,113));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFocusPainted(false);
        registerPanel.add(btnRegister);

        btnClear = new JButton("Clear");
        btnClear.setBounds(340,590,130,40);
        btnClear.setBackground(new Color(231,76,60));
        btnClear.setForeground(Color.WHITE);
        btnClear.setFocusPainted(false);
        registerPanel.add(btnClear);

        lblLogin = new JLabel("<HTML><U>Already have an account? Login</U></HTML>");
        lblLogin.setForeground(new Color(41,128,185));
        lblLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblLogin.setBounds(220,645,230,25);
        registerPanel.add(lblLogin);

        chkShowPassword.addActionListener(e -> 
        {

            if (chkShowPassword.isSelected())
            {
                txtPassword.setEchoChar((char) 0);
                txtConfirm.setEchoChar((char) 0);
            } 
            
            else 
            {
                txtPassword.setEchoChar('*');
                txtConfirm.setEchoChar('*');
            }

        });

        btnClear.addActionListener(e -> {

            txtName.setText("");
            txtUsername.setText("");
            txtEmail.setText("");
            txtPhone.setText("");
            txtAddress.setText("");
            txtPassword.setText("");
            txtConfirm.setText("");

            genderGroup.clearSelection();

            txtName.requestFocus();

        });

        lblLogin.addMouseListener(new java.awt.event.MouseAdapter() 
        {

            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) 
            {

                dispose();
                new LoginFrame();

            }

        });

        btnRegister.addActionListener(e -> 
        {

            String fullName = txtName.getText().trim();
            String username = txtUsername.getText().trim();
            String email = txtEmail.getText().trim();
            String phone = txtPhone.getText().trim();
            String address = txtAddress.getText().trim();

            String password = String.valueOf(txtPassword.getPassword());
            String confirm = String.valueOf(txtConfirm.getPassword());

            String gender = "";

            if (rbMale.isSelected())
            {
            	gender = "Male";
            }
            
            else if (rbFemale.isSelected())
            {
            	gender = "Female";
            }
            
            else if (rbOther.isSelected())
            {
            	gender = "Other";
            }

            // Empty Validation
            if (	fullName.isEmpty() || username.isEmpty() 
            		|| email.isEmpty() || phone.isEmpty() || gender.isEmpty() 
            		|| address.isEmpty() || password.isEmpty() || confirm.isEmpty()) 
            {

                JOptionPane.showMessageDialog(RegisterFrame.this,
                        "Please fill all fields.");

                return;
            }

            // Name Validation
            if (!fullName.matches("[A-Za-z ]+"))
            {

                JOptionPane.showMessageDialog(RegisterFrame.this,
                        "Full Name should contain only letters.");

                return;
            }

            // Username Validation
            if (username.length() < 4) 
            {

                JOptionPane.showMessageDialog(RegisterFrame.this,
                        "Username must be at least 4 characters.");

                return;
            }

            
            
            // Email Validation
            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
            {

                JOptionPane.showMessageDialog(RegisterFrame.this,
                        "Invalid Email Address.");

                return;
            }

            
            // Phone Validation
            if (!phone.matches("\\d{10}")) 
            {

                JOptionPane.showMessageDialog(RegisterFrame.this,
                        "Phone Number must contain exactly 10 digits.");

                return;
            }

            
            // Password Validation
            if (!password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$")) 
            {

                JOptionPane.showMessageDialog(RegisterFrame.this,
                        "Password must contain:\n"
                        + "• One Uppercase Letter\n"
                        + "• One Lowercase Letter\n"
                        + "• One Number\n"
                        + "• One Special Character\n"
                        + "• Minimum 8 Characters");

                return;
            }

            if (!password.equals(confirm)) 
            {

                JOptionPane.showMessageDialog(RegisterFrame.this,
                        "Passwords do not match.");

                return;
            }
            
            User user = new User();

            user.setFullName(fullName);
            user.setUsername(username);
            user.setEmail(email);
            user.setPhone(phone);
            user.setGender(gender);
            user.setAddress(address);
            user.setPassword(password);

            UserDAO dao = new UserDAO();

            boolean status = dao.registerUser(user);

            if (status) 
            {

                JOptionPane.showMessageDialog(
                        RegisterFrame.this,
                        "Registration Successful!");

                dispose();

                new LoginFrame();

            } 
            
            else 
            {

                JOptionPane.showMessageDialog(
                        RegisterFrame.this,
                        "Registration Failed!\nUsername or Email may already exist.");

            }

        });

        mainPanel.add(registerPanel);

        add(mainPanel);

        setVisible(true);

    }

    public static void main(String[] args) 
    {

        SwingUtilities.invokeLater(() -> new RegisterFrame());

    }

}