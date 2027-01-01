package com.mycompany.baggyoopproject.UI;

import java.awt.Color;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import javax.swing.JOptionPane;
import javax.swing.Timer;

/** Shows the tag number generated after baggage registration succeeds. */
public class BaggageRegistrationSuccessFrame extends javax.swing.JFrame {

    private final String tagNumber;

    public BaggageRegistrationSuccessFrame(String tagNumber) {
        this.tagNumber = tagNumber;
        initComponents();
        tagNumberLabel.setText(tagNumber);
        setLocationRelativeTo(null);
    }

    private void copyTagNumber() {
        try {
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(
                    new StringSelection(tagNumber), null);
            copyButton.setText("Copied");
            Timer timer = new Timer(1400, event -> copyButton.setText("Copy tag number"));
            timer.setRepeats(false);
            timer.start();
        } catch (java.awt.HeadlessException | IllegalStateException | SecurityException ex) {
            JOptionPane.showMessageDialog(this, "Tag number: " + tagNumber,
                    "Baggage registered", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        contentPanel = new javax.swing.JPanel();
        cardPanel = new javax.swing.JPanel();
        headingLabel = new javax.swing.JLabel();
        messageLabel = new javax.swing.JLabel();
        tagNumberLabel = new javax.swing.JLabel();
        copyButton = new RoundedButton("Copy tag number");
        doneButton = new RoundedButton("Done");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Baggage Registered");
        contentPanel.setBackground(new Color(0, 34, 41));
        cardPanel.setBackground(new Color(0, 52, 61));
        cardPanel.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new Color(35, 91, 98)),
                javax.swing.BorderFactory.createEmptyBorder(24, 30, 24, 30)));
        headingLabel.setFont(new Font("Segoe UI", Font.BOLD, 25));
        headingLabel.setForeground(Color.WHITE);
        headingLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        headingLabel.setText("Baggage registered successfully");
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        messageLabel.setForeground(new Color(190, 210, 213));
        messageLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        messageLabel.setText("Save this tag number for baggage tracking.");
        tagNumberLabel.setBackground(new Color(0, 34, 41));
        tagNumberLabel.setFont(new Font("Segoe UI", Font.BOLD, 40));
        tagNumberLabel.setForeground(new Color(0, 230, 180));
        tagNumberLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        tagNumberLabel.setOpaque(true);
        tagNumberLabel.setText("BG10001");
        copyButton.setBackground(new Color(0, 184, 144));
        copyButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        copyButton.setForeground(Color.WHITE);
        copyButton.setText("Copy tag number");
        copyButton.addActionListener(this::copyButtonActionPerformed);
        doneButton.setBackground(new Color(35, 91, 98));
        doneButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        doneButton.setForeground(Color.WHITE);
        doneButton.setText("Done");
        doneButton.addActionListener(this::doneButtonActionPerformed);

        javax.swing.GroupLayout cardPanelLayout = new javax.swing.GroupLayout(cardPanel);
        cardPanel.setLayout(cardPanelLayout);
        cardPanelLayout.setHorizontalGroup(cardPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(headingLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
            .addComponent(messageLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tagNumberLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, cardPanelLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(doneButton, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(copyButton, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)));
        cardPanelLayout.setVerticalGroup(cardPanelLayout.createSequentialGroup()
            .addComponent(headingLabel)
            .addGap(8, 8, 8)
            .addComponent(messageLabel)
            .addGap(18, 18, 18)
            .addComponent(tagNumberLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(20, 20, 20)
            .addGroup(cardPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(doneButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(copyButton, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)));

        javax.swing.GroupLayout contentPanelLayout = new javax.swing.GroupLayout(contentPanel);
        contentPanel.setLayout(contentPanelLayout);
        contentPanelLayout.setHorizontalGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(cardPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(24, 24, 24)));
        contentPanelLayout.setVerticalGroup(contentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentPanelLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(cardPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(24, 24, 24)));
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(contentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        setResizable(false);
        setSize(640, 330);
    }// </editor-fold>//GEN-END:initComponents

    private void copyButtonActionPerformed(java.awt.event.ActionEvent event) {
        copyTagNumber();
    }

    private void doneButtonActionPerformed(java.awt.event.ActionEvent event) {
        dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel cardPanel;
    private javax.swing.JButton copyButton;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JButton doneButton;
    private javax.swing.JLabel headingLabel;
    private javax.swing.JLabel messageLabel;
    private javax.swing.JLabel tagNumberLabel;
    // End of variables declaration//GEN-END:variables
}
