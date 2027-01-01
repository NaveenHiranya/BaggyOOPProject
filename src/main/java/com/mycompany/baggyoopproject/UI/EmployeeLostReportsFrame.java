package com.mycompany.baggyoopproject.UI;

import com.mycompany.baggyoopproject.Database.LostBaggageReportDAO;
import com.mycompany.baggyoopproject.Models.Employee;
import com.mycompany.baggyoopproject.Models.LostBaggageReport;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

/** Displays and updates lost baggage reports for employee staff. */
public class EmployeeLostReportsFrame extends javax.swing.JFrame {

    private static final Color BACKGROUND = new Color(0, 34, 41);
    private static final Color CARD_BACKGROUND = new Color(0, 52, 61);
    private final Employee employee;
    private List<LostBaggageReport> allReports = List.of();
    private boolean showingAssignedOnly;

    public EmployeeLostReportsFrame(Employee employee) {
        this.employee = employee;
        initComponents();
        // Reports are created from database results, so this panel needs a runtime list layout.
        reportsPanel.setLayout(new javax.swing.BoxLayout(reportsPanel, javax.swing.BoxLayout.Y_AXIS));
        loadReports();
        setLocationRelativeTo(null);
    }

    private void loadReports() {
        try {
            allReports = new LostBaggageReportDAO().findAll();
            showFilteredReports();
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Could not load reports: " + ex.getMessage(),
                    "Database error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showFilteredReports() {
        reportsPanel.removeAll();
        List<LostBaggageReport> visibleReports = showingAssignedOnly
                ? allReports.stream()
                        .filter(report -> employee != null
                                && employee.getEmployeeID() != null
                                && employee.getEmployeeID().equals(report.getOfficerID()))
                        .toList()
                : allReports;
        filterButton.setText(showingAssignedOnly ? "Show All Reports" : "Show My Reports");
        if (visibleReports.isEmpty()) {
            String message = showingAssignedOnly
                    ? "No reports are assigned to you."
                    : "No lost baggage reports available.";
            JLabel empty = new JLabel(message);
            empty.setForeground(Color.WHITE);
            empty.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            empty.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
            reportsPanel.add(empty);
        } else {
            for (LostBaggageReport report : visibleReports) {
                reportsPanel.add(createReportCard(report));
                reportsPanel.add(javax.swing.Box.createVerticalStrut(12));
            }
        }
        reportsPanel.revalidate();
        reportsPanel.repaint();
    }

    private void filterButtonActionPerformed(java.awt.event.ActionEvent event) {
        showingAssignedOnly = !showingAssignedOnly;
        showFilteredReports();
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
        details.add(infoLabel("Officer contact: " + value(report.getOfficerContactNumber()), false));
        details.add(infoLabel("Reported: " + value(report.getReportDate()), false));
        details.add(infoLabel("Reason: " + value(report.getReason()), false));
        card.add(details, BorderLayout.CENTER);

        RoundedButton updateButton = new RoundedButton("Update Report");
        updateButton.setBackground(new Color(0, 184, 144));
        updateButton.setForeground(Color.WHITE);
        updateButton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        updateButton.addActionListener(event -> {
            EmployeeLostReportUpdateFrame frame = new EmployeeLostReportUpdateFrame(report, this::loadReports);
            frame.setLocationRelativeTo(this);
            frame.setVisible(true);
        });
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

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        contentPanel = new javax.swing.JPanel();
        headingLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel();
        filterButton = new RoundedButton("Show My Reports");
        reportsScrollPane = new javax.swing.JScrollPane();
        reportsPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Lost Baggage Reports");

        contentPanel.setBackground(new java.awt.Color(0, 34, 41));

        headingLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        headingLabel.setForeground(new java.awt.Color(255, 255, 255));
        headingLabel.setText("Lost Baggage Reports");

        subtitleLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        subtitleLabel.setForeground(new java.awt.Color(190, 210, 213));
        subtitleLabel.setText("Review passenger contact details and update report status.");

        filterButton.setBackground(new java.awt.Color(0, 184, 144));
        filterButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        filterButton.setForeground(new java.awt.Color(255, 255, 255));
        filterButton.setText("Show My Reports");
        filterButton.addActionListener(this::filterButtonActionPerformed);

        reportsPanel.setBackground(new java.awt.Color(0, 34, 41));

        javax.swing.GroupLayout reportsPanelLayout = new javax.swing.GroupLayout(reportsPanel);
        reportsPanel.setLayout(reportsPanelLayout);
        reportsPanelLayout.setHorizontalGroup(
            reportsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 900, Short.MAX_VALUE)
        );
        reportsPanelLayout.setVerticalGroup(
            reportsPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 500, Short.MAX_VALUE)
        );

        reportsScrollPane.setViewportView(reportsPanel);

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(headingLabel)
                    .addGroup(contentPanelLayout.createSequentialGroup()
                        .addComponent(subtitleLabel)
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(filterButton))
                    .addComponent(reportsScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE))
                .addContainerGap())
        );
        contentPanelLayout.setVerticalGroup(
            contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(headingLabel)
                .addGap(4, 4, 4)
                .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(subtitleLabel)
                    .addComponent(filterButton, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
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

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel contentPanel;
    private javax.swing.JButton filterButton;
    private javax.swing.JLabel headingLabel;
    private javax.swing.JPanel reportsPanel;
    private javax.swing.JScrollPane reportsScrollPane;
    private javax.swing.JLabel subtitleLabel;
    // End of variables declaration//GEN-END:variables
}
