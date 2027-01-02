package com.mycompany.baggyoopproject.UI;

import com.mycompany.baggyoopproject.Database.LostBaggageReportDAO;
import com.mycompany.baggyoopproject.Models.LostBaggageReport;
import com.mycompany.baggyoopproject.Models.Passenger;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class PassengerReportsFrameC extends javax.swing.JFrame {

    private static final Color BACKGROUND = new Color(0, 34, 41);
    private static final Color CARD_BACKGROUND = new Color(0, 52, 61);
    private final Passenger passenger;

    public PassengerReportsFrameC(Passenger passenger) {
        this.passenger = passenger;
        initComponents();
        setMinimumSize(new java.awt.Dimension(650, 480));
        setSize(820, 640);
        loadReports();
        setLocationRelativeTo(null);
    }

    private void loadReports() {
        try {
            List<LostBaggageReport> reports = new LostBaggageReportDAO()
                    .findByPassengerID(passenger.getPassengerID());
            if (reports.isEmpty()) {
                JPanel emptyPanel = new JPanel(new java.awt.GridBagLayout());
                emptyPanel.setBackground(CARD_BACKGROUND);
                emptyPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(30, 20, 30, 20));
                JLabel emptyLabel = new JLabel("You have no lost baggage reports yet.");
                emptyLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 16));
                emptyLabel.setForeground(Color.WHITE);
                emptyPanel.add(emptyLabel);
                emptyPanel.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
                reportsPanel.add(emptyPanel);
            } else {
                for (LostBaggageReport report : reports) {
                    reportsPanel.add(createReportCard(report));
                    reportsPanel.add(javax.swing.Box.createVerticalStrut(12));
                }
            }
        } catch (java.sql.SQLException ex) {
            AlertFrame alert = new AlertFrame("Database error");
            alert.setLocationRelativeTo(this);
            alert.setVisible(true);
            dispose();
            return;
        }

        reportsPanel.revalidate();
        reportsPanel.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        contentPanel = new javax.swing.JPanel();
        headingLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel();
        reportsScrollPane = new javax.swing.JScrollPane();
        reportsPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("My Lost Baggage Reports");
        contentPanel.setBackground(new java.awt.Color(0, 34, 41));
        contentPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 22, 20, 22));
        headingLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        headingLabel.setForeground(new java.awt.Color(255, 255, 255));
        headingLabel.setText("Lost Baggage Reports");
        subtitleLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        subtitleLabel.setForeground(new java.awt.Color(190, 210, 213));
        subtitleLabel.setText("Review the status and details of your submitted reports.");
        reportsPanel.setBackground(new java.awt.Color(0, 34, 41));
        reportsPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(2, 2, 2, 2));
        reportsPanel.setLayout(new javax.swing.BoxLayout(reportsPanel, javax.swing.BoxLayout.Y_AXIS));
        reportsScrollPane.setBorder(null);
        reportsScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        reportsScrollPane.getViewport().setBackground(new java.awt.Color(0, 34, 41));
        reportsScrollPane.setViewportView(reportsPanel);

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(headingLabel)
                    .addComponent(subtitleLabel)
                    .addComponent(reportsScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 776, Short.MAX_VALUE))
                .addContainerGap())
        );
        contentPanelLayout.setVerticalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(headingLabel)
                .addGap(4, 4, 4)
                .addComponent(subtitleLabel)
                .addGap(16, 16, 16)
                .addComponent(reportsScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 526, Short.MAX_VALUE)
                .addContainerGap())
        );
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private JPanel createReportCard(LostBaggageReport report) {
        String officer = report.getOfficerID() == null
                ? "Unassigned"
                : report.getOfficerID() + " - "
                        + (report.getOfficerName() == null ? "Name unavailable" : report.getOfficerName());
        String resolved = report.getResolvedDate() == null ? "Pending" : report.getResolvedDate().toString();
        JPanel reportCard = new JPanel(new BorderLayout(0, 12));
        reportCard.setBackground(CARD_BACKGROUND);
        reportCard.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new Color(35, 91, 98)),
                javax.swing.BorderFactory.createEmptyBorder(15, 17, 15, 17)));
        reportCard.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
        reportCard.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 230));

        JPanel cardHeading = new JPanel(new BorderLayout(12, 0));
        cardHeading.setOpaque(false);
        JLabel baggageLabel = new JLabel("Baggage " + report.getTagNumber());
        baggageLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17));
        baggageLabel.setForeground(Color.WHITE);
        String status = report.getStatus() == null ? "Unknown" : report.getStatus();
        JLabel statusLabel = new JLabel(status);
        statusLabel.setOpaque(true);
        statusLabel.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
        statusLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        statusLabel.setForeground(Color.WHITE);
        statusLabel.setBackground("Resolved".equalsIgnoreCase(status) ? new Color(0, 135, 105) : new Color(168, 104, 25));
        cardHeading.add(baggageLabel, BorderLayout.WEST);
        cardHeading.add(statusLabel, BorderLayout.EAST);
        reportCard.add(cardHeading, BorderLayout.NORTH);

        JPanel details = new JPanel(new GridLayout(2, 2, 14, 8));
        details.setOpaque(false);
        details.add(createInfoLabel("Report ID", report.getReportID()));
        details.add(createInfoLabel("Reported", report.getReportDate() == null ? "Date unavailable" : report.getReportDate().toString()));
        details.add(createInfoLabel("Assigned officer", officer));
        details.add(createInfoLabel("Officer contact", report.getOfficerContactNumber()));
        details.add(createInfoLabel("Resolved", resolved));
        reportCard.add(details, BorderLayout.CENTER);

        JTextArea reason = new JTextArea("Reason: " + (report.getReason() == null ? "No reason provided" : report.getReason()));
        reason.setEditable(false);
        reason.setLineWrap(true);
        reason.setWrapStyleWord(true);
        reason.setRows(2);
        reason.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        reason.setForeground(new Color(215, 230, 232));
        reason.setBackground(CARD_BACKGROUND);
        reason.setBorder(javax.swing.BorderFactory.createEmptyBorder(2, 0, 0, 0));
        reportCard.add(reason, BorderLayout.SOUTH);
        return reportCard;
    }

    private JPanel createInfoLabel(String label, String value) {
        JPanel info = new JPanel(new GridLayout(2, 1, 0, 2));
        info.setOpaque(false);
        JLabel name = new JLabel(label.toUpperCase());
        name.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 10));
        name.setForeground(new Color(145, 181, 185));
        JLabel text = new JLabel(value == null ? "Unavailable" : value);
        text.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        text.setForeground(Color.WHITE);
        info.add(name);
        info.add(text);
        return info;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel contentPanel;
    private javax.swing.JLabel headingLabel;
    private javax.swing.JPanel reportsPanel;
    private javax.swing.JScrollPane reportsScrollPane;
    private javax.swing.JLabel subtitleLabel;
    // End of variables declaration//GEN-END:variables
}
