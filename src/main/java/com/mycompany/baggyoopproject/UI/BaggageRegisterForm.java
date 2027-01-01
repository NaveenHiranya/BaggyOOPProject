package com.mycompany.baggyoopproject.UI;
//done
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
        loadLocationsAndFlights();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        PassengerIDLabel = new javax.swing.JLabel();
        WeightTextField = new RoundedTextField();
        StatusLabel = new javax.swing.JLabel();
        PassengerIDTextField1 = new RoundedTextField();
        WeightLabel = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        FlightsLabel = new javax.swing.JLabel();
        FlightsAddBtn = new RoundedButton("");
        LocationsLabel = new javax.swing.JLabel();
        FlightsComboBox = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        FlightTextArea = new RoundedTextArea();
        LocationComboBox = new javax.swing.JComboBox<>();
        SelectedLocationLabel = new javax.swing.JLabel();
        SubmitBtn = new RoundedButton("");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(new java.awt.GridBagLayout());

        jPanel1.setBackground(new java.awt.Color(29, 60, 63));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Register Baggage");

        PassengerIDLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        PassengerIDLabel.setForeground(new java.awt.Color(255, 255, 255));
        PassengerIDLabel.setText("Passenger ID");

        StatusLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        StatusLabel.setForeground(new java.awt.Color(255, 255, 255));
        StatusLabel.setText("Status");

        WeightLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        WeightLabel.setForeground(new java.awt.Color(255, 255, 255));
        WeightLabel.setText("Weight");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Registered" }));

        FlightsLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        FlightsLabel.setForeground(new java.awt.Color(255, 255, 255));
        FlightsLabel.setText("Flights");

        FlightsAddBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        FlightsAddBtn.setText("+");
        FlightsAddBtn.addActionListener(this::FlightsAddBtnActionPerformed);

        LocationsLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        LocationsLabel.setForeground(new java.awt.Color(255, 255, 255));
        LocationsLabel.setText("Location");

        FlightTextArea.setColumns(20);
        FlightTextArea.setRows(5);
        jScrollPane1.setViewportView(FlightTextArea);

        LocationComboBox.addActionListener(this::LocationComboBoxActionPerformed);

        SelectedLocationLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        SelectedLocationLabel.setForeground(new java.awt.Color(255, 255, 255));
        SelectedLocationLabel.setText("Selected Location:");

        SubmitBtn.setBackground(new java.awt.Color(0, 184, 144));
        SubmitBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        SubmitBtn.setForeground(new java.awt.Color(255, 255, 255));
        SubmitBtn.setText("Register");
        SubmitBtn.addActionListener(this::SubmitBtnActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(FlightsComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(FlightsAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(SelectedLocationLabel)
                            .addComponent(SubmitBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LocationComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LocationsLabel)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(FlightsLabel)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(StatusLabel)
                            .addComponent(WeightTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(WeightLabel)
                            .addComponent(PassengerIDTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 344, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(PassengerIDLabel))))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(PassengerIDLabel)
                .addGap(12, 12, 12)
                .addComponent(PassengerIDTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(WeightLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(WeightTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(StatusLabel)
                .addGap(6, 6, 6)
                .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(FlightsLabel)
                .addGap(6, 6, 6)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(FlightsComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(FlightsAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(LocationsLabel)
                .addGap(7, 7, 7)
                .addComponent(LocationComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(SelectedLocationLabel)
                .addGap(12, 12, 12)
                .addComponent(SubmitBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.ipadx = 20;
        gridBagConstraints.ipady = 34;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        getContentPane().add(jPanel1, gridBagConstraints);

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private final java.util.List<Flight> selectedFlights
            = new java.util.ArrayList<>();

    private void loadLocationsAndFlights() {
        javax.swing.DefaultComboBoxModel<LocationChoice> locationModel =
                new javax.swing.DefaultComboBoxModel<>();
        locationModel.addElement(new LocationChoice(null));
        try {
            for (Location location : new LocationDAO().findAll()) {
                locationModel.addElement(new LocationChoice(location));
            }
            LocationComboBox.setModel(locationModel);
            LocationComboBox.setSelectedIndex(0);
        } catch (java.sql.SQLException ex) {
            showLoadError("Could not load locations: " + ex.getMessage());
        }

        javax.swing.DefaultComboBoxModel<FlightChoice> flightModel =
                new javax.swing.DefaultComboBoxModel<>();
        flightModel.addElement(new FlightChoice(null));
        try {
            for (Flight flight : new FlightDAO().findAll()) {
                flightModel.addElement(new FlightChoice(flight));
            }
            FlightsComboBox.setModel(flightModel);
            FlightsComboBox.setSelectedIndex(0);
        } catch (java.sql.SQLException ex) {
            showLoadError("Could not load flights: " + ex.getMessage());
        }
    }

    private void showLoadError(String message) {
        javax.swing.JOptionPane.showMessageDialog(this, message,
                "Database error", javax.swing.JOptionPane.ERROR_MESSAGE);
    }

    private static final class LocationChoice {
        private final Location location;

        private LocationChoice(Location location) {
            this.location = location;
        }

        @Override
        public String toString() {
            if (location == null) {
                return "Select a location";
            }
            return location.getLocationCode() + " — " + location.getLocationName();
        }
    }

    private static final class FlightChoice {
        private final Flight flight;

        private FlightChoice(Flight flight) {
            this.flight = flight;
        }

        @Override
        public String toString() {
            if (flight == null) {
                return "Select a flight";
            }
            String date = flight.getDepartureDate() == null ? "Date unavailable" : flight.getDepartureDate();
            return flight.getFlightNumber() + " — " + date;
        }
    }

    private void FlightsAddBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FlightsAddBtnActionPerformed
        FlightChoice choice = (FlightChoice) FlightsComboBox.getSelectedItem();
        if (choice == null || choice.flight == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Select a flight first.");
            return;
        }
        Flight flight = choice.flight;
        boolean alreadyAdded = selectedFlights.stream()
                .anyMatch(selected -> selected.getFlightID().equals(flight.getFlightID()));
        if (alreadyAdded) {
            javax.swing.JOptionPane.showMessageDialog(this, "That flight is already added.");
            return;
        }
        selectedFlights.add(flight);
        FlightTextArea.append(flight.getFlightNumber() + System.lineSeparator());
    }//GEN-LAST:event_FlightsAddBtnActionPerformed
    private void LocationComboBoxActionPerformed(java.awt.event.ActionEvent evt) {
        LocationChoice choice = (LocationChoice) LocationComboBox.getSelectedItem();
        String selected = choice == null || choice.location == null
                ? "Selected Location: None" : "Selected Location: " + choice.location.getLocationCode();
        SelectedLocationLabel.setText(selected);
    }//GEN-LAST:event_LocationComboBoxActionPerformed

    private void SubmitBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SubmitBtnActionPerformed
        String passengerID = PassengerIDTextField1.getText().trim();
        String weightText = WeightTextField.getText().trim();
        String status = (String) jComboBox1.getSelectedItem();
        LocationChoice locationChoice = (LocationChoice) LocationComboBox.getSelectedItem();
        Location location = locationChoice == null ? null : locationChoice.location;

        if (passengerID.isEmpty() || weightText.isEmpty()
                || location == null || status == null) {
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
                    location.getLocationID()
            );

            if (dao.saveBaggage(baggage)) {
                dao.saveBaggageFlights(tagNumber, selectedFlights);
<<<<<<< HEAD

                RegistrationSuccessFrame.show(this,
                        "Baggage registered successfully",
                        "Save this tag number for baggage tracking.",
                        "Baggage tag number", tagNumber);
=======
                BaggageRegistrationSuccessFrame successFrame
                        = new BaggageRegistrationSuccessFrame(tagNumber);
                successFrame.setLocationRelativeTo(this);
                successFrame.setVisible(true);
>>>>>>> 684395900d3aa4060a0e541835da4fa65463531e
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
    private javax.swing.JComboBox<FlightChoice> FlightsComboBox;
    private javax.swing.JLabel FlightsLabel;
    private javax.swing.JComboBox<LocationChoice> LocationComboBox;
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
