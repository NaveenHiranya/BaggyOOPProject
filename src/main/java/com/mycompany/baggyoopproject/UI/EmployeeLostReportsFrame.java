package com.mycompany.baggyoopproject.UI;

import com.mycompany.baggyoopproject.Database.LostBaggageReportDAO;
import com.mycompany.baggyoopproject.Models.LostBaggageReport;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

/** Displays and updates lost baggage reports for employee staff. */
public class EmployeeLostReportsFrame extends javax.swing.JFrame {

    private static final Color BACKGROUND = new Color(0, 34, 41);
    private static final Color CARD_BACKGROUND = new Color(0, 52, 61);

    public EmployeeLostReportsFrame() {
        initComponents();
        loadReports();
        setLocationRelativeTo(null);
    }

    private void loadReports() {
        reportsPanel.removeAll();
        try {
            List<LostBaggageReport> reports = new LostBaggageReportDAO().findAll();
            if (reports.isEmpty()) {
                JLabel empty = new JLabel("No lost baggage reports available.");
                empty.setForeground(Color.WHITE);
                empty.setFont(new Font("Segoe UI", Font.PLAIN, 16));
                empty.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
                reportsPanel.add(empty);
            } else {
                for (LostBaggageReport report : reports) {
                    reportsPanel.add(createReportCard(report));
                    reportsPanel.add(javax.swing.Box.createVerticalStrut(12));
                }
            }
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Could not load reports: " + ex.getMessage(),
                    "Database error", JOptionPane.ERROR_MESSAGE);
        }
        reportsPanel.revalidate();
        reportsPanel.repaint();
    }

    private JPanel createReportCard(LostBaggageReport report) {
        JPanel card = new JPanel(new BorderLayout(14, 10));
        card.setBackground(CARD_BACKGROUND);
        card.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new Color(35, 91, 98)),
                javax.swing.BorderFactory.createEmptyBorder(15, 17, 15, 17)));
        card.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 190));
        card.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

        JPanel details = new JPanel(new GridLayout(0, 2, 14, 8));
        details.setOpaque(false);
        JLabel heading = infoLabel("Report " + value(report.getReportID()), true);
        details.add(heading);
        details.add(infoLabel("Status: " + value(report.getStatus()), true));
        details.add(infoLabel("Baggage tag: " + value(report.getTagNumber()), false));
        details.add(infoLabel("Passenger ID: " + value(report.getPassengerID()), false));
        details.add(infoLabel("Contact number: " + value(report.getPassengerContactNumber()), false));
        details.add(infoLabel("Assigned officer: " + value(report.getOfficerID()), false));
        details.add(infoLabel("Reported: " + value(report.getReportDate()), false));
        details.add(infoLabel("Reason: " + value(report.getReason()), false));
        card.add(details, BorderLayout.CENTER);

        RoundedButton updateButton = new RoundedButton("Update Report");
        updateButton.setBackground(new Color(0, 184, 144));
        updateButton.setForeground(Color.WHITE);
        updateButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        updateButton.addActionListener(event -> updateReport(report));
        JPanel action = new JPanel(new BorderLayout());
        action.setOpaque(false);
        action.add(updateButton, BorderLayout.NORTH);
        card.add(action, BorderLayout.EAST);
        return card;
    }

    private JLabel infoLabel(String text, boolean bold) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Segoe UI", bold ? Font.BOLD : Font.PLAIN, bold ? 14 : 13));
        return label;
    }

    private String value(Object value) {
        return value == null || value.toString().isBlank() ? "Unavailable" : value.toString();
    }

    private void updateReport(LostBaggageReport report) {
        JTextField officerField = new JTextField(
                report.getOfficerID() == null ? "" : report.getOfficerID());
        JComboBox<String> statusBox = new JComboBox<>(new String[]{"Open", "In Progress", "Resolved"});
        statusBox.setSelectedItem(report.getStatus());
        JPanel form = new JPanel(new GridLayout(0, 2, 10, 12));
        form.add(new JLabel("Report ID:"));
        form.add(new JLabel(report.getReportID()));
        form.add(new JLabel("Passenger contact:"));
        form.add(new JLabel(value(report.getPassengerContactNumber())));
        form.add(new JLabel("Assign officer ID:"));
        form.add(officerField);
        form.add(new JLabel("Report status:"));
        form.add(statusBox);

        int choice = JOptionPane.showConfirmDialog(this, form, "Update Lost Baggage Report",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (choice != JOptionPane.OK_OPTION) {
            return;
        }
        String status = (String) statusBox.getSelectedItem();
        if ("Resolved".equals(status) && !"Resolved".equalsIgnoreCase(report.getStatus())
                && JOptionPane.showConfirmDialog(this, "Mark this report as resolved?",
                        "Confirm resolution", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            boolean updated = new LostBaggageReportDAO().updateReport(
                    report.getReportID(), officerField.getText().trim(), status);
            if (updated) {
                loadReports();
            } else {
                JOptionPane.showMessageDialog(this, "No report was updated.");
            }
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Update failed: " + ex.getMessage(),
                    "Database error", JOptionPane.ERROR_MESSAGE);
        }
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
        setTitle("Lost Baggage Reports");
        contentPanel.setBackground(BACKGROUND);
        contentPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 22, 20, 22));
        headingLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        headingLabel.setForeground(Color.WHITE);
        headingLabel.setText("Lost Baggage Reports");
        subtitleLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        subtitleLabel.setForeground(new java.awt.Color(190, 210, 213));
        subtitleLabel.setText("Review passenger contact details and update report status.");
        reportsPanel.setBackground(BACKGROUND);
        reportsPanel.setLayout(new javax.swing.BoxLayout(reportsPanel, javax.swing.BoxLayout.Y_AXIS));
        reportsScrollPane.setBorder(null);
        reportsScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        reportsScrollPane.getViewport().setBackground(BACKGROUND);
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
                    .addComponent(reportsScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE))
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
                .addComponent(reportsScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 560, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        setMinimumSize(new java.awt.Dimension(760, 500));
        setSize(980, 680);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel contentPanel;
    private javax.swing.JLabel headingLabel;
    private javax.swing.JPanel reportsPanel;
    private javax.swing.JScrollPane reportsScrollPane;
    private javax.swing.JLabel subtitleLabel;
    // End of variables declaration//GEN-END:variables
}
