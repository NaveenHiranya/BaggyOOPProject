/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.baggyoopproject.UI;

import com.mycompany.baggyoopproject.Models.Person;
import com.mycompany.baggyoopproject.Database.BaggageDAO;
import com.mycompany.baggyoopproject.Models.Baggage;
import com.mycompany.baggyoopproject.Models.Passenger;
import com.mycompany.baggyoopproject.Database.TrackingRecordDAO;
import com.mycompany.baggyoopproject.Models.TrackingRecord;
import com.mycompany.baggyoopproject.Database.LostBaggageReportDAO;
import com.mycompany.baggyoopproject.Models.LostBaggageReport;

/**
 *
 * @author navee
 */
public class PassengerDashboard extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PassengerDashboard.class.getName());

    /**
     * Creates new form PassengerDashboard
     */
    private final Person currentPerson;
    private final Passenger currentPassenger;
    private Baggage selectedBaggage;

    public PassengerDashboard(Person person, Passenger passenger) {
        this.currentPerson = person;
        this.currentPassenger = passenger;
        initComponents();
        loadHeader();
        loadBody();

    }

    private void loadHeader() {
        header.setLayout(new java.awt.BorderLayout());
        header.removeAll();
        header.add(new HeaderPannel("Hi " + currentPerson.getFirstName() + "!"), java.awt.BorderLayout.CENTER);
        header.revalidate();
        header.repaint();
    }
