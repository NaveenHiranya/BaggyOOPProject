package com.mycompany.baggyoopproject.UI;

import com.mycompany.baggyoopproject.Models.Person;
import com.mycompany.baggyoopproject.Models.Employee;
import com.mycompany.baggyoopproject.Models.Baggage;
import com.mycompany.baggyoopproject.Database.BaggageDAO;
import com.mycompany.baggyoopproject.Models.TrackingRecord;
import com.mycompany.baggyoopproject.Database.TrackingRecordDAO;
import com.mycompany.baggyoopproject.Database.LostBaggageReportDAO;
import com.mycompany.baggyoopproject.Models.LostBaggageReport;
import com.mycompany.baggyoopproject.Database.DatabaseConnection;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

/**
 *
 * @author navee
 */

    public class EmployeeDashboard extends javax.swing.JFrame {

        private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EmployeeDashboard.class.getName());

        private final Person currentPerson;
        private final Employee currentEmployee;

        public EmployeeDashboard(Person person, Employee employee) {
            initComponents();
            this.currentPerson = person;
            this.currentEmployee = employee;
            loadHeader();
            LoadBody(person, employee);

        }

        private void loadHeader() {
            header.setLayout(new java.awt.BorderLayout());
            header.removeAll();
            header.add(new HeaderPannel("Hi " + currentPerson.getFirstName() + "!"), java.awt.BorderLayout.CENTER);
            header.revalidate();
            header.repaint();
        }

        //Administrator 
        public void openLostReportsFrame() {

            javax.swing.JFrame frame
                    = new javax.swing.JFrame("Lost Baggage Report Management");

            frame.setDefaultCloseOperation(
                    javax.swing.JFrame.DISPOSE_ON_CLOSE
            );

            frame.setSize(1050, 650);
            frame.setLocationRelativeTo(this);

            javax.swing.JPanel mainPanel = new javax.swing.JPanel(
                    new java.awt.BorderLayout(10, 10)
            );

            mainPanel.setBorder(
                    javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20)
            );

            // Header
            javax.swing.JLabel heading = new javax.swing.JLabel(
                    "Lost Baggage Reports"
            );

            heading.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 24));

            javax.swing.JLabel subtitle = new javax.swing.JLabel(
                    "Manage reports, assign officers and update investigation status."
            );

            subtitle.setForeground(java.awt.Color.GRAY);

            javax.swing.JPanel header = new javax.swing.JPanel(
                    new java.awt.GridLayout(2, 1, 0, 5)
            );

            header.add(heading);
            header.add(subtitle);

            mainPanel.add(header, java.awt.BorderLayout.NORTH);

            // Report container
            javax.swing.JPanel rows = new javax.swing.JPanel();

            rows.setLayout(new javax.swing.BoxLayout(
                    rows, javax.swing.BoxLayout.Y_AXIS
            ));

            rows.setBackground(new java.awt.Color(245, 247, 250));

            try {

                java.util.List<LostBaggageReport> reports
                        = new LostBaggageReportDAO().findAll();

                if (reports.isEmpty()) {

                    javax.swing.JLabel emptyLabel = new javax.swing.JLabel(
                            "No lost baggage reports available."
                    );

                    emptyLabel.setFont(
                            new java.awt.Font("Arial", java.awt.Font.PLAIN, 16)
                    );

                    rows.add(emptyLabel);

                }

                for (LostBaggageReport report : reports) {

                    javax.swing.JPanel card = new javax.swing.JPanel(
                            new java.awt.BorderLayout(15, 10)
                    );

                    card.setBackground(java.awt.Color.WHITE);

                    card.setBorder(
                            javax.swing.BorderFactory.createCompoundBorder(
                                    javax.swing.BorderFactory.createLineBorder(
                                            new java.awt.Color(220, 225, 230)
                                    ),
                                    javax.swing.BorderFactory.createEmptyBorder(
                                            15, 15, 15, 15
                                    )
                            )
                    );

                    card.setMaximumSize(
                            new java.awt.Dimension(Integer.MAX_VALUE, 140)
                    );

                    // Report information
                    javax.swing.JPanel details = new javax.swing.JPanel(
                            new java.awt.GridLayout(0, 1, 0, 6)
                    );

                    details.setOpaque(false);

                    javax.swing.JLabel reportID = new javax.swing.JLabel(
                            "Report ID: " + report.getReportID()
                    );

                    reportID.setFont(
                            new java.awt.Font("Arial", java.awt.Font.BOLD, 16)
                    );

                    javax.swing.JLabel tag = new javax.swing.JLabel(
                            "Baggage Tag: " + report.getTagNumber()
                    );

                    javax.swing.JLabel reason = new javax.swing.JLabel(
                            "Reason: " + report.getReason()
                    );

                    String officer = report.getOfficerID() == null
                            || report.getOfficerID().trim().isEmpty()
                            ? "Unassigned" : report.getOfficerID();

                    javax.swing.JLabel officerLabel = new javax.swing.JLabel(
                            "Assigned Officer: " + officer
                    );

                    javax.swing.JLabel status = new javax.swing.JLabel(
                            "Status: " + report.getStatus()
                    );

                    status.setFont(
                            new java.awt.Font("Arial", java.awt.Font.BOLD, 13)
                    );

                    // Status colours
                    switch (report.getStatus()) {

                        case "Open":
                            status.setForeground(new java.awt.Color(220, 120, 0));
                            break;

                        case "In Progress":
                            status.setForeground(new java.awt.Color(40, 110, 200));
                            break;

                        case "Resolved":
                            status.setForeground(new java.awt.Color(30, 150, 80));
                            break;

                        default:
                            status.setForeground(java.awt.Color.GRAY);
                    }

                    details.add(reportID);
                    details.add(tag);
                    details.add(reason);
                    details.add(officerLabel);
                    details.add(status);

                    card.add(details, java.awt.BorderLayout.CENTER);

                    // Update button
                    javax.swing.JButton updateButton
                            = new javax.swing.JButton("Update Report");

                    updateButton.setFocusPainted(false);

                    updateButton.addActionListener(event -> {

                        javax.swing.JTextField officerField
                                = new javax.swing.JTextField(
                                        report.getOfficerID() == null
                                        ? "" : report.getOfficerID()
                                );

                        javax.swing.JComboBox<String> statusBox
                                = new javax.swing.JComboBox<>(
                                        new String[]{
                                            "Open",
                                            "In Progress",
                                            "Resolved"
                                        }
                                );

                        statusBox.setSelectedItem(report.getStatus());

                        javax.swing.JPanel form = new javax.swing.JPanel(
                                new java.awt.GridLayout(0, 2, 10, 12)
                        );

                        form.setBorder(
                                javax.swing.BorderFactory.createEmptyBorder(
                                        10, 10, 10, 10
                                )
                        );

                        form.add(new javax.swing.JLabel("Report ID:"));
                        form.add(new javax.swing.JLabel(report.getReportID()));

                        form.add(new javax.swing.JLabel("Baggage Tag:"));
                        form.add(new javax.swing.JLabel(report.getTagNumber()));

                        form.add(new javax.swing.JLabel("Assign Officer ID:"));
                        form.add(officerField);

                        form.add(new javax.swing.JLabel("Report Status:"));
                        form.add(statusBox);

                        int choice = javax.swing.JOptionPane.showConfirmDialog(
                                frame,
                                form,
                                "Update Lost Baggage Report",
                                javax.swing.JOptionPane.OK_CANCEL_OPTION,
                                javax.swing.JOptionPane.PLAIN_MESSAGE
                        );

                        if (choice == javax.swing.JOptionPane.OK_OPTION) {

                            String newOfficer = officerField.getText().trim();

                            String newStatus
                                    = (String) statusBox.getSelectedItem();

                            if (newStatus == null || newStatus.trim().isEmpty()) {
                                javax.swing.JOptionPane.showMessageDialog(
                                        frame,
                                        "Please select a valid status."
                                );
                                return;
                            }

                            // Confirm resolution
                            if ("Resolved".equals(newStatus)
                                    && !"Resolved".equals(report.getStatus())) {

                                int confirm = javax.swing.JOptionPane.showConfirmDialog(
                                        frame,
                                        "Are you sure you want to mark this report as Resolved?",
                                        "Confirm Resolution",
                                        javax.swing.JOptionPane.YES_NO_OPTION
                                );

                                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                                    return;
                                }
                            }

                            try {

                                boolean updated
                                        = new LostBaggageReportDAO().updateReport(
                                                report.getReportID(),
                                                newOfficer,
                                                newStatus
                                        );

                                if (updated) {

                                    javax.swing.JOptionPane.showMessageDialog(
                                            frame,
                                            "Report updated successfully!"
                                    );

                                    frame.dispose();
                                    openLostReportsFrame();

                                } else {

                                    javax.swing.JOptionPane.showMessageDialog(
                                            frame,
                                            "No report was updated. Please check the report ID."
                                    );
                                }

                            } catch (java.sql.SQLException ex) {

                                javax.swing.JOptionPane.showMessageDialog(
                                        frame,
                                        "Update failed: " + ex.getMessage(),
                                        "Database Error",
                                        javax.swing.JOptionPane.ERROR_MESSAGE
                                );
                            }
                        }
                    });

                    javax.swing.JPanel buttonPanel = new javax.swing.JPanel(
                            new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT)
                    );

                    buttonPanel.setOpaque(false);
                    buttonPanel.add(updateButton);

                    card.add(buttonPanel, java.awt.BorderLayout.EAST);

                    rows.add(card);

                    rows.add(javax.swing.Box.createVerticalStrut(12));
                }

                javax.swing.JScrollPane scrollPane
                        = new javax.swing.JScrollPane(rows);

                scrollPane.setBorder(null);

                mainPanel.add(scrollPane, java.awt.BorderLayout.CENTER);

                frame.add(mainPanel);
                frame.setVisible(true);

            } catch (java.sql.SQLException ex) {

                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Could not load reports: " + ex.getMessage(),
                        "Database Error",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );
            }

    }

    public void ViewReports() {
        openLostReportsFrame();
    }

    private void ManageBaggage() {

        JFrame frame = new JFrame("Manage Baggages");

        frame.setSize(1100, 600);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Manage Registered Baggages");
        title.setFont(new Font("Arial", Font.BOLD, 24));

        mainPanel.add(title, BorderLayout.NORTH);

        // Table columns
        String[] columns = {
            "Tag Number",
            "Passenger ID",
            "Weight",
            "Status",
            "Location",
            "Registered At"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(35);

        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Remove button
        JButton removeButton = new JButton("Remove Selected Baggage");

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(removeButton);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        // Load baggage records from database
        try (
                Connection connection = DatabaseConnection.getConnection(); PreparedStatement pst = connection.prepareStatement(
                "SELECT tagNumber, passengerID, weight, status, "
                + "currentLocationID, registeredAt "
                + "FROM Baggage ORDER BY registeredAt DESC"
        ); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                model.addRow(new Object[]{
                    rs.getString("tagNumber"),
                    rs.getString("passengerID"),
                    rs.getBigDecimal("weight"),
                    rs.getString("status"),
                    rs.getString("currentLocationID"),
                    rs.getTimestamp("registeredAt")
                });
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    frame,
                    "Error loading baggage records: " + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }

        // Remove selected baggage
        removeButton.addActionListener(e -> {

            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        frame,
                        "Please select a baggage record."
                );

                return;
            }

            int modelRow = table.convertRowIndexToModel(selectedRow);

            String tagNumber = model.getValueAt(modelRow, 0).toString();

            int confirm = JOptionPane.showConfirmDialog(
                    frame,
                    "Are you sure you want to remove baggage " + tagNumber + "?\n"
                    + "Related tracking records, flight records and lost baggage reports "
                    + "will also be deleted.",
                    "Confirm Removal",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {

                try {

                    // Delete baggage using BaggageDAO
                    BaggageDAO baggageDAO = new BaggageDAO();

                    baggageDAO.deleteBaggage(tagNumber);

                    // Remove row from JTable only after successful database deletion
                    model.removeRow(modelRow);

                    JOptionPane.showMessageDialog(
                            frame,
                            "Baggage " + tagNumber + " successfully removed."
                    );

                } catch (SQLException ex) {

                    JOptionPane.showMessageDialog(
                            frame,
                            "Unable to remove baggage: " + ex.getMessage(),
                            "Database Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    //checking staff activities
    public void RegisterBaggageFrame() {
        BaggageRegisterForm RegisterForm = new BaggageRegisterForm();
        RegisterForm.setLocationRelativeTo(this); // center it relative to current frame
        RegisterForm.setVisible(true);
    }

    //Baggage Handler activities
    public void UpdateBaggageFrame() {
        UpdateBaggageForm UpdateForm = new UpdateBaggageForm(currentPerson);
        UpdateForm.setLocationRelativeTo(this); // center it relative to current frame
        UpdateForm.setVisible(true);
    }

    //customer service
    private void openBaggageLookupFrame() {
        javax.swing.JFrame frame = new javax.swing.JFrame("Baggage Lookup");
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(980, 680);

        java.awt.Color mainBackground = new java.awt.Color(0, 34, 41);
        java.awt.Color cardBackground = new java.awt.Color(29, 60, 63);
        java.awt.Color accent = new java.awt.Color(0, 255, 228);

        javax.swing.JPanel content = new javax.swing.JPanel(new java.awt.BorderLayout(0, 20));
        content.setBackground(mainBackground);
        content.setBorder(javax.swing.BorderFactory.createEmptyBorder(26, 30, 30, 30));

        javax.swing.JTextField tagField = new javax.swing.JTextField(20);
        tagField.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 15));
        tagField.setBackground(java.awt.Color.WHITE);
        tagField.setForeground(mainBackground);
        tagField.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(190, 210, 210)),
                javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));
        javax.swing.JButton searchButton = new RoundedButton("Search baggage");
        searchButton.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        searchButton.setBackground(accent);
        searchButton.setForeground(mainBackground);
        searchButton.setFocusPainted(false);
        javax.swing.JPanel searchPanel = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 12, 0));
        searchPanel.setBackground(cardBackground);
        searchPanel.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(49, 86, 88)),
                javax.swing.BorderFactory.createEmptyBorder(16, 18, 16, 18)
        ));
        javax.swing.JLabel tagLabel = new javax.swing.JLabel("Tag:");
        tagLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        tagLabel.setForeground(java.awt.Color.WHITE);
        searchPanel.add(tagLabel);
        searchPanel.add(tagField);
        searchPanel.add(searchButton);

        RoundedTextArea baggageArea = new RoundedTextArea();
        baggageArea.setEditable(false);
        baggageArea.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        baggageArea.setBackground(cardBackground);
        baggageArea.setForeground(java.awt.Color.WHITE);
        baggageArea.setText("Enter a baggage tag number above to view its details.");

        RoundedTextArea trackingArea = new RoundedTextArea();
        trackingArea.setEditable(false);
        trackingArea.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        trackingArea.setBackground(cardBackground);
        trackingArea.setForeground(java.awt.Color.WHITE);
        trackingArea.setText("Tracking history will appear here after a search.");

        javax.swing.JPanel baggagePanel = createTrackingSection(
                "Baggage details", baggageArea, cardBackground
        );
        javax.swing.JPanel trackingPanel = createTrackingSection(
                "Tracking history", trackingArea, cardBackground
        );

        javax.swing.JPanel resultPanel = new javax.swing.JPanel(new java.awt.GridLayout(1, 2, 18, 0));
        resultPanel.setOpaque(false);
        resultPanel.add(baggagePanel);
        resultPanel.add(trackingPanel);

        javax.swing.JPanel center = new javax.swing.JPanel(new java.awt.BorderLayout(0, 18));
        center.setOpaque(false);
        center.add(searchPanel, java.awt.BorderLayout.NORTH);
        center.add(resultPanel, java.awt.BorderLayout.CENTER);
        content.add(center, java.awt.BorderLayout.CENTER);

        searchButton.addActionListener(event -> {
            String tagNumber = tagField.getText().trim();

            if (tagNumber.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(frame, "Enter a baggage tag number.");
                tagField.requestFocusInWindow();
                return;
            }

            try {
                Baggage baggage = new BaggageDAO().findByTagNumber(tagNumber);

                if (baggage == null) {
                    baggageArea.setText("No baggage found.");
                    trackingArea.setText("");
                    return;
                }

                baggageArea.setText(
                        "Tag: " + baggage.getTagNumber() + "\n"
                        + "Passenger ID: " + baggage.getPassengerID() + "\n"
                        + "Weight: " + baggage.getWeight() + " kg\n"
                        + "Status: " + baggage.getStatus() + "\n"
                        + "Location: " + baggage.getLocationCode()
                );

                java.util.List<TrackingRecord> records
                        = new TrackingRecordDAO().findByBaggageTag(tagNumber);

                trackingArea.setText("");

                if (records.isEmpty()) {
                    trackingArea.setText("No tracking records found.");
                } else {
                    int eventNumber = 1;
                    for (TrackingRecord record : records) {
                        trackingArea.append(
                                String.format("UPDATE %02d%n", eventNumber++)
                                + "Time: " + displayValue(record.getTimestamp()) + "\n"
                                + "Status: " + displayValue(record.getStatus()) + "\n"
                                + "Location: " + displayValue(record.getLocationName()) + "\n"
                                + "Flight: " + getFlightDisplayName(record) + "\n"
                                + "Updated by contact: " + displayValue(record.getUpdaterContact()) + "\n"
                                + "Remarks: " + displayValue(record.getRemarks()) + "\n\n"
                        );
                    }
                }

            } catch (java.sql.SQLException ex) {
                javax.swing.JOptionPane.showMessageDialog(
                        frame,
                        "Database error: " + ex.getMessage(),
                        "Search error",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );
            }
        });

        frame.setContentPane(content);
        frame.setLocationRelativeTo(this);
        frame.setVisible(true);
    }

    private String displayValue(String value) {
        return value == null || value.isBlank() ? "—" : value;
    }

    private String getFlightDisplayName(TrackingRecord record) {
        String airlineName = record.getAirlineName();
        String flightNumber = record.getFlightNumber();

        if (airlineName == null || airlineName.isBlank()) {
            return displayValue(flightNumber);
        }
        if (flightNumber == null || flightNumber.isBlank()) {
            return airlineName;
        }
        return airlineName + " " + flightNumber;
    }

    private javax.swing.JPanel createTrackingSection(
            String heading, RoundedTextArea textArea, java.awt.Color cardBackground
    ) {
        javax.swing.JPanel section = new javax.swing.JPanel(new java.awt.BorderLayout(0, 12));
        section.setBackground(cardBackground);
        section.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(49, 86, 88)),
                javax.swing.BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));
        javax.swing.JLabel label = new javax.swing.JLabel(heading);
        label.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17));
        label.setForeground(java.awt.Color.WHITE);
        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(textArea);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(javax.swing.BorderFactory.createEmptyBorder());
        section.add(label, java.awt.BorderLayout.NORTH);
        section.add(scrollPane, java.awt.BorderLayout.CENTER);
        return section;
    }

    public void TrackBaggage() {
        openBaggageLookupFrame();
    }

    private void LoadBody(Person person, Employee employee) {
        RoleName.setText(employee.getRoleName());
        if (("Checking Staff").equals(employee.getRoleName())) {

            Body.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 10));
            Body.removeAll();

            DashboardButtonCard card
                    = new DashboardButtonCard("Register Baggage", this::RegisterBaggageFrame);

            card.setPreferredSize(new java.awt.Dimension(251, 292));
            DashboardButtonCard card2
                    = new DashboardButtonCard("Update Baggage", this::UpdateBaggageFrame);

            card2.setPreferredSize(new java.awt.Dimension(251, 292));

            DashboardButtonCard card3
                    = new DashboardButtonCard("View Reports", this::ViewReports);

            card3.setPreferredSize(new java.awt.Dimension(251, 292));
            Body.add(card3);
            Body.add(card);
            Body.add(card2);
            Body.revalidate();
            Body.repaint();

        } else if (("Baggage Handler").equals(employee.getRoleName())) {

            Body.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 10));
            Body.removeAll();

            DashboardButtonCard card
                    = new DashboardButtonCard("Update Baggage", this::UpdateBaggageFrame);

            card.setPreferredSize(new java.awt.Dimension(251, 292));
            Body.add(card);

            DashboardButtonCard reportsCard
                    = new DashboardButtonCard("View Reports", this::ViewReports);
            reportsCard.setPreferredSize(new java.awt.Dimension(251, 292));
            Body.add(reportsCard);

            Body.revalidate();
            Body.repaint();
        } else if (("Customer Service").equals(employee.getRoleName())) {
            Body.removeAll();
            Body.setBackground(new java.awt.Color(0, 34, 41));
            Body.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 10));
            DashboardButtonCard card
                    = new DashboardButtonCard("Track Baggage", this::TrackBaggage);
            card.setPreferredSize(new java.awt.Dimension(251, 292));
            Body.add(card);
            DashboardButtonCard reportsCard
                    = new DashboardButtonCard("View Reports", this::ViewReports);
            reportsCard.setPreferredSize(new java.awt.Dimension(251, 292));
            Body.add(reportsCard);
            Body.revalidate();
            Body.repaint();
        } else if (("Administrator").equals(employee.getRoleName())) {
            Body.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 10));
            Body.removeAll();

            DashboardButtonCard card
                    = new DashboardButtonCard("View Reports", this::ViewReports);

            card.setPreferredSize(new java.awt.Dimension(251, 292));
            Body.add(card);

            DashboardButtonCard card2
                    = new DashboardButtonCard("Manage Baggages", this::ManageBaggage);

            card2.setPreferredSize(new java.awt.Dimension(251, 292));Body.add(card2);

            Body.revalidate();
            Body.repaint();

        } else {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Something went wrong"
            );
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        header = new javax.swing.JPanel();
        Body = new javax.swing.JPanel();
        RoleName = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 34, 41));

        header.setBackground(new java.awt.Color(0, 110, 120));

        javax.swing.GroupLayout headerLayout = new javax.swing.GroupLayout(header);
        header.setLayout(headerLayout);
        headerLayout.setHorizontalGroup(
            headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        headerLayout.setVerticalGroup(
            headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 62, Short.MAX_VALUE)
        );

        Body.setBackground(new java.awt.Color(0, 34, 41));

        javax.swing.GroupLayout BodyLayout = new javax.swing.GroupLayout(Body);
        Body.setLayout(BodyLayout);
        BodyLayout.setHorizontalGroup(
            BodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1135, Short.MAX_VALUE)
        );
        BodyLayout.setVerticalGroup(
            BodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 342, Short.MAX_VALUE)
        );

        RoleName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        RoleName.setForeground(new java.awt.Color(255, 255, 255));
        RoleName.setText("Role Name");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(header, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(Body, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(RoleName, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(RoleName)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Body, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(205, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        /* Create and display the form */
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Body;
    private javax.swing.JLabel RoleName;
    private javax.swing.JPanel header;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
