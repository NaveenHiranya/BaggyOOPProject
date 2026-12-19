package com.mycompany.baggyoopproject.UI;

import com.mycompany.baggyoopproject.Database.FlightDAO;
import com.mycompany.baggyoopproject.Models.Flight;
import com.mycompany.baggyoopproject.Database.LocationDAO;
import com.mycompany.baggyoopproject.Models.Location;
import com.mycompany.baggyoopproject.Database.BaggageDAO;
import com.mycompany.baggyoopproject.Models.Baggage;

/**
 *
 * @author navee
 */
public class BaggageRegisterForm extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(BaggageRegisterForm.class.getName());

    public BaggageRegisterForm() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        PassengerIDLabel = new javax.swing.JLabel();
        WeightTextField = new javax.swing.JTextField();
        StatusLabel = new javax.swing.JLabel();
        PassengerIDTextField1 = new javax.swing.JTextField();
        WeightLabel = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        FlightsLabel = new javax.swing.JLabel();
        FlightsAddBtn = new javax.swing.JButton();
        LocationsLabel = new javax.swing.JLabel();
        FlightsTextField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        FlightTextArea = new javax.swing.JTextArea();
        LocationTextField = new javax.swing.JTextField();
        LocationAddBtn = new javax.swing.JButton();
        SelectedLocationLabel = new javax.swing.JLabel();
        SubmitBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(29, 60, 63));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Register Baggage");

        PassengerIDLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        PassengerIDLabel.setForeground(new java.awt.Color(255, 255, 255));
        PassengerIDLabel.setText("Passenger ID");

        StatusLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        StatusLabel.setForeground(new java.awt.Color(255, 255, 255));
        StatusLabel.setText("Status");

        WeightLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        WeightLabel.setForeground(new java.awt.Color(255, 255, 255));
        WeightLabel.setText("Weight");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Registered" }));

        FlightsLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        FlightsLabel.setForeground(new java.awt.Color(255, 255, 255));
        FlightsLabel.setText("Flights");

        FlightsAddBtn.setFont(new java.awt.Font("Segoe UI", 1, 10));
        FlightsAddBtn.setText("+");
        FlightsAddBtn.addActionListener(this::FlightsAddBtnActionPerformed);

        LocationsLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        LocationsLabel.setForeground(new java.awt.Color(255, 255, 255));
        LocationsLabel.setText("Location");

        FlightTextArea.setColumns(20);
        FlightTextArea.setRows(5);
        jScrollPane1.setViewportView(FlightTextArea);

        LocationAddBtn.setFont(new java.awt.Font("Segoe UI", 1, 10));
        LocationAddBtn.setText("+");
        LocationAddBtn.addActionListener(this::LocationAddBtnActionPerformed);

        SelectedLocationLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        SelectedLocationLabel.setForeground(new java.awt.Color(255, 255, 255));
        SelectedLocationLabel.setText("Selected Location:");

        SubmitBtn.setText("Register");
        SubmitBtn.addActionListener(this::SubmitBtnActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(SubmitBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(SelectedLocationLabel)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(LocationTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 301, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LocationAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(LocationsLabel)
                    .addComponent(FlightsLabel)
                    .addComponent(StatusLabel)
                    .addComponent(WeightLabel)
                    .addComponent(PassengerIDLabel)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1)
                    .addComponent(WeightTextField)
                    .addComponent(jComboBox1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(FlightsTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 301, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(FlightsAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(PassengerIDTextField1))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PassengerIDLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PassengerIDTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(WeightLabel)
                .addGap(18, 18, 18)
                .addComponent(WeightTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(StatusLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(FlightsLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(FlightsTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(FlightsAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LocationsLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LocationTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LocationAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SelectedLocationLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(SubmitBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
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
private final java.util.List<Flight> selectedFlights
            = new java.util.ArrayList<>();
    private void FlightsAddBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FlightsAddBtnActionPerformed
        String flightNumber = FlightsTextField.getText().trim();

        if (flightNumber.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Enter a flight number."
            );
            return;
        }

        try {
            Flight flight = new FlightDAO().findByFlightNumber(flightNumber);

            if (flight == null) {
                javax.swing.JOptionPane.showMessageDialog(
                        this, "No flight found with that flight number."
                );
            } else {
                selectedFlights.add(flight);
                FlightTextArea.append(
                        flight.getFlightNumber() + System.lineSeparator()
                );
                FlightsTextField.setText("");

                FlightsTextField.setText("");
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Database error: " + ex.getMessage(),
                    "Search error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }

    }//GEN-LAST:event_FlightsAddBtnActionPerformed
    private String selectedLocationID;
    private void LocationAddBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LocationAddBtnActionPerformed
        String code = LocationTextField.getText().trim();

        if (code.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Enter a location code."
            );
            return;
        }

        try {
            Location location = new LocationDAO().findByLocationCode(code);

            if (location == null) {
                javax.swing.JOptionPane.showMessageDialog(
                        this, "No location found with that code."
                );
            } else {
                selectedLocationID = location.getLocationID();

                SelectedLocationLabel.setText(
                        "Selected Location: " + location.getLocationCode()
                );
                LocationTextField.setText("");
                SelectedLocationLabel.setText(
                        "Selected Location: " + location.getLocationCode()
                );
                LocationTextField.setText("");
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Database error: " + ex.getMessage(),
                    "Search error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_LocationAddBtnActionPerformed

    private void SubmitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SubmitBtnActionPerformed
        String passengerID = PassengerIDTextField1.getText().trim();
        String weightText = WeightTextField.getText().trim();
        String status = (String) jComboBox1.getSelectedItem();

        if (passengerID.isEmpty() || weightText.isEmpty()
                || selectedLocationID == null || status == null) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Enter passenger ID, weight, status, and select a location."
            );
            return;
        }

        try {
            double weight = Double.parseDouble(weightText);
            if (weight <= 0) {
                javax.swing.JOptionPane.showMessageDialog(
                        this, "Weight must be greater than zero."
                );
                return;
            }

            BaggageDAO dao = new BaggageDAO();
            String tagNumber = dao.generateTagNumber();

            Baggage baggage = new Baggage(
                    tagNumber,
                    passengerID,
                    weight,
                    status,
                    selectedLocationID
            );

            if (dao.saveBaggage(baggage)) {
                dao.saveBaggageFlights(tagNumber, selectedFlights);

                javax.swing.JOptionPane.showMessageDialog(
                        this, "Baggage registered. Tag number: " + tagNumber
                );
                this.dispose();
            }
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Enter a valid number for weight."
            );
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Could not save baggage: " + ex.getMessage(),
                    "Database error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }//GEN-LAST:event_SubmitBtnActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new BaggageRegisterForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea FlightTextArea;
    private javax.swing.JButton FlightsAddBtn;
    private javax.swing.JLabel FlightsLabel;
    private javax.swing.JTextField FlightsTextField;
    private javax.swing.JButton LocationAddBtn;
    private javax.swing.JTextField LocationTextField;
    private javax.swing.JLabel LocationsLabel;
    private javax.swing.JLabel PassengerIDLabel;
    private javax.swing.JTextField PassengerIDTextField1;
    private javax.swing.JLabel SelectedLocationLabel;
    private javax.swing.JLabel StatusLabel;
    private javax.swing.JButton SubmitBtn;
    private javax.swing.JLabel WeightLabel;
    private javax.swing.JTextField WeightTextField;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
