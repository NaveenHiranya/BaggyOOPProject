package com.mycompany.baggyoopproject.UI;

import com.mycompany.baggyoopproject.Database.TrackingRecordDAO;
import com.mycompany.baggyoopproject.Models.TrackingRecord;
import com.mycompany.baggyoopproject.Database.FlightDAO;
import com.mycompany.baggyoopproject.Database.LocationDAO;
import com.mycompany.baggyoopproject.Models.Flight;
import com.mycompany.baggyoopproject.Models.Location;

/**
 *
 * @author navee
 */
public class UpdateBaggageForm extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(UpdateBaggageForm.class.getName());

    private final com.mycompany.baggyoopproject.Models.Person currentPerson;

    public UpdateBaggageForm(
            com.mycompany.baggyoopproject.Models.Person person) {
        initComponents();
        this.currentPerson = person;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        UpdateBaggageLabel = new javax.swing.JLabel();
        TagNumberLabel = new javax.swing.JLabel();
        FlightTextFIeld = new javax.swing.JTextField();
        StatusLabel = new javax.swing.JLabel();
        StatusComboBox = new javax.swing.JComboBox<>();
        FlightLabel = new javax.swing.JLabel();
        RemarksLabel = new javax.swing.JLabel();
        SelectedLocationLabel = new javax.swing.JLabel();
        TagNumberTextField = new javax.swing.JTextField();
        RemarksTextField = new javax.swing.JTextField();
        LocationTextField = new javax.swing.JTextField();
        LocationLabel = new javax.swing.JLabel();
        SelectedFlightLabel = new javax.swing.JLabel();
        FlightAddBtn = new javax.swing.JButton();
        LocatonAddBtn = new javax.swing.JButton();
        UpdateBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(29, 60, 63));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));

        UpdateBaggageLabel.setFont(new java.awt.Font("Segoe UI", 1, 18));
        UpdateBaggageLabel.setForeground(new java.awt.Color(255, 255, 255));
        UpdateBaggageLabel.setText("Update Baggage");

        TagNumberLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        TagNumberLabel.setForeground(new java.awt.Color(255, 255, 255));
        TagNumberLabel.setText("Tag Number");

        StatusLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        StatusLabel.setForeground(new java.awt.Color(255, 255, 255));
        StatusLabel.setText("Status");

        StatusComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Registered" }));

        FlightLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        FlightLabel.setForeground(new java.awt.Color(255, 255, 255));
        FlightLabel.setText("Flight");

        RemarksLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        RemarksLabel.setForeground(new java.awt.Color(255, 255, 255));
        RemarksLabel.setText("Remarks");

        SelectedLocationLabel.setFont(new java.awt.Font("Segoe UI", 0, 14));
        SelectedLocationLabel.setForeground(new java.awt.Color(255, 255, 255));
        SelectedLocationLabel.setText("Selected Location: ");

        LocationLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        LocationLabel.setForeground(new java.awt.Color(255, 255, 255));
        LocationLabel.setText("Location");

        SelectedFlightLabel.setFont(new java.awt.Font("Segoe UI", 0, 14));
        SelectedFlightLabel.setForeground(new java.awt.Color(255, 255, 255));
        SelectedFlightLabel.setText("Selected Flight:");

        FlightAddBtn.setText("+");
        FlightAddBtn.addActionListener(this::FlightAddBtnActionPerformed);

        LocatonAddBtn.setText("+");
        LocatonAddBtn.addActionListener(this::LocatonAddBtnActionPerformed);

        UpdateBtn.setText("Update");
        UpdateBtn.addActionListener(this::UpdateBtnActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(UpdateBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 384, Short.MAX_VALUE)
                    .addComponent(SelectedFlightLabel)
                    .addComponent(LocationLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(LocationTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 314, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LocatonAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(RemarksLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(FlightLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(StatusComboBox, 0, 384, Short.MAX_VALUE)
                    .addComponent(StatusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(UpdateBaggageLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TagNumberLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TagNumberTextField)
                    .addComponent(SelectedLocationLabel)
                    .addComponent(RemarksTextField)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(FlightTextFIeld, javax.swing.GroupLayout.PREFERRED_SIZE, 314, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(FlightAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(UpdateBaggageLabel)
                .addGap(18, 18, 18)
                .addComponent(TagNumberLabel)
                .addGap(18, 18, 18)
                .addComponent(TagNumberTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(StatusLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(StatusComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(FlightLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(FlightAddBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                    .addComponent(FlightTextFIeld))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SelectedFlightLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LocationLabel)
                .addGap(7, 7, 7)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(LocatonAddBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(LocationTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SelectedLocationLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(RemarksLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(RemarksTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(UpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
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
    private String selectedFlightID;
    private String selectedLocationID;
    private void FlightAddBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FlightAddBtnActionPerformed
        String flightNumber = FlightTextFIeld.getText().trim();

        if (flightNumber.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Enter a flight number.");
            return;
        }

        try {
            Flight flight = new FlightDAO().findByFlightNumber(flightNumber);

            if (flight == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Flight not found.");
                return;
            }

            selectedFlightID = flight.getFlightID();
            SelectedFlightLabel.setText(
                    "Selected Flight: " + flight.getFlightNumber()
            );
            FlightTextFIeld.setText("");

        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Database error: " + ex.getMessage()
            );
        }
    }//GEN-LAST:event_FlightAddBtnActionPerformed

    private void LocatonAddBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LocatonAddBtnActionPerformed
        String locationCode = LocationTextField.getText().trim();

        if (locationCode.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Enter a location code.");
            return;
        }

        try {
            Location location
                    = new LocationDAO().findByLocationCode(locationCode);

            if (location == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Location not found.");
                return;
            }

            selectedLocationID = location.getLocationID();
            SelectedLocationLabel.setText(
                    "Selected Location: " + location.getLocationCode()
            );
            LocationTextField.setText("");

        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Database error: " + ex.getMessage()
            );
        }
    }//GEN-LAST:event_LocatonAddBtnActionPerformed

    private void UpdateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateBtnActionPerformed
        String tagNumber = TagNumberTextField.getText().trim();
        String status = (String) StatusComboBox.getSelectedItem();
        String remarks = RemarksTextField.getText().trim();

        if (tagNumber.isEmpty() || status == null
                || selectedFlightID == null || selectedLocationID == null
                || currentPerson == null) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Enter a baggage tag and select a flight and location."
            );
            return;
        }

        try {
            TrackingRecordDAO dao = new TrackingRecordDAO();
            String trackingID = dao.generateTrackingID();

            TrackingRecord record = new TrackingRecord(
                    trackingID,
                    tagNumber,
                    currentPerson.getPassengerID(), // Person ID used as updaterID
                    selectedFlightID,
                    status,
                    selectedLocationID,
                    remarks
            );

            if (dao.save(record)) {
                javax.swing.JOptionPane.showMessageDialog(
                        this, "Tracking record saved: " + trackingID
                );
                this.dispose();
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Could not save tracking record: " + ex.getMessage(),
                    "Database error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_UpdateBtnActionPerformed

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
    private javax.swing.JButton FlightAddBtn;
    private javax.swing.JLabel FlightLabel;
    private javax.swing.JTextField FlightTextFIeld;
    private javax.swing.JLabel LocationLabel;
    private javax.swing.JTextField LocationTextField;
    private javax.swing.JButton LocatonAddBtn;
    private javax.swing.JLabel RemarksLabel;
    private javax.swing.JTextField RemarksTextField;
    private javax.swing.JLabel SelectedFlightLabel;
    private javax.swing.JLabel SelectedLocationLabel;
    private javax.swing.JComboBox<String> StatusComboBox;
    private javax.swing.JLabel StatusLabel;
    private javax.swing.JLabel TagNumberLabel;
    private javax.swing.JTextField TagNumberTextField;
    private javax.swing.JLabel UpdateBaggageLabel;
    private javax.swing.JButton UpdateBtn;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
