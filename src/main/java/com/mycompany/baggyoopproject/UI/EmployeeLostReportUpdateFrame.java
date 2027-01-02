package com.mycompany.baggyoopproject.UI;

import com.mycompany.baggyoopproject.Database.EmployeeDAO;
import com.mycompany.baggyoopproject.Database.LostBaggageReportDAO;
import com.mycompany.baggyoopproject.Models.Employee;
import com.mycompany.baggyoopproject.Models.LostBaggageReport;
import java.awt.Color;
import java.awt.Font;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

/** Separate window for assigning an employee and changing a report's status. */
public class EmployeeLostReportUpdateFrame extends javax.swing.JFrame {

    private static final Color BACKGROUND = new Color(0, 34, 41);
    private final LostBaggageReport report;
    private final Runnable afterUpdate;

    public EmployeeLostReportUpdateFrame(LostBaggageReport report, Runnable afterUpdate) {
        this.report = report;
        this.afterUpdate = afterUpdate;
        initComponents();
        loadEmployees();
        reportIdValue.setText(report.getReportID());
        passengerContactValue.setText(report.getPassengerContactNumber() == null
                || report.getPassengerContactNumber().isBlank()
                ? "Unavailable" : report.getPassengerContactNumber());
        statusComboBox.setSelectedItem(report.getStatus());
        selectAssignedEmployee();
        setLocationRelativeTo(null);
    }

    private void loadEmployees() {
        DefaultComboBoxModel<EmployeeChoice> model = new DefaultComboBoxModel<>();
        model.addElement(new EmployeeChoice(null));
        try {
            List<Employee> employees = new EmployeeDAO().findAll();
            for (Employee employee : employees) {
                model.addElement(new EmployeeChoice(employee));
            }
        } catch (java.sql.SQLException ex) {
            AlertFrame alert = new AlertFrame("Database error");
            alert.setLocationRelativeTo(this);
            alert.setVisible(true);
        }
        employeeComboBox.setModel(model);
    }

    private void selectAssignedEmployee() {
        String assignedId = report.getOfficerID();
        if (assignedId == null || assignedId.isBlank()) {
            employeeComboBox.setSelectedIndex(0);
            return;
        }
        for (int i = 0; i < employeeComboBox.getItemCount(); i++) {
            EmployeeChoice choice = employeeComboBox.getItemAt(i);
            if (choice.employee != null && assignedId.equals(choice.employee.getEmployeeID())) {
                employeeComboBox.setSelectedIndex(i);
                return;
            }
        }
    }

    private void saveUpdate() {
        EmployeeChoice selected = (EmployeeChoice) employeeComboBox.getSelectedItem();
        String employeeId = selected == null || selected.employee == null
                ? null : selected.employee.getEmployeeID();
        String status = (String) statusComboBox.getSelectedItem();
        if (status == null || status.isBlank()) {
            AlertFrame alert = new AlertFrame("Please select a report status");
            alert.setLocationRelativeTo(this);
            alert.setVisible(true);
            return;
        }
        if ("Resolved".equalsIgnoreCase(status) && !"Resolved".equalsIgnoreCase(report.getStatus())
                && JOptionPane.showConfirmDialog(this, "Mark this report as resolved?",
                        "Confirm resolution", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            if (new LostBaggageReportDAO().updateReport(report.getReportID(), employeeId, status)) {
                if (afterUpdate != null) {
                    afterUpdate.run();
                }
                dispose();
            } else {
                AlertFrame alert = new AlertFrame("No report was updated");
                alert.setLocationRelativeTo(this);
                alert.setVisible(true);
            }
        } catch (java.sql.SQLException ex) {
            AlertFrame alert = new AlertFrame("Database error");
            alert.setLocationRelativeTo(this);
            alert.setVisible(true);
        }
    }

    private static final class EmployeeChoice {
        private final Employee employee;

        private EmployeeChoice(Employee employee) {
            this.employee = employee;
        }

        @Override
        public String toString() {
            if (employee == null) {
                return "Unassigned";
            }
            String name = (employee.getFirstName() + " " + employee.getLastName()).trim();
            if (name.isBlank()) {
                name = "Unnamed employee";
            }
            return name + " — " + employee.getRoleName() + " (" + employee.getEmployeeID() + ")";
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        contentPanel = new javax.swing.JPanel();
        headingLabel = new javax.swing.JLabel();
        reportIdLabel = new javax.swing.JLabel();
        reportIdValue = new javax.swing.JLabel();
        passengerContactLabel = new javax.swing.JLabel();
        passengerContactValue = new javax.swing.JLabel();
        employeeLabel = new javax.swing.JLabel();
        employeeComboBox = new javax.swing.JComboBox<>();
        statusLabel = new javax.swing.JLabel();
        statusComboBox = new javax.swing.JComboBox<>();
        saveButton = new RoundedButton("Save changes");
        cancelButton = new RoundedButton("Cancel");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Update Lost Baggage Report");
        contentPanel.setBackground(BACKGROUND);
        contentPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(22, 24, 22, 24));
        headingLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headingLabel.setForeground(Color.WHITE);
        headingLabel.setText("Update Lost Baggage Report");
        reportIdLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        reportIdLabel.setForeground(new Color(190, 210, 213));
        reportIdLabel.setText("Report ID");
        reportIdValue.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        reportIdValue.setForeground(Color.WHITE);
        passengerContactLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        passengerContactLabel.setForeground(new Color(190, 210, 213));
        passengerContactLabel.setText("Passenger contact");
        passengerContactValue.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        passengerContactValue.setForeground(Color.WHITE);
        employeeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        employeeLabel.setForeground(new Color(190, 210, 213));
        employeeLabel.setText("Assign employee");
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        statusLabel.setForeground(new Color(190, 210, 213));
        statusLabel.setText("Report status");
        statusComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(
                new String[]{"Open", "In Progress", "Resolved"}));
        saveButton.setBackground(new Color(0, 184, 144));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        saveButton.addActionListener(event -> saveUpdate());
        cancelButton.setBackground(new Color(35, 91, 98));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cancelButton.addActionListener(event -> dispose());

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(headingLabel)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(reportIdLabel)
                    .addComponent(passengerContactLabel)
                    .addComponent(employeeLabel)
                    .addComponent(statusLabel))
                .addGap(20, 20, 20)
                .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(reportIdValue)
                    .addComponent(passengerContactValue)
                    .addComponent(employeeComboBox, 0, 410, Short.MAX_VALUE)
                    .addComponent(statusComboBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, contentPanelLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(cancelButton, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)));
        contentPanelLayout.setVerticalGroup(contentPanelLayout.createSequentialGroup()
            .addComponent(headingLabel)
            .addGap(22, 22, 22)
            .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(reportIdLabel).addComponent(reportIdValue))
            .addGap(14, 14, 14)
            .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(passengerContactLabel).addComponent(passengerContactValue))
            .addGap(14, 14, 14)
            .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(employeeLabel).addComponent(employeeComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(14, 14, 14)
            .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(statusLabel).addComponent(statusComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(24, 24, 24)
            .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(cancelButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        setSize(new java.awt.Dimension(680, 390));
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton cancelButton;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JComboBox<EmployeeChoice> employeeComboBox;
    private javax.swing.JLabel employeeLabel;
    private javax.swing.JLabel headingLabel;
    private javax.swing.JLabel passengerContactLabel;
    private javax.swing.JLabel passengerContactValue;
    private javax.swing.JLabel reportIdLabel;
    private javax.swing.JLabel reportIdValue;
    private javax.swing.JButton saveButton;
    private javax.swing.JComboBox<String> statusComboBox;
    private javax.swing.JLabel statusLabel;
    // End of variables declaration//GEN-END:variables
}
