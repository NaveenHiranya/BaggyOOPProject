package com.mycompany.baggyoopproject.UI;
//remake this UI
import com.mycompany.baggyoopproject.Database.BaggageDAO;
import com.mycompany.baggyoopproject.Database.TrackingRecordDAO;
import com.mycompany.baggyoopproject.Models.Baggage;
import com.mycompany.baggyoopproject.Models.Passenger;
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
    private final Passenger passenger;
    public PassengerBaggageListFrame(Passenger passenger) {
        this.passenger = passenger;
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

        heading.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        heading.setForeground(java.awt.Color.WHITE);
        heading.setText("All Baggage");

        cardsPanel.setBackground(new java.awt.Color(0, 34, 41));
        cardsPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 12, 12));
        cardsScrollPane.setBorder(null);
        cardsScrollPane.getViewport().setBackground(new java.awt.Color(0, 34, 41));
        cardsScrollPane.setViewportView(cardsPanel);

        detailsPanel.setBackground(new java.awt.Color(0, 34, 41));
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

        actionBar.setBackground(new java.awt.Color(0, 34, 41));
        actionBar.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 4));
        javax.swing.GroupLayout detailsPanelLayout = new javax.swing.GroupLayout(detailsPanel);
        detailsPanel.setLayout(detailsPanelLayout);
        detailsPanelLayout.setHorizontalGroup(detailsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(detailsScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 850, Short.MAX_VALUE)
                .addComponent(actionBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        detailsPanelLayout.setVerticalGroup(detailsPanelLayout.createSequentialGroup()
                .addComponent(detailsScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(actionBar, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE));

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(contentPanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(heading)
                                .addComponent(cardsScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 850, Short.MAX_VALUE)
                                .addComponent(detailsPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap()));
        contentPanelLayout.setVerticalGroup(contentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(heading)
                .addGap(12, 12, 12)
                .addComponent(cardsScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 350, Short.MAX_VALUE)
                .addGap(12, 12, 12)
                .addComponent(detailsPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        pack();
        setSize(900, 700);
    }// </editor-fold>//GEN-END:initComponents

    private void loadBaggage() {
        try {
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
            showError("Database error");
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
            showError("Database error");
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
                AlertFrame alert = new AlertFrame("Baggage removed");
                alert.setLocationRelativeTo(this);
                alert.setVisible(true);
                cardsPanel.remove(card);
                cardsPanel.revalidate();
                cardsPanel.repaint();
                detailsArea.setText("");
                actionBar.removeAll();
                actionBar.revalidate();
                actionBar.repaint();
            }
        } catch (java.sql.SQLException ex) {
            showError("Database error");
        }
    }

    private String display(String value) {
        return value == null || value.isBlank() ? "Not provided" : value;
    }

    private void showError(String message) {
        AlertFrame alert = new AlertFrame(message);
        alert.setLocationRelativeTo(this);
        alert.setVisible(true);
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
