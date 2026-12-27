package com.mycompany.baggyoopproject.UI;
//add data type checker + length
import com.mycompany.baggyoopproject.Models.Person;
import com.mycompany.baggyoopproject.Database.PassengerDAO;
import com.mycompany.baggyoopproject.Models.Passenger;

/**
 *
 * @author navee
 */
public class PassengerForm extends javax.swing.JPanel {

    private final Person currentPerson;
    private final MainFrame mainFrame;

    public PassengerForm(MainFrame mainFrame, Person person) {
        initComponents();
        this.mainFrame = mainFrame;
        this.currentPerson = person;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        NationaltyTextField = new javax.swing.JTextField();
        NationaltyLabel = new javax.swing.JLabel();
        PassengerLabel1 = new javax.swing.JLabel();
        PassportTextField = new javax.swing.JTextField();
        SubmitBtn = new javax.swing.JButton();

        setBackground(new java.awt.Color(29, 60, 63));
        setForeground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Passenger Details");

        NationaltyLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        NationaltyLabel.setForeground(new java.awt.Color(255, 255, 255));
        NationaltyLabel.setText("Nationalty");

        PassengerLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14));
        PassengerLabel1.setForeground(new java.awt.Color(255, 255, 255));
        PassengerLabel1.setText("Passport");

        SubmitBtn.setText("Submit");
        SubmitBtn.addActionListener(this::SubmitBtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(54, 54, 54)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(NationaltyLabel)
                            .addComponent(PassengerLabel1)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(NationaltyTextField)
                                    .addComponent(SubmitBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 287, Short.MAX_VALUE))))))
                .addContainerGap(53, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                    .addContainerGap(64, Short.MAX_VALUE)
                    .addComponent(PassportTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 287, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(49, 49, 49)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PassengerLabel1)
                .addGap(60, 60, 60)
                .addComponent(NationaltyLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(NationaltyTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(SubmitBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(46, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(81, 81, 81)
                    .addComponent(PassportTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(181, Short.MAX_VALUE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void SubmitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SubmitBtnActionPerformed
        String passport = PassportTextField.getText().trim();
        String nationality = NationaltyTextField.getText().trim();

        if (passport.isEmpty() || nationality.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Enter your passport number and nationality."
            );
            return;
        }

        try {
            PassengerDAO dao = new PassengerDAO();

            String passengerID = dao.generatePassengerID();
            String personID = currentPerson.getPassengerID();

            Passenger passenger = new Passenger(
                    passengerID, personID, passport, nationality
            );

            if (dao.savePassenger(passenger)) {
                javax.swing.JOptionPane.showMessageDialog(
                        this, "Passenger registered."
                );

            }
            mainFrame.showScreen("passengerdashboard", currentPerson, passenger);
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Could not save passenger: " + ex.getMessage(),
                    "Database error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
    }//GEN-LAST:event_SubmitBtnActionPerformed
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel NationaltyLabel;
    private javax.swing.JTextField NationaltyTextField;
    private javax.swing.JLabel PassengerLabel1;
    private javax.swing.JTextField PassportTextField;
    private javax.swing.JButton SubmitBtn;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