//tracking  card methods
    private void showTrackingHistory(Baggage bag) {
        try {
            java.util.List<TrackingRecord> records
                    = new TrackingRecordDAO()
                            .findByBaggageTag(bag.getTagNumber());

            StringBuilder history = new StringBuilder();

            if (records.isEmpty()) {
                ViewTextArea.setText("TRACKING HISTORY\n"
                        + "Baggage tag: " + bag.getTagNumber() + "\n\n"
                        + "No tracking updates have been recorded yet.");
                return;
            }

            history.append("TRACKING HISTORY\n")
                    .append("Baggage tag: ").append(bag.getTagNumber()).append("\n")
                    .append("Updates: ").append(records.size()).append("\n\n");

            int updateNumber = 1;
            for (TrackingRecord record : records) {
                history.append("UPDATE ").append(updateNumber++).append("\n")
                        .append("  Date and time: ").append(displayValue(record.getTimestamp())).append("\n")
                        .append("  Status:         ").append(displayValue(record.getStatus())).append("\n")
                        .append("  Location:       ").append(displayValue(record.getLocationName())).append("\n")
                        .append("  Flight:         ").append(formatFlight(record)).append("\n")
                        .append("  Remarks:        ").append(displayValue(record.getRemarks())).append("\n")
                        .append("\n");
            }
            ViewTextArea.setText(history.toString());

        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Could not load tracking history: " + ex.getMessage(),
                    "Database error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private String displayValue(String value) {
        return value == null || value.isBlank() ? "Not provided" : value;
    }

    private String formatFlight(TrackingRecord record) {
        if (record.getFlightNumber() == null || record.getFlightNumber().isBlank()) {
            return "Not provided";
        }
        String airline = record.getAirlineName();
        return airline == null || airline.isBlank()
                ? record.getFlightNumber()
                : airline + " — " + record.getFlightNumber();
    }
// Details about baggages 
    
    
    private void showBaggageDetails(Baggage bag) {
        selectedBaggage = bag;

        ViewTextArea.setText(
                "Tag: " + bag.getTagNumber() + System.lineSeparator()
                + "Passenger ID: " + bag.getPassengerID() + System.lineSeparator()
                + "Weight: " + bag.getWeight() + " kg" + System.lineSeparator()
                + "Status: " + bag.getStatus() + System.lineSeparator()
                + "Location: " + bag.getLocationCode()
        );

        ButtonBar.removeAll();
        ButtonBar.setLayout(new java.awt.FlowLayout(
                java.awt.FlowLayout.LEFT, 10, 5
        ));

        javax.swing.JButton reportButton = new RoundedButton("Report");
        reportButton.setBackground(new java.awt.Color(0, 184, 144));

        reportButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        reportButton.setForeground(new java.awt.Color(255, 255, 255));

        reportButton.addActionListener(event -> reportLostBaggage(bag));

        javax.swing.JButton removeButton = new RoundedButton("Remove");
        removeButton.setBackground(new java.awt.Color(0, 184, 144));

        removeButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        removeButton.setForeground(new java.awt.Color(255, 255, 255));
        removeButton.addActionListener(event -> removeBaggage(bag));

        ButtonBar.add(reportButton);
        ButtonBar.add(removeButton);
        ButtonBar.revalidate();
        ButtonBar.repaint();
    }

    private void reportLostBaggage(Baggage bag) {
        String reason = javax.swing.JOptionPane.showInputDialog(
                this,
                "Enter the reason for reporting baggage " + bag.getTagNumber() + ":"
        );

        if (reason == null || reason.trim().isEmpty()) {
            return; // cancelled or blank
        }

        try {
            LostBaggageReportDAO dao = new LostBaggageReportDAO();
            String reportID = dao.generateReportID();

            LostBaggageReport report = new LostBaggageReport(
                    reportID,
                    bag.getTagNumber(),
                    currentPassenger.getPassengerID(),
                    null, // officer assigned later
                    reason.trim(),
                    "Open"
            );

            if (dao.save(report)) {
                javax.swing.JOptionPane.showMessageDialog(
                        this, "Report submitted. Report ID: " + reportID
                );
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Could not submit report: " + ex.getMessage(),
                    "Database error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void removeBaggage(Baggage bag) {
        int answer = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "Remove baggage " + bag.getTagNumber() + "?",
                "Confirm removal",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (answer != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (new BaggageDAO().deleteBaggage(bag.getTagNumber())) {
                ViewTextArea.setText("");
                loadBaggageCards();
                javax.swing.JOptionPane.showMessageDialog(
                        this, "Baggage removed."
                );
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Could not remove baggage: " + ex.getMessage()
            );
        }
    }

    private void viewBaggage(Baggage bag) {
        ViewTextArea.setText(
                "Tag: " + bag.getTagNumber() + System.lineSeparator()
                + "Passenger ID: " + bag.getPassengerID() + System.lineSeparator()
                + "Weight: " + bag.getWeight() + " kg" + System.lineSeparator()
                + "Status: " + bag.getStatus() + System.lineSeparator()
                + "Location: " + bag.getLocationCode()
        );
    }

    public void RegisterBaggageFrame(Passenger currentPassenger) {
        PassengerBaggageRegisterFrame registerForm
                = new PassengerBaggageRegisterFrame(currentPassenger);
        registerForm.setLocationRelativeTo(this); // center it relative to current frame
        registerForm.setVisible(true);

    }

    public void ShowReports(Passenger currentPassenger) {
        javax.swing.JFrame frame = new javax.swing.JFrame("My Lost Baggage Reports");
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);

        javax.swing.JPanel listPanel = new javax.swing.JPanel();
        listPanel.setLayout(new javax.swing.BoxLayout(
                listPanel, javax.swing.BoxLayout.Y_AXIS
        ));

        try {
            java.util.List<LostBaggageReport> reports
                    = new LostBaggageReportDAO().findByPassengerID(
                            currentPassenger.getPassengerID()
                    );

            if (reports.isEmpty()) {
                listPanel.add(new javax.swing.JLabel("You have no lost baggage reports."));
            } else {
                String previousTag = null;

                for (LostBaggageReport report : reports) {
                    if (!report.getTagNumber().equals(previousTag)) {
                        javax.swing.JLabel baggageHeading
                                = new javax.swing.JLabel("Baggage: " + report.getTagNumber());
                        baggageHeading.setFont(
                                new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16)
                        );
                        listPanel.add(baggageHeading);
                        previousTag = report.getTagNumber();
                    }

                    String officer = report.getOfficerID() == null
                            ? "Not assigned" : report.getOfficerID();

                    String resolved = report.getResolvedDate() == null
                            ? "Not resolved"
                            : report.getResolvedDate().toString();

                    javax.swing.JTextArea details = new javax.swing.JTextArea(
                            "Report ID: " + report.getReportID() + "\n"
                            + "Status: " + report.getStatus() + "\n"
                            + "Reason: " + report.getReason() + "\n"
                            + "Reported: " + report.getReportDate() + "\n"
                            + "Officer: " + officer + "\n"
                            + "Resolved: " + resolved
                    );
                    details.setEditable(false);
                    details.setBackground(listPanel.getBackground());
                    details.setBorder(javax.swing.BorderFactory.createEmptyBorder(
                            5, 15, 12, 5
                    ));

                    listPanel.add(details);
                    listPanel.add(new javax.swing.JSeparator());
                }
            }

        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Could not load reports: " + ex.getMessage(),
                    "Database error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
            frame.dispose();
            return;
        }

        frame.add(new javax.swing.JScrollPane(listPanel));
        frame.setSize(600, 500);
        frame.setLocationRelativeTo(this);
        frame.setVisible(true);
    }

    private void loadBody() {
        jPanel2.setLayout(new java.awt.FlowLayout(
                java.awt.FlowLayout.LEFT, 10, 10
        ));
        jPanel2.removeAll();

        loadBaggageCards();

        DashboardButtonCard registerCard
                = new DashboardButtonCard("Register Baggage", () -> RegisterBaggageFrame(currentPassenger));
        registerCard.setPreferredSize(new java.awt.Dimension(251, 292));
        jPanel2.add(registerCard);

        DashboardButtonCard viewReportscard
                = new DashboardButtonCard("View Reports", () -> ShowReports(currentPassenger));
        viewReportscard.setPreferredSize(new java.awt.Dimension(251, 292));
        jPanel2.add(viewReportscard);

        jPanel2.revalidate();
        jPanel2.repaint();
    }

    private void loadBaggageCards() {
        showAllPannel.removeAll();
        showAllPannel.setLayout(new java.awt.FlowLayout(
                java.awt.FlowLayout.LEFT, 10, 5
        ));
        try {
            java.util.List<Baggage> bags
                    = new BaggageDAO().findAllByPassengerID(
                            currentPassenger.getPassengerID()
                    );

            int count = Math.min(2, bags.size());

            for (int i = 0; i < count; i++) {
                Baggage bag = bags.get(i);

                PassengerDashboardButtonCard card
                        = new PassengerDashboardButtonCard(
                                "Track",
                                "View",
                                bag.getTagNumber(),
                                () -> {
                                    showTrackingHistory(bag);
                                },
                                () -> showBaggageDetails(bag)
                        );

                card.setPreferredSize(new java.awt.Dimension(251, 292));
                jPanel2.add(card);
            }

            if (bags.size() > 2) {
                javax.swing.JButton showAllButton
                        = new RoundedButton("Show All Baggage");

                showAllButton.setBackground(new java.awt.Color(0, 184, 144));

                showAllButton.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
                showAllButton.setForeground(new java.awt.Color(255, 255, 255));
                showAllButton.addActionListener(event -> {
                    // Implement later
                });

                showAllPannel.add(showAllButton);
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this, "Could not load baggage: " + ex.getMessage()
            );
        }

        showAllPannel.revalidate();
        showAllPannel.repaint();
        jPanel2.revalidate();
        jPanel2.repaint();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        header = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        ViewTextArea = new javax.swing.JTextArea();
        ButtonBar = new javax.swing.JPanel();
        showAllPannel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 34, 41));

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

        jPanel2.setBackground(new java.awt.Color(0, 34, 41));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 306, Short.MAX_VALUE)
        );

        ViewTextArea.setEditable(false);
        ViewTextArea.setBackground(new java.awt.Color(0, 34, 41));
        ViewTextArea.setColumns(20);
        ViewTextArea.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        ViewTextArea.setForeground(new java.awt.Color(255, 255, 255));
        ViewTextArea.setRows(5);
        ViewTextArea.setBorder(null);
        ViewTextArea.setMargin(new java.awt.Insets(6, 6, 6, 6));
        jScrollPane1.setViewportView(ViewTextArea);

        ButtonBar.setBackground(new java.awt.Color(0, 34, 41));

        javax.swing.GroupLayout ButtonBarLayout = new javax.swing.GroupLayout(ButtonBar);
        ButtonBar.setLayout(ButtonBarLayout);
        ButtonBarLayout.setHorizontalGroup(
            ButtonBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 8, Short.MAX_VALUE)
        );
        ButtonBarLayout.setVerticalGroup(
            ButtonBarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        showAllPannel.setBackground(new java.awt.Color(0, 34, 41));

        javax.swing.GroupLayout showAllPannelLayout = new javax.swing.GroupLayout(showAllPannel);
        showAllPannel.setLayout(showAllPannelLayout);
        showAllPannelLayout.setHorizontalGroup(
            showAllPannelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );
        showAllPannelLayout.setVerticalGroup(
            showAllPannelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 26, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(header, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1157, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(ButtonBar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(showAllPannel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(showAllPannel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ButtonBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 224, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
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
        //</editor-fold>

        /* Create and display the form */
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel ButtonBar;
    private javax.swing.JTextArea ViewTextArea;
    private javax.swing.JPanel header;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel showAllPannel;
    // End of variables declaration//GEN-END:variables
}
