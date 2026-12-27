package com.mycompany.baggyoopproject.UI;
//update more
import com.mycompany.baggyoopproject.Database.TrackingRecordDAO;
import com.mycompany.baggyoopproject.Models.TrackingRecord;
import com.mycompany.baggyoopproject.Database.FlightDAO;
import com.mycompany.baggyoopproject.Database.LocationDAO;
import com.mycompany.baggyoopproject.Models.Flight;
import com.mycompany.baggyoopproject.Models.Location;
import com.mycompany.baggyoopproject.Database.BaggageDAO;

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
        FlightTextFIeld = new RoundedTextField();
        StatusLabel = new javax.swing.JLabel();
        StatusComboBox = new javax.swing.JComboBox<>();
        FlightLabel = new javax.swing.JLabel();
        RemarksLabel = new javax.swing.JLabel();
        SelectedLocationLabel = new javax.swing.JLabel();
        TagNumberTextField = new RoundedTextField();
        RemarksTextField = new RoundedTextField();
        LocationTextField = new RoundedTextField();
        LocationLabel = new javax.swing.JLabel();
        SelectedFlightLabel = new javax.swing.JLabel();
        FlightAddBtn = new RoundedButton("");
        LocatonAddBtn = new RoundedButton("");
        UpdateBtn = new RoundedButton("");
        jScrollPane1 = new javax.swing.JScrollPane();
        BaggageInfText = new RoundedTextArea();
        BaggageInfoAddBtn = new RoundedButton("Register");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(29, 60, 63));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));

        UpdateBaggageLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        UpdateBaggageLabel.setForeground(new java.awt.Color(255, 255, 255));
        UpdateBaggageLabel.setText("Update Baggage");

        TagNumberLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        TagNumberLabel.setForeground(new java.awt.Color(255, 255, 255));
        TagNumberLabel.setText("Tag Number");

        StatusLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        StatusLabel.setForeground(new java.awt.Color(255, 255, 255));
        StatusLabel.setText("Status");

        StatusComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Loaded", "In Transit", "Arrived", "Delivered", "Delayed", "Lost", "Damaged" }));

        FlightLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        FlightLabel.setForeground(new java.awt.Color(255, 255, 255));
        FlightLabel.setText("Flight");

        RemarksLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        RemarksLabel.setForeground(new java.awt.Color(255, 255, 255));
        RemarksLabel.setText("Remarks");

        SelectedLocationLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        SelectedLocationLabel.setForeground(new java.awt.Color(255, 255, 255));
        SelectedLocationLabel.setText("Selected Location: ");

        LocationLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        LocationLabel.setForeground(new java.awt.Color(255, 255, 255));
        LocationLabel.setText("Location");

        SelectedFlightLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        SelectedFlightLabel.setForeground(new java.awt.Color(255, 255, 255));
        SelectedFlightLabel.setText("Selected Flight:");

        FlightAddBtn.setText("+");
        FlightAddBtn.addActionListener(this::FlightAddBtnActionPerformed);

        LocatonAddBtn.setText("+");
        LocatonAddBtn.addActionListener(this::LocatonAddBtnActionPerformed);

        UpdateBtn.setBackground(new java.awt.Color(0, 184, 144));
        UpdateBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        UpdateBtn.setForeground(new java.awt.Color(255, 255, 255));
        UpdateBtn.setText("Update");
        UpdateBtn.addActionListener(this::UpdateBtnActionPerformed);

        BaggageInfText.setColumns(20);
        BaggageInfText.setRows(5);
        jScrollPane1.setViewportView(BaggageInfText);

        BaggageInfoAddBtn.setText("+");
        BaggageInfoAddBtn.setMargin(new java.awt.Insets(0, 0, 0, 0));
        BaggageInfoAddBtn.addActionListener(this::BaggageInfoAddBtnActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(UpdateBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(SelectedFlightLabel)
                    .addComponent(LocationLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(RemarksLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(FlightLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(StatusComboBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(StatusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(UpdateBaggageLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TagNumberLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SelectedLocationLabel)
                    .addComponent(RemarksTextField)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(LocationTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LocatonAddBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(FlightTextFIeld, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(FlightAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(TagNumberTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 327, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(BaggageInfoAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(UpdateBaggageLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TagNumberLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BaggageInfoAddBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(TagNumberTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(StatusLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(StatusComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FlightLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FlightAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(FlightTextFIeld, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SelectedFlightLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LocationLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LocationTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LocatonAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SelectedLocationLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(RemarksLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(RemarksTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(UpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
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

    private void BaggageInfoAddBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BaggageInfoAddBtnActionPerformed
        String tagNumber = TagNumberTextField.getText().trim();
        if (tagNumber.isEmpty()) {
            BaggageInfText.setText("Enter a baggage tag number first.");
            TagNumberTextField.requestFocusInWindow();
            return;
        }

        try {
            String information = new BaggageDAO().findBaggageInformation(tagNumber);
            BaggageInfText.setText(information == null
                    ? "No baggage found for tag number " + tagNumber + "."
                    : information);
            BaggageInfText.setCaretPosition(0);
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Could not load baggage information: " + ex.getMessage(),
                    "Database error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_BaggageInfoAddBtnActionPerformed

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
    private javax.swing.JTextArea BaggageInfText;
    private javax.swing.JButton BaggageInfoAddBtn;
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
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
