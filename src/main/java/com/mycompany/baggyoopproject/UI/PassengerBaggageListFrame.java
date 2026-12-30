package com.mycompany.baggyoopproject.UI;
//remake this UI
import com.mycompany.baggyoopproject.Database.BaggageDAO;
import com.mycompany.baggyoopproject.Database.PassengerDAO;
import com.mycompany.baggyoopproject.Database.TrackingRecordDAO;
import com.mycompany.baggyoopproject.Models.Baggage;
import com.mycompany.baggyoopproject.Models.Passenger;
import com.mycompany.baggyoopproject.Models.Person;
import com.mycompany.baggyoopproject.Models.TrackingRecord;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.util.List;
import javax.swing.JOptionPane;

/** A separate window showing all baggage registered by a passenger. */
public class PassengerBaggageListFrame extends javax.swing.JFrame {

    private static final Color BACKGROUND = new Color(0, 34, 41);
    private final Person person;
    public PassengerBaggageListFrame(Person person) {
        this.person = person;
        initComponents();
        loadBaggage();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        contentPanel = new javax.swing.JPanel();
        heading = new javax.swing.JLabel();
        cardsScrollPane = new javax.swing.JScrollPane();
        cardsPanel = new javax.swing.JPanel();
        detailsPanel = new javax.swing.JPanel();
        detailsScrollPane = new javax.swing.JScrollPane();
        detailsArea = new javax.swing.JTextArea();
        actionBar = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("All Baggage");

        contentPanel.setBackground(new java.awt.Color(0, 34, 41));
        contentPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));
        contentPanel.setLayout(new java.awt.BorderLayout(12, 12));

        heading.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        heading.setForeground(java.awt.Color.WHITE);
        heading.setText("All Baggage");
        contentPanel.add(heading, java.awt.BorderLayout.NORTH);

        cardsPanel.setBackground(new java.awt.Color(0, 34, 41));
        cardsPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 12, 12));
        cardsScrollPane.setBorder(null);
        cardsScrollPane.getViewport().setBackground(new java.awt.Color(0, 34, 41));
        cardsScrollPane.setViewportView(cardsPanel);
        contentPanel.add(cardsScrollPane, java.awt.BorderLayout.CENTER);

        detailsPanel.setBackground(new java.awt.Color(0, 34, 41));
        detailsPanel.setLayout(new java.awt.BorderLayout(8, 8));
        detailsArea.setEditable(false);
        detailsArea.setBackground(new java.awt.Color(0, 34, 41));
        detailsArea.setColumns(40);
        detailsArea.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        detailsArea.setForeground(java.awt.Color.WHITE);
        detailsArea.setLineWrap(true);
        detailsArea.setRows(6);
        detailsArea.setText("Choose Track or View on a baggage card to see its details.");
        detailsArea.setWrapStyleWord(true);
        detailsScrollPane.setViewportView(detailsArea);
        detailsPanel.add(detailsScrollPane, java.awt.BorderLayout.CENTER);

        actionBar.setBackground(new java.awt.Color(0, 34, 41));
        actionBar.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 4));
        detailsPanel.add(actionBar, java.awt.BorderLayout.SOUTH);
        contentPanel.add(detailsPanel, java.awt.BorderLayout.SOUTH);

        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(contentPanel, java.awt.BorderLayout.CENTER);
        pack();
        setSize(900, 700);
    }// </editor-fold>//GEN-END:initComponents

    private void loadBaggage() {
        try {
            Passenger passenger = new PassengerDAO().findByPersonID(person.getPersonID());
            if (passenger == null) {
                showError("Passenger profile not found.");
                return;
            }

            List<Baggage> bags = new BaggageDAO().findAllByPassengerID(passenger.getPassengerID());
            if (bags.isEmpty()) {
                javax.swing.JLabel emptyLabel = new javax.swing.JLabel("No baggage has been registered yet.");
                emptyLabel.setForeground(Color.WHITE);
                cardsPanel.add(emptyLabel);
                return;
            }

            for (Baggage bag : bags) {
                PassengerDashboardButtonCard[] holder = new PassengerDashboardButtonCard[1];
                holder[0] = new PassengerDashboardButtonCard(
                        "Track", "View", bag.getTagNumber(),
                        () -> showTrackingHistory(bag),
                        () -> showBaggageDetails(bag, holder[0])
                );
                holder[0].setPreferredSize(new Dimension(251, 292));
                cardsPanel.add(holder[0]);
            }
        } catch (java.sql.SQLException ex) {
            showError("Could not load baggage: " + ex.getMessage());
        }
    }

    private void showTrackingHistory(Baggage bag) {
        actionBar.removeAll();
        actionBar.revalidate();
        actionBar.repaint();
        try {
            List<TrackingRecord> records = new TrackingRecordDAO().findByBaggageTag(bag.getTagNumber());
            StringBuilder history = new StringBuilder("TRACKING HISTORY\nBaggage tag: ")
                    .append(bag.getTagNumber()).append("\n\n");
            if (records.isEmpty()) {
                history.append("No tracking updates have been recorded yet.");
            } else {
                int number = 1;
                for (TrackingRecord record : records) {
                    history.append("UPDATE ").append(number++).append("\n")
                            .append("  Date and time: ").append(display(record.getTimestamp())).append("\n")
                            .append("  Status:         ").append(display(record.getStatus())).append("\n")
                            .append("  Location:       ").append(display(record.getLocationName())).append("\n")
                            .append("  Flight:         ").append(display(record.getFlightNumber())).append("\n")
                            .append("  Remarks:        ").append(display(record.getRemarks())).append("\n\n");
                }
            }
            detailsArea.setText(history.toString());
        } catch (java.sql.SQLException ex) {
            showError("Could not load tracking history: " + ex.getMessage());
        }
    }

    private void showBaggageDetails(Baggage bag, Component card) {
        detailsArea.setText("Tag: " + bag.getTagNumber() + System.lineSeparator()
                + "Passenger ID: " + bag.getPassengerID() + System.lineSeparator()
                + "Weight: " + bag.getWeight() + " kg" + System.lineSeparator()
                + "Status: " + bag.getStatus() + System.lineSeparator()
                + "Location: " + bag.getLocationCode());

        actionBar.removeAll();
        javax.swing.JButton removeButton = new RoundedButton("Remove");
        removeButton.setBackground(new Color(0, 184, 144));
        removeButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        removeButton.setForeground(Color.WHITE);
        removeButton.addActionListener(event -> removeBaggage(bag, card));
        actionBar.add(removeButton);
        actionBar.revalidate();
        actionBar.repaint();
    }

    private void removeBaggage(Baggage bag, Component card) {
        int answer = JOptionPane.showConfirmDialog(this,
                "Remove baggage " + bag.getTagNumber() + "?", "Confirm removal",
                JOptionPane.YES_NO_OPTION);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            if (new BaggageDAO().deleteBaggage(bag.getTagNumber())) {
                cardsPanel.remove(card);
                cardsPanel.revalidate();
                cardsPanel.repaint();
                detailsArea.setText("");
                actionBar.removeAll();
                actionBar.revalidate();
                actionBar.repaint();
                JOptionPane.showMessageDialog(this, "Baggage removed.");
            }
        } catch (java.sql.SQLException ex) {
            showError("Could not remove baggage: " + ex.getMessage());
        }
    }

    private String display(String value) {
        return value == null || value.isBlank() ? "Not provided" : value;
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Baggage error", JOptionPane.ERROR_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel actionBar;
    private javax.swing.JPanel cardsPanel;
    private javax.swing.JScrollPane cardsScrollPane;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JTextArea detailsArea;
    private javax.swing.JScrollPane detailsScrollPane;
    private javax.swing.JPanel detailsPanel;
    private javax.swing.JLabel heading;
    // End of variables declaration//GEN-END:variables
}
