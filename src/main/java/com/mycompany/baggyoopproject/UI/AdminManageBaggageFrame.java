package com.mycompany.baggyoopproject.UI;

import com.mycompany.baggyoopproject.Database.BaggageDAO;
import com.mycompany.baggyoopproject.Database.DatabaseConnection;
import java.awt.Color;
import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/** Administrator window for viewing and removing registered baggage. */
public class AdminManageBaggageFrame extends javax.swing.JFrame {

    private static final Color BACKGROUND = new Color(0, 34, 41);
    private static final Color HEADER_BACKGROUND = new Color(0, 110, 120);
    private final DefaultTableModel baggageModel = new DefaultTableModel(
            new Object[]{"Tag Number", "Passenger ID", "Weight", "Status", "Location", "Registered At"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    public AdminManageBaggageFrame() {
        initComponents();
        baggageTable.setModel(baggageModel);
        baggageTable.setRowHeight(32);
        baggageTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        baggageTable.setAutoCreateRowSorter(true);
        loadBaggage();
        setLocationRelativeTo(null);
    }

    private void loadBaggage() {
        baggageModel.setRowCount(0);
        String sql = """
            SELECT b.tagNumber, b.passengerID, b.weight, b.status,
                   l.locationCode, b.registeredAt
            FROM Baggage b
            LEFT JOIN Location l ON l.locationID = b.currentLocationID
            ORDER BY b.registeredAt DESC
            """;
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                baggageModel.addRow(new Object[]{
                    result.getString("tagNumber"),
                    result.getString("passengerID"),
                    result.getBigDecimal("weight"),
                    result.getString("status"),
                    result.getString("locationCode"),
                    result.getTimestamp("registeredAt")
                });
            }
        } catch (SQLException ex) {
            AlertFrame alert = new AlertFrame("Database error");
            alert.setLocationRelativeTo(this);
            alert.setVisible(true);
        }
    }

    private void removeSelectedBaggage() {
        int selectedRow = baggageTable.getSelectedRow();
        if (selectedRow < 0) {
            AlertFrame alert = new AlertFrame("Please select a baggage record");
            alert.setLocationRelativeTo(this);
            alert.setVisible(true);
            return;
        }
        int modelRow = baggageTable.convertRowIndexToModel(selectedRow);
        String tagNumber = baggageModel.getValueAt(modelRow, 0).toString();
        int answer = JOptionPane.showConfirmDialog(this,
                "Remove baggage " + tagNumber + "? Related tracking records, flight records, and lost baggage reports will also be deleted.",
                "Confirm baggage removal", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (answer != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            if (new BaggageDAO().deleteBaggage(tagNumber)) {
                AlertFrame alert = new AlertFrame("Baggage " + tagNumber + " removed");
                alert.setLocationRelativeTo(this);
                alert.setVisible(true);
                loadBaggage();
            }
        } catch (SQLException ex) {
            AlertFrame alert = new AlertFrame("Database error");
            alert.setLocationRelativeTo(this);
            alert.setVisible(true);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        contentPanel = new javax.swing.JPanel();
        headingLabel = new javax.swing.JLabel();
        subtitleLabel = new javax.swing.JLabel();
        baggageScrollPane = new javax.swing.JScrollPane();
        baggageTable = new javax.swing.JTable();
        removeButton = new RoundedButton("Remove Selected Baggage");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Manage Registered Baggage");
        contentPanel.setBackground(BACKGROUND);
        contentPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 22, 20, 22));
        headingLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        headingLabel.setForeground(Color.WHITE);
        headingLabel.setText("Manage Registered Baggage");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(190, 210, 213));
        subtitleLabel.setText("Review registered baggage and remove selected records.");
        baggageTable.setBackground(new Color(0, 52, 61));
        baggageTable.setForeground(Color.WHITE);
        baggageTable.setGridColor(new Color(35, 91, 98));
        baggageTable.setSelectionBackground(new Color(0, 110, 120));
        baggageTable.setSelectionForeground(Color.WHITE);
        baggageScrollPane.setBorder(javax.swing.BorderFactory.createLineBorder(new Color(35, 91, 98)));
        baggageScrollPane.getViewport().setBackground(new Color(0, 52, 61));
        baggageScrollPane.setViewportView(baggageTable);
        removeButton.setBackground(new Color(0, 184, 144));
        removeButton.setForeground(Color.WHITE);
        removeButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        removeButton.addActionListener(this::removeButtonActionPerformed);

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(headingLabel)
                    .addComponent(subtitleLabel)
                    .addComponent(baggageScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 1000, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, contentPanelLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(removeButton, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap()));
        contentPanelLayout.setVerticalGroup(contentPanelLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(headingLabel)
            .addGap(4, 4, 4)
            .addComponent(subtitleLabel)
            .addGap(16, 16, 16)
            .addComponent(baggageScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 480, Short.MAX_VALUE)
            .addGap(12, 12, 12)
            .addComponent(removeButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap());
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        setMinimumSize(new java.awt.Dimension(850, 520));
        setSize(1120, 680);
    }// </editor-fold>//GEN-END:initComponents

    private void removeButtonActionPerformed(java.awt.event.ActionEvent event) {
        removeSelectedBaggage();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable baggageTable;
    private javax.swing.JScrollPane baggageScrollPane;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JLabel headingLabel;
    private javax.swing.JButton removeButton;
    private javax.swing.JLabel subtitleLabel;
    // End of variables declaration//GEN-END:variables
}
