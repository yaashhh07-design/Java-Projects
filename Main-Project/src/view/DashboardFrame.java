package view;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class DashboardFrame extends JFrame {

    //================ TITLE ==================

    JLabel lblTitle;

    //================ LABELS ==================

    JLabel lblTheater;
    JLabel lblMovie;
    JLabel lblShowTime;
    JLabel lblSeatType;
    JLabel lblTickets;
    JLabel lblPrice;
    JLabel lblGST;
    JLabel lblGrandTotal;

    //================ COMBO BOX ==================

    JComboBox<String> cmbTheater;
    JComboBox<String> cmbMovie;
    JComboBox<String> cmbShowTime;
    JComboBox<String> cmbSeatType;

    //================ SPINNER ==================

    JSpinner spTickets;

    //================ TEXT FIELDS ==================

    JTextField txtPrice;
    JTextField txtGST;
    JTextField txtGrandTotal;

    //================ BUTTONS ==================

    JButton btnCalculate;
    JButton btnBook;
    JButton btnCancel;
    JButton btnLogout;

    //================ RECEIPT ==================

    JTextArea txtReceipt;

    //================ PANELS ==================

    JPanel mainPanel;
    JPanel bookingPanel;
    JPanel receiptPanel;
    JPanel seatPanel;

    //================ SEATS ==================

    JButton[][] seats = new JButton[8][14];

    boolean[][] bookedSeats = new boolean[8][14];

    char[] rows = {'A','B','C','D','E','F','G','H'};

    public DashboardFrame() 
    {

        setTitle("Movie Ticket Booking System");

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(20,20,30));
        
        
        
      //================ MAIN PANEL ==================

        mainPanel = new JPanel(new BorderLayout());

        mainPanel.setBackground(new Color(20,20,30));
        
        

        //================ HEADER ==================

        lblTitle = new JLabel(
                "MOVIE TICKET BOOKING SYSTEM",
                SwingConstants.CENTER);

        lblTitle.setFont(new Font("Arial", Font.BOLD, 32));

        lblTitle.setForeground(Color.WHITE);

        lblTitle.setOpaque(true);

        lblTitle.setBackground(new Color(30,30,50));

        lblTitle.setPreferredSize(new Dimension(100,70));

        mainPanel.add(lblTitle, BorderLayout.NORTH);
        
        

        //================ BOOKING PANEL ==================

        bookingPanel = new JPanel(null);

        bookingPanel.setPreferredSize(new Dimension(720,900));

        bookingPanel.setBackground(new Color(45,45,65));

        bookingPanel.setBorder(new TitledBorder(
                new LineBorder(Color.WHITE,2),
                "Book Ticket",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial",Font.BOLD,18),
                Color.WHITE));

        
        
        //================ RECEIPT PANEL ==================

        receiptPanel = new JPanel(null);

        receiptPanel.setPreferredSize(new Dimension(430,900));

        receiptPanel.setBackground(new Color(55,55,75));

        receiptPanel.setBorder(new TitledBorder(
                new LineBorder(Color.WHITE,2),
                "Booking Receipt",
                TitledBorder.LEFT,
                TitledBorder.TOP,
                new Font("Arial",Font.BOLD,18),
                Color.WHITE));

        
        
        //================ CENTER PANEL ==================

        JPanel centerPanel = new JPanel(
                new FlowLayout(
                        FlowLayout.CENTER,
                        120,
                        20));
        centerPanel.setPreferredSize(new Dimension(1400,950));

        centerPanel.setBackground(new Color(20,20,30));

        centerPanel.add(bookingPanel);

        centerPanel.add(receiptPanel);
        
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        

        
        
        //================ THEATER ==================

        lblTheater = new JLabel("Theater");

        lblTheater.setBounds(40,40,150,30);

        lblTheater.setForeground(Color.WHITE);

        lblTheater.setFont(new Font("Arial",Font.PLAIN,16));

        bookingPanel.add(lblTheater);

        cmbTheater = new JComboBox<>();

        cmbTheater.addItem("PVR Cinemas");
        cmbTheater.addItem("INOX");
        cmbTheater.addItem("AGS Cinemas");
        cmbTheater.addItem("SPI Palazzo");
        cmbTheater.addItem("Rohini Silver Screens");
        cmbTheater.addItem("KG Cinemas");
        cmbTheater.addItem("Sathyam Cinemas");
        cmbTheater.addItem("Cinepolis");
        cmbTheater.addItem("Miraj Cinemas");
        cmbTheater.addItem("Sri Sakthi Cinemas");

        cmbTheater.setBounds(220,40,420,35);

        cmbTheater.setFont(new Font("Arial",Font.PLAIN,15));

        bookingPanel.add(cmbTheater);

        
        
        //================ MOVIE ==================

        lblMovie = new JLabel("Movie");

        lblMovie.setBounds(40,90,150,30);

        lblMovie.setForeground(Color.WHITE);

        lblMovie.setFont(new Font("Arial",Font.PLAIN,16));

        bookingPanel.add(lblMovie);

        cmbMovie = new JComboBox<>();

        cmbMovie.addItem("Leo");
        cmbMovie.addItem("Vikram");
        cmbMovie.addItem("Jailer");
        cmbMovie.addItem("Master");
        cmbMovie.addItem("Beast");
        cmbMovie.addItem("Avengers : Endgame");
        cmbMovie.addItem("Spider-Man : No Way Home");
        cmbMovie.addItem("Interstellar");
        cmbMovie.addItem("Pushpa 2");
        cmbMovie.addItem("Kalki 2898 AD");

        cmbMovie.setBounds(220,90,420,35);

        cmbMovie.setFont(new Font("Arial",Font.PLAIN,15));

        bookingPanel.add(cmbMovie);

        
        
        //================ SHOW TIME ==================

        lblShowTime = new JLabel("Show Time");

        lblShowTime.setBounds(40,140,150,30);

        lblShowTime.setForeground(Color.WHITE);

        lblShowTime.setFont(new Font("Arial",Font.PLAIN,16));

        bookingPanel.add(lblShowTime);

        cmbShowTime = new JComboBox<>();

        cmbShowTime.addItem("10:00 AM");
        cmbShowTime.addItem("01:00 PM");
        cmbShowTime.addItem("04:00 PM");
        cmbShowTime.addItem("07:00 PM");
        cmbShowTime.addItem("10:30 PM");

        cmbShowTime.setBounds(220,140,420,35);

        cmbShowTime.setFont(new Font("Arial",Font.PLAIN,15));

        bookingPanel.add(cmbShowTime);

        
        
        //================ SEAT TYPE ==================

        lblSeatType = new JLabel("Seat Type");

        lblSeatType.setBounds(40,190,150,30);

        lblSeatType.setForeground(Color.WHITE);

        lblSeatType.setFont(new Font("Arial",Font.PLAIN,16));

        bookingPanel.add(lblSeatType);

        cmbSeatType = new JComboBox<>();

        cmbSeatType.addItem("Silver - ₹180");
        cmbSeatType.addItem("Gold - ₹280");
        cmbSeatType.addItem("Platinum - ₹450");

        cmbSeatType.setBounds(220,190,420,35);

        cmbSeatType.setFont(new Font("Arial",Font.PLAIN,15));

        bookingPanel.add(cmbSeatType);
        
        
        
      //================ NUMBER OF TICKETS ==================

        lblTickets = new JLabel("No. of Tickets");
        lblTickets.setBounds(40,240,150,30);
        lblTickets.setForeground(Color.WHITE);
        lblTickets.setFont(new Font("Arial",Font.PLAIN,16));
        bookingPanel.add(lblTickets);

        spTickets = new JSpinner(new SpinnerNumberModel(1,1,20,1));
        spTickets.setBounds(220,240,120,35);
        bookingPanel.add(spTickets);

        
        
        //================ TICKET PRICE ==================

        lblPrice = new JLabel("Ticket Price");
        lblPrice.setBounds(40,290,150,30);
        lblPrice.setForeground(Color.WHITE);
        lblPrice.setFont(new Font("Arial",Font.PLAIN,16));
        bookingPanel.add(lblPrice);

        txtPrice = new JTextField();
        txtPrice.setEditable(false);
        txtPrice.setBounds(220,290,180,35);
        bookingPanel.add(txtPrice);
        
        

        //================ GST ==================

        lblGST = new JLabel("GST (18%)");
        lblGST.setBounds(40,340,150,30);
        lblGST.setForeground(Color.WHITE);
        lblGST.setFont(new Font("Arial",Font.PLAIN,16));
        bookingPanel.add(lblGST);

        txtGST = new JTextField();
        txtGST.setEditable(false);
        txtGST.setBounds(220,340,180,35);
        bookingPanel.add(txtGST);
        
        

        //================ GRAND TOTAL ==================

        lblGrandTotal = new JLabel("Grand Total");
        lblGrandTotal.setBounds(40,390,150,30);
        lblGrandTotal.setForeground(Color.WHITE);
        lblGrandTotal.setFont(new Font("Arial",Font.BOLD,16));
        bookingPanel.add(lblGrandTotal);

        txtGrandTotal = new JTextField();
        txtGrandTotal.setEditable(false);
        txtGrandTotal.setBounds(220,390,180,35);
        bookingPanel.add(txtGrandTotal);
        
        

        //================ SCREEN ==================

        JLabel lblScreen = new JLabel(
                "======================== SCREEN ========================",
                SwingConstants.CENTER);

        lblScreen.setForeground(Color.YELLOW);
        lblScreen.setFont(new Font("Arial",Font.BOLD,18));
        lblScreen.setBounds(20,440,680,30);
        bookingPanel.add(lblScreen);
        
        

        //================ SEAT PANEL ==================

        seatPanel = new JPanel();

        seatPanel.setLayout(new GridLayout(8,14,4,4));

        seatPanel.setBackground(new Color(45,45,65));

        seatPanel.setBounds(20,480,680,220);

        bookingPanel.add(seatPanel);
        
        

        //================ CREATE 112 SEATS ==================

        for(int i=0;i<8;i++)
        {

            for(int j=0;j<14;j++)
            {

                String seatNo = rows[i] + String.valueOf(j+1);

                seats[i][j] = new JButton(seatNo);

                seats[i][j].setEnabled(false);

                seats[i][j].setBackground(new Color(46,204,113));

                seats[i][j].setForeground(Color.WHITE);

                seats[i][j].setFont(new Font("Arial",Font.BOLD,10));

                seats[i][j].setFocusPainted(false);

                seatPanel.add(seats[i][j]);

            }

        }

        
        
        //================ LEGEND ==================

        JLabel lblAvailable = new JLabel("■ Available");
        lblAvailable.setForeground(new Color(46,204,113));
        lblAvailable.setBounds(40,715,120,25);
        bookingPanel.add(lblAvailable);

        JLabel lblBooked = new JLabel("■ Booked");
        lblBooked.setForeground(new Color(231,76,60));
        lblBooked.setBounds(220,715,120,25);
        bookingPanel.add(lblBooked);
        
        
        
      //================ RECEIPT TITLE ==================

        JLabel lblReceiptTitle = new JLabel("BOOKING RECEIPT");

        lblReceiptTitle.setFont(new Font("Arial", Font.BOLD, 22));

        lblReceiptTitle.setForeground(Color.WHITE);

        lblReceiptTitle.setBounds(90,30,250,30);

        receiptPanel.add(lblReceiptTitle);
        
        

        //================ RECEIPT AREA ==================

        txtReceipt = new JTextArea();

        txtReceipt.setEditable(false);

        txtReceipt.setFont(new Font("Monospaced", Font.PLAIN, 14));

        txtReceipt.setLineWrap(true);

        txtReceipt.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(txtReceipt);

        scroll.setBounds(20,80,390,500);

        receiptPanel.add(scroll);

        
        
        //================ BUTTONS ==================

        btnCalculate = new JButton("Calculate Price");

        btnCalculate.setBounds(20,610,180,45);

        btnCalculate.setBackground(new Color(52,152,219));

        btnCalculate.setForeground(Color.WHITE);

        btnCalculate.setFont(new Font("Arial",Font.BOLD,14));

        receiptPanel.add(btnCalculate);

        btnBook = new JButton("Book Ticket");

        btnBook.setBounds(220,610,180,45);

        btnBook.setBackground(new Color(46,204,113));

        btnBook.setForeground(Color.WHITE);

        btnBook.setFont(new Font("Arial",Font.BOLD,14));

        receiptPanel.add(btnBook);

        btnCancel = new JButton("Cancel Booking");

        btnCancel.setBounds(20,675,180,45);

        btnCancel.setBackground(new Color(231,76,60));

        btnCancel.setForeground(Color.WHITE);

        btnCancel.setFont(new Font("Arial",Font.BOLD,14));

        receiptPanel.add(btnCancel);

        btnLogout = new JButton("Logout");

        btnLogout.setBounds(220,675,180,45);

        btnLogout.setBackground(new Color(155,89,182));

        btnLogout.setForeground(Color.WHITE);

        btnLogout.setFont(new Font("Arial",Font.BOLD,14));

        receiptPanel.add(btnLogout);
        
        

        //================ CALCULATE PRICE ==================

        btnCalculate.addActionListener(e -> {

            int price;

            String seatType = cmbSeatType.getSelectedItem().toString();

            if(seatType.contains("Silver"))
            {

                price = 180;

            }
            else if(seatType.contains("Gold"))
            {

                price = 280;

            }
            else
            {

                price = 450;

            }

            int tickets = (Integer)spTickets.getValue();

            double ticketPrice = price * tickets;

            double gst = ticketPrice * 0.18;

            double total = ticketPrice + gst;

            txtPrice.setText("₹ " + ticketPrice);

            txtGST.setText(String.format("₹ %.2f", gst));

            txtGrandTotal.setText(String.format("₹ %.2f", total));

        });
        
        
        
      //================ BOOK TICKET ==================

        btnBook.addActionListener(e -> 
        {

            if(txtGrandTotal.getText().isEmpty())
            {

                JOptionPane.showMessageDialog(
                        this,
                        "Please calculate the ticket price first.");

                return;

            }

            int tickets = (Integer) spTickets.getValue();

            int available = 0;

            for(int i=0;i<8;i++)
            {

                for(int j=0;j<14;j++)
                {

                    if(!bookedSeats[i][j])
                    {

                        available++;

                    }

                }

            }

            if(tickets > available)
            {

                JOptionPane.showMessageDialog(
                        this,
                        "Only " + available + " seats are available.");

                return;

            }

            StringBuilder seatNumbers = new StringBuilder();

            int allotted = 0;

            for(int i=0;i<8 && allotted<tickets;i++)
            {

                for(int j=0;j<14 && allotted<tickets;j++)
                {

                    if(!bookedSeats[i][j])
                    {

                        bookedSeats[i][j]=true;

                        seats[i][j].setBackground(new Color(231,76,60));

                        seatNumbers.append(rows[i]).append(j+1);

                        allotted++;

                        if(allotted<tickets)
                        {

                            seatNumbers.append(", ");

                        }

                    }

                }

            }

            String bookingId = "BK" + (1000 + (int)(Math.random()*9000));

            txtReceipt.setText("");

            txtReceipt.append("=====================================\n");
            txtReceipt.append("       MOVIE TICKET RECEIPT\n");
            txtReceipt.append("=====================================\n\n");

            txtReceipt.append("Booking ID : " + bookingId + "\n\n");

            txtReceipt.append("Theater : " + cmbTheater.getSelectedItem() + "\n\n");

            txtReceipt.append("Movie : " + cmbMovie.getSelectedItem() + "\n\n");

            txtReceipt.append("Show Time : " + cmbShowTime.getSelectedItem() + "\n\n");

            txtReceipt.append("Seat Type : " + cmbSeatType.getSelectedItem() + "\n\n");

            txtReceipt.append("Seats :\n");

            txtReceipt.append(seatNumbers.toString());

            txtReceipt.append("\n\n");

            txtReceipt.append("Tickets : " + tickets + "\n\n");

            txtReceipt.append("Ticket Price : " + txtPrice.getText() + "\n");

            txtReceipt.append("GST : " + txtGST.getText() + "\n");

            txtReceipt.append("Grand Total : " + txtGrandTotal.getText() + "\n\n");

            txtReceipt.append("Booking Date : " + LocalDate.now() + "\n");

            txtReceipt.append("Booking Time : " + LocalTime.now().withNano(0) + "\n\n");

            txtReceipt.append("Status : CONFIRMED\n\n");

            txtReceipt.append("Enjoy Your Movie 🍿");

            JOptionPane.showMessageDialog(
                    this,
                    "Booking Successful!");

        });
        
        btnCancel.addActionListener(e -> 
        {

            cmbTheater.setSelectedIndex(0);

            cmbMovie.setSelectedIndex(0);

            cmbShowTime.setSelectedIndex(0);

            cmbSeatType.setSelectedIndex(0);

            spTickets.setValue(1);

            txtPrice.setText("");

            txtGST.setText("");

            txtGrandTotal.setText("");

            txtReceipt.setText("");

            JOptionPane.showMessageDialog(
                    this,
                    "Booking form cleared.");

        });
        
        btnLogout.addActionListener(e -> 
        {

            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Do you want to Logout?",
                    "Logout",
                    JOptionPane.YES_NO_OPTION);

            if(option==JOptionPane.YES_OPTION)
            {

                dispose();

                new LoginFrame();

            }

        });
        
        JScrollPane scrollPane = new JScrollPane(mainPanel);

        scrollPane.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        scrollPane.getVerticalScrollBar().setUnitIncrement(20);

        add(scrollPane);

        setVisible(true);

        }
    public static void main(String[] args) 
    {

        SwingUtilities.invokeLater(() -> new DashboardFrame());

    }

    }