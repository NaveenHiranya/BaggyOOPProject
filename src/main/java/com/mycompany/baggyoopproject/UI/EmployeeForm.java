package com.mycompany.baggyoopproject.UI;
//done
import com.mycompany.baggyoopproject.Database.EmployeeDAO;
import com.mycompany.baggyoopproject.Models.Employee;
import com.mycompany.baggyoopproject.Models.Person;

/**
 *
 * @author navee
 */
public class EmployeeForm extends javax.swing.JPanel {

    private final Person currentPerson;
    private final MainFrame mainFrame;

    public EmployeeForm(MainFrame mainFrame, Person person) {
        initComponents();
        this.mainFrame = mainFrame;
        this.currentPerson = person;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        ShiftComboBox = new javax.swing.JComboBox<>();
        ShiftLabel = new javax.swing.JLabel();
        RoleLabel = new javax.swing.JLabel();
        RoleComboBox = new javax.swing.JComboBox<>();
        SubmitBtn = new javax.swing.JButton();

        setBackground(new java.awt.Color(29, 60, 63));
        setForeground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Details");

        ShiftComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Day", "Night" }));

        ShiftLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        ShiftLabel.setForeground(new java.awt.Color(255, 255, 255));
        ShiftLabel.setText("Shift");

        RoleLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        RoleLabel.setForeground(new java.awt.Color(255, 255, 255));
        RoleLabel.setText("Role");

        RoleComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Checking Staff", "Customer Service", "Baggage Handler", "Administrator" }));
        RoleComboBox.addActionListener(this::RoleComboBoxActionPerformed);

        SubmitBtn.setText("Submit");
        SubmitBtn.addActionListener(this::SubmitBtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(RoleLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1)
                    .addComponent(ShiftLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ShiftComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(SubmitBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(33, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(38, 38, 38)
                    .addComponent(RoleComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(117, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel1)
                .addGap(26, 26, 26)
                .addComponent(RoleLabel)
                .addGap(73, 73, 73)
                .addComponent(ShiftLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ShiftComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(SubmitBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(50, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(112, 112, 112)
                    .addComponent(RoleComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(218, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void SubmitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SubmitBtnActionPerformed
        String roleName = (String) RoleComboBox.getSelectedItem();
        String shift = (String) ShiftComboBox.getSelectedItem();

        if (roleName == null || shift == null) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Select a role and shift."
            );
            return;
        }

        try {
            EmployeeDAO dao = new EmployeeDAO();
            String employeeID = dao.generateEmployeeID();
            String personID = currentPerson.getPassengerID();

            Employee employee
                    = new Employee(employeeID, personID, roleName, shift);

            if (dao.saveEmployee(employee)) {
                javax.swing.JOptionPane.showMessageDialog(
                        this, "Register Successful"
                );
            }

            mainFrame.showScreen("Employeedashboard", currentPerson, employee);
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Error: System Doesn't Responed" + ex.getMessage(), //add a error message hear.
                    "Database error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_SubmitBtnActionPerformed

    private void RoleComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RoleComboBoxActionPerformed
    }//GEN-LAST:event_RoleComboBoxActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> RoleComboBox;
    private javax.swing.JLabel RoleLabel;
    private javax.swing.JComboBox<String> ShiftComboBox;
    private javax.swing.JLabel ShiftLabel;
    private javax.swing.JButton SubmitBtn;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
