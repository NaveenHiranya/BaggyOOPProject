package com.mycompany.baggyoopproject.UI;

import com.mycompany.baggyoopproject.Models.Person;
import com.mycompany.baggyoopproject.Database.BaggageDAO;
import com.mycompany.baggyoopproject.Models.Baggage;
import com.mycompany.baggyoopproject.Models.Passenger;
import com.mycompany.baggyoopproject.Database.TrackingRecordDAO;
import com.mycompany.baggyoopproject.Models.TrackingRecord;
import com.mycompany.baggyoopproject.Database.LostBaggageReportDAO;
import com.mycompany.baggyoopproject.Models.LostBaggageReport;
import com.mycompany.baggyoopproject.Database.PassengerDAO;

/**
 *
 * @author navee
 */
public class PassengerDashboard extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PassengerDashboard.class.getName());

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
        showTrackingHistory(bag, ViewTextArea, this);
    }

    private void showTrackingHistory(
            Baggage bag,
            javax.swing.JTextArea target,
            java.awt.Component dialogParent
    ) {
        try {
            java.util.List<TrackingRecord> records
                    = new TrackingRecordDAO()
                            .findByBaggageTag(bag.getTagNumber());

            StringBuilder history = new StringBuilder();

            if (records.isEmpty()) {
                target.setText("TRACKING HISTORY\n"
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
            target.setText(history.toString());

        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    dialogParent,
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
        showBaggageDetails(bag, ViewTextArea, ButtonBar, this, true);
    }

    private void showBaggageDetails(
            Baggage bag,
            javax.swing.JTextArea target,
            javax.swing.JPanel actionBar,
            java.awt.Component dialogParent,
            boolean showReportButton
    ) {
        showBaggageDetails(bag, target, actionBar, dialogParent, showReportButton, () -> { });
    }

    private void showBaggageDetails(
            Baggage bag,
            javax.swing.JTextArea target,
            javax.swing.JPanel actionBar,
            java.awt.Component dialogParent,
            boolean showReportButton,
            Runnable afterRemoval
    ) {
        target.setText(
                "Tag: " + bag.getTagNumber() + System.lineSeparator()
                + "Passenger ID: " + bag.getPassengerID() + System.lineSeparator()
                + "Weight: " + bag.getWeight() + " kg" + System.lineSeparator()
                + "Status: " + bag.getStatus() + System.lineSeparator()
                + "Location: " + bag.getLocationCode()
        );

        actionBar.removeAll();
        actionBar.setLayout(new java.awt.FlowLayout(
                java.awt.FlowLayout.LEFT, 10, 5
        ));

        if (showReportButton) {
            javax.swing.JButton reportButton = new RoundedButton("Report");
            reportButton.setBackground(new java.awt.Color(0, 184, 144));
            reportButton.setFont(new java.awt.Font("Segoe UI", 1, 14));
            reportButton.setForeground(new java.awt.Color(255, 255, 255));
            reportButton.addActionListener(event -> reportLostBaggage(bag));
            actionBar.add(reportButton);
        }

        javax.swing.JButton removeButton = new RoundedButton("Remove");
        removeButton.setBackground(new java.awt.Color(0, 184, 144));
        removeButton.setFont(new java.awt.Font("Segoe UI", 1, 14));
        removeButton.setForeground(new java.awt.Color(255, 255, 255));
        removeButton.addActionListener(event -> removeBaggage(
                bag,
                dialogParent,
                () -> {
                    target.setText("");
                    actionBar.removeAll();
                    actionBar.revalidate();
                    actionBar.repaint();
                    afterRemoval.run();
                }
        ));

        actionBar.add(removeButton);
        actionBar.revalidate();
        actionBar.repaint();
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
                    null, // Keep unassigned until an employee takes ownership of the report.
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
        removeBaggage(bag, this, () -> {
            ViewTextArea.setText("");
            loadBaggageCards();
        });
    }

    private void removeBaggage(
            Baggage bag,
            java.awt.Component dialogParent,
            Runnable afterRemoval
    ) {
        int answer = javax.swing.JOptionPane.showConfirmDialog(
                dialogParent,
                "Remove baggage " + bag.getTagNumber() + "?",
                "Confirm removal",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (answer != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (new BaggageDAO().deleteBaggage(bag.getTagNumber())) {
                afterRemoval.run();
                javax.swing.JOptionPane.showMessageDialog(
                        dialogParent, "Baggage removed."
                );
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    dialogParent, "Could not remove baggage: " + ex.getMessage()
            );
        }
    }

    public void showAllBaggages(Person person) {
        javax.swing.JFrame frame = new javax.swing.JFrame("All Baggage");
        frame.setDefaultCloseOperation(javax.swing.JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(900, 700);
        frame.setLocationRelativeTo(this);

        java.awt.Color background = new java.awt.Color(0, 34, 41);
        javax.swing.JPanel content = new javax.swing.JPanel(new java.awt.BorderLayout(12, 12));
        content.setBackground(background);
        content.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 16, 16));

        javax.swing.JLabel heading = new javax.swing.JLabel("All Baggage");
        heading.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        heading.setForeground(java.awt.Color.WHITE);
        content.add(heading, java.awt.BorderLayout.NORTH);

        javax.swing.JPanel cardsPanel = new javax.swing.JPanel(
                new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 12, 12)
        );
        cardsPanel.setBackground(background);

        javax.swing.JScrollPane cardsScrollPane = new javax.swing.JScrollPane(cardsPanel);
        cardsScrollPane.setBorder(null);
        cardsScrollPane.getViewport().setBackground(background);
        content.add(cardsScrollPane, java.awt.BorderLayout.CENTER);

        javax.swing.JPanel detailsPanel = new javax.swing.JPanel(new java.awt.BorderLayout(8, 8));
        detailsPanel.setBackground(background);
        javax.swing.JTextArea detailsArea = new javax.swing.JTextArea(6, 40);
        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        detailsArea.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        detailsArea.setBackground(background);
        detailsArea.setForeground(java.awt.Color.WHITE);
        detailsArea.setText("Choose Track or View on a baggage card to see its details.");
        javax.swing.JPanel actionBar = new javax.swing.JPanel(
                new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 4)
        );
        actionBar.setBackground(background);
        detailsPanel.add(new javax.swing.JScrollPane(detailsArea), java.awt.BorderLayout.CENTER);
        detailsPanel.add(actionBar, java.awt.BorderLayout.SOUTH);
        content.add(detailsPanel, java.awt.BorderLayout.SOUTH);

        try {
            Passenger passenger = new PassengerDAO().findByPersonID(person.getPassengerID());
            if (passenger == null) {
                javax.swing.JOptionPane.showMessageDialog(
                        this,
                        "Passenger profile not found.",
                        "Baggage error",
                        javax.swing.JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            java.util.List<Baggage> bags = new BaggageDAO()
                    .findAllByPassengerID(passenger.getPassengerID());

            if (bags.isEmpty()) {
                javax.swing.JLabel emptyLabel = new javax.swing.JLabel(
                        "No baggage has been registered yet."
                );
                emptyLabel.setForeground(java.awt.Color.WHITE);
                cardsPanel.add(emptyLabel);
            } else {
                for (Baggage bag : bags) {
                    PassengerDashboardButtonCard[] cardHolder =
                            new PassengerDashboardButtonCard[1];
                    cardHolder[0] = new PassengerDashboardButtonCard(
                            "Track",
                            "View",
                            bag.getTagNumber(),
                            () -> {
                                actionBar.removeAll();
                                actionBar.revalidate();
                                actionBar.repaint();
                                showTrackingHistory(bag, detailsArea, frame);
                            },
                            () -> showBaggageDetails(
                                    bag,
                                    detailsArea,
                                    actionBar,
                                    frame,
                                    false,
                                    () -> {
                                        cardsPanel.remove(cardHolder[0]);
                                        cardsPanel.revalidate();
                                        cardsPanel.repaint();
                                    }
                            )
                    );
                    PassengerDashboardButtonCard card = cardHolder[0];
                    card.setPreferredSize(new java.awt.Dimension(251, 292));
                    cardsPanel.add(card);
                }
            }
        } catch (java.sql.SQLException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Could not load baggage: " + ex.getMessage(),
                    "Database error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        frame.setContentPane(content);
        frame.setVisible(true);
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
        frame.setSize(820, 640);
        frame.setMinimumSize(new java.awt.Dimension(650, 480));
        frame.setLocationRelativeTo(this);

        java.awt.Color background = new java.awt.Color(0, 34, 41);
        java.awt.Color cardBackground = new java.awt.Color(0, 52, 61);

        javax.swing.JPanel content = new javax.swing.JPanel(new java.awt.BorderLayout(0, 16));
        content.setBackground(background);
        content.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 22, 20, 22));

        javax.swing.JPanel headingPanel = new javax.swing.JPanel(
                new java.awt.GridLayout(2, 1, 0, 4)
        );
        headingPanel.setOpaque(false);
        javax.swing.JLabel heading = new javax.swing.JLabel("Lost Baggage Reports");
        heading.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        heading.setForeground(java.awt.Color.WHITE);
        javax.swing.JLabel subtitle = new javax.swing.JLabel(
                "Review the status and details of your submitted reports."
        );
        subtitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        subtitle.setForeground(new java.awt.Color(190, 210, 213));
        headingPanel.add(heading);
        headingPanel.add(subtitle);
        content.add(headingPanel, java.awt.BorderLayout.NORTH);

        javax.swing.JPanel listPanel = new javax.swing.JPanel();
        listPanel.setLayout(new javax.swing.BoxLayout(listPanel, javax.swing.BoxLayout.Y_AXIS));
        listPanel.setBackground(background);
        listPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(2, 2, 2, 2));

        try {
            java.util.List<LostBaggageReport> reports
                    = new LostBaggageReportDAO().findByPassengerID(
                            currentPassenger.getPassengerID()
                    );

            if (reports.isEmpty()) {
                javax.swing.JPanel emptyPanel = new javax.swing.JPanel(
                        new java.awt.GridBagLayout()
                );
                emptyPanel.setBackground(cardBackground);
                emptyPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(30, 20, 30, 20));
                javax.swing.JLabel emptyLabel = new javax.swing.JLabel(
                        "You have no lost baggage reports yet."
                );
                emptyLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 16));
                emptyLabel.setForeground(java.awt.Color.WHITE);
                emptyPanel.add(emptyLabel);
                emptyPanel.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
                listPanel.add(emptyPanel);
            } else {
                for (LostBaggageReport report : reports) {
                    String officer = report.getOfficerID() == null
                            ? "Unassigned" : report.getOfficerID();

                    String resolved = report.getResolvedDate() == null
                            ? "Pending"
                            : report.getResolvedDate().toString();

                    javax.swing.JPanel reportCard = new javax.swing.JPanel(
                            new java.awt.BorderLayout(0, 12)
                    );
                    reportCard.setBackground(cardBackground);
                    reportCard.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                            javax.swing.BorderFactory.createLineBorder(
                                    new java.awt.Color(35, 91, 98)
                            ),
                            javax.swing.BorderFactory.createEmptyBorder(15, 17, 15, 17)
                    ));
                    reportCard.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
                    reportCard.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 230));

                    javax.swing.JPanel cardHeading = new javax.swing.JPanel(
                            new java.awt.BorderLayout(12, 0)
                    );
                    cardHeading.setOpaque(false);
                    javax.swing.JLabel baggageLabel = new javax.swing.JLabel(
                            "Baggage " + report.getTagNumber()
                    );
                    baggageLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 17));
                    baggageLabel.setForeground(java.awt.Color.WHITE);

                    String statusText = report.getStatus() == null
                            ? "Unknown" : report.getStatus();
                    javax.swing.JLabel statusLabel = new javax.swing.JLabel(statusText);
                    statusLabel.setOpaque(true);
                    statusLabel.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
                    statusLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
                    statusLabel.setForeground(java.awt.Color.WHITE);
                    statusLabel.setBackground("Resolved".equalsIgnoreCase(statusText)
                            ? new java.awt.Color(0, 135, 105) : new java.awt.Color(168, 104, 25));
                    cardHeading.add(baggageLabel, java.awt.BorderLayout.WEST);
                    cardHeading.add(statusLabel, java.awt.BorderLayout.EAST);
                    reportCard.add(cardHeading, java.awt.BorderLayout.NORTH);

                    javax.swing.JPanel details = new javax.swing.JPanel(
                            new java.awt.GridLayout(2, 2, 14, 8)
                    );
                    details.setOpaque(false);
                    details.add(createReportInfoLabel("Report ID", report.getReportID()));
                    details.add(createReportInfoLabel("Reported", report.getReportDate() == null
                            ? "Date unavailable" : report.getReportDate().toString()));
                    details.add(createReportInfoLabel("Assigned officer", officer));
                    details.add(createReportInfoLabel("Resolved", resolved));
                    reportCard.add(details, java.awt.BorderLayout.CENTER);

                    javax.swing.JTextArea reason = new javax.swing.JTextArea(
                            "Reason: " + (report.getReason() == null
                                    ? "No reason provided" : report.getReason())
                    );
                    reason.setEditable(false);
                    reason.setLineWrap(true);
                    reason.setWrapStyleWord(true);
                    reason.setRows(2);
                    reason.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
                    reason.setForeground(new java.awt.Color(215, 230, 232));
                    reason.setBackground(cardBackground);
                    reason.setBorder(javax.swing.BorderFactory.createEmptyBorder(2, 0, 0, 0));
                    reportCard.add(reason, java.awt.BorderLayout.SOUTH);

                    listPanel.add(reportCard);
                    listPanel.add(javax.swing.Box.createVerticalStrut(12));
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

        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(listPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(background);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        content.add(scrollPane, java.awt.BorderLayout.CENTER);
        frame.setContentPane(content);
        frame.setVisible(true);
    }

    private javax.swing.JPanel createReportInfoLabel(String label, String value) {
        javax.swing.JPanel info = new javax.swing.JPanel(
                new java.awt.GridLayout(2, 1, 0, 2)
        );
        info.setOpaque(false);
        javax.swing.JLabel name = new javax.swing.JLabel(label.toUpperCase());
        name.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 10));
        name.setForeground(new java.awt.Color(145, 181, 185));
        javax.swing.JLabel text = new javax.swing.JLabel(value == null ? "Unavailable" : value);
        text.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        text.setForeground(java.awt.Color.WHITE);
        info.add(name);
        info.add(text);
        return info;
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

                showAllButton.setFont(new java.awt.Font("Segoe UI", 1, 14));
                showAllButton.setForeground(new java.awt.Color(255, 255, 255));
                showAllButton.addActionListener(event -> showAllBaggages(currentPerson));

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
        ViewTextArea.setFont(new java.awt.Font("Segoe UI", 1, 18));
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
    private javax.swing.JPanel ButtonBar;
    private javax.swing.JTextArea ViewTextArea;
    private javax.swing.JPanel header;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel showAllPannel;
    // End of variables declaration//GEN-END:variables
}
