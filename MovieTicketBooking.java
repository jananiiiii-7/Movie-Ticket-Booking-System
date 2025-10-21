package movieticket;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MovieTicketBooking extends JFrame {
    private static final int TOTAL_SEATS = 16;
    private JButton[] seatButtons = new JButton[TOTAL_SEATS];
    private boolean[] seatBooked = new boolean[TOTAL_SEATS];
    private JComboBox<String> movieDropdown;
    private JLabel totalLabel;
    private int totalPrice = 0;
    private final int PRICE_PER_TICKET = 150;

    public MovieTicketBooking() {
        setTitle("Movie Ticket Booking System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel headerLabel = new JLabel("🎬 Movie Ticket Booking System", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(headerLabel, BorderLayout.NORTH);

        JPanel moviePanel = new JPanel();
        moviePanel.add(new JLabel("Select Movie: "));
        movieDropdown = new JComboBox<>(new String[]{"Inception", "Interstellar", "Avatar", "Oppenheimer"});
        moviePanel.add(movieDropdown);
        add(moviePanel, BorderLayout.NORTH);

        JPanel seatsPanel = new JPanel(new GridLayout(4, 4, 10, 10));
        seatsPanel.setBorder(BorderFactory.createTitledBorder("Select Your Seats"));

        for (int i = 0; i < TOTAL_SEATS; i++) {
            seatButtons[i] = new JButton("Seat " + (i + 1));
            seatButtons[i].setBackground(Color.GREEN);
            seatButtons[i].setOpaque(true);
            seatButtons[i].setBorderPainted(false);

            final int seatNum = i;
            seatButtons[i].addActionListener(e -> toggleSeat(seatNum));

            seatsPanel.add(seatButtons[i]);
        }
        add(seatsPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        JPanel infoPanel = new JPanel(new FlowLayout());
        infoPanel.add(new JLabel("Green: Available"));
        infoPanel.add(createColorBox(Color.GREEN));
        infoPanel.add(new JLabel("Red: Booked"));
        infoPanel.add(createColorBox(Color.RED));
        bottomPanel.add(infoPanel, BorderLayout.NORTH);

        totalLabel = new JLabel("Total: ₹0", SwingConstants.CENTER);
        totalLabel.setFont(new Font("Arial", Font.BOLD, 14));
        bottomPanel.add(totalLabel, BorderLayout.CENTER);

        JButton confirmButton = new JButton("Confirm Booking");
        confirmButton.setBackground(new Color(0, 102, 204));
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setFocusPainted(false);
        confirmButton.setFont(new Font("Arial", Font.BOLD, 14));
        confirmButton.addActionListener(e -> confirmBooking());
        bottomPanel.add(confirmButton, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JLabel createColorBox(Color color) {
        JLabel label = new JLabel("     ");
        label.setOpaque(true);
        label.setBackground(color);
        label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        return label;
    }

    private void toggleSeat(int seatNum) {
        if (seatBooked[seatNum]) {
            seatBooked[seatNum] = false;
            seatButtons[seatNum].setBackground(Color.GREEN);
            totalPrice -= PRICE_PER_TICKET;
        } else {
            seatBooked[seatNum] = true;
            seatButtons[seatNum].setBackground(Color.RED);
            totalPrice += PRICE_PER_TICKET;
        }
        totalLabel.setText("Total: ₹" + totalPrice);
    }

    private void confirmBooking() {
        int bookedCount = 0;
        for (boolean booked : seatBooked) if (booked) bookedCount++;

        if (bookedCount == 0) {
            JOptionPane.showMessageDialog(this, "Please select at least one seat!");
            return;
        }

        String movie = (String) movieDropdown.getSelectedItem();
        JOptionPane.showMessageDialog(this,
                "🎟 Booking Confirmed!\n\nMovie: " + movie +
                        "\nSeats Booked: " + bookedCount +
                        "\nTotal Price: ₹" + totalPrice +
                        "\n\nEnjoy your show!",
                "Booking Successful", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MovieTicketBooking frame = new MovieTicketBooking();
            frame.setVisible(true);
        });
    }
}
