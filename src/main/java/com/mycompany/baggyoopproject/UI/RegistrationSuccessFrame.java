package com.mycompany.baggyoopproject.UI;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import javax.swing.JOptionPane;
import javax.swing.Timer;

/** Reusable success window for registration flows, with optional copyable reference text. */
public class RegistrationSuccessFrame extends javax.swing.JFrame {

    private String referenceValue;

    public RegistrationSuccessFrame(String heading, String message) {
        this(heading, message, null, null);
    }

    public RegistrationSuccessFrame(String heading, String message,
            String referenceLabel, String referenceValue) {
        initComponents();
        headingLabel.setText(heading);
        messageLabel.setText(message);
        this.referenceValue = referenceValue;
        boolean hasReference = referenceValue != null && !referenceValue.isBlank();
        referenceTitleLabel.setVisible(hasReference);
        referenceValueLabel.setVisible(hasReference);
        copyButton.setVisible(hasReference);
        if (hasReference) {
            referenceTitleLabel.setText(referenceLabel == null || referenceLabel.isBlank()
                    ? "Reference" : referenceLabel);
            referenceValueLabel.setText(referenceValue);
        }
        pack();
        setMinimumSize(new java.awt.Dimension(540, 270));
        setSize(640, hasReference ? 350 : 300);
        setLocationRelativeTo(null);
    }

    public static void show(Component owner, String heading, String message) {
        show(owner, heading, message, null, null);
    }

    public static void show(Component owner, String heading, String message,
            String referenceLabel, String referenceValue) {
        RegistrationSuccessFrame frame = new RegistrationSuccessFrame(
                heading, message, referenceLabel, referenceValue);
        frame.setLocationRelativeTo(owner);
        frame.setVisible(true);
    }

    private void copyReferenceValue() {
        try {
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(
                    new StringSelection(referenceValue), null);
            copyButton.setText("Copied");
            Timer timer = new Timer(1400, event -> copyButton.setText("Copy reference"));
            timer.setRepeats(false);
            timer.start();
        } catch (java.awt.HeadlessException | IllegalStateException | SecurityException ex) {
            JOptionPane.showMessageDialog(this, referenceValue,
                    "Registration reference", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void copyButtonActionPerformed(java.awt.event.ActionEvent event) {
        copyReferenceValue();
    }

    private void doneButtonActionPerformed(java.awt.event.ActionEvent event) {
        dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        contentPanel = new javax.swing.JPanel();
        cardPanel = new javax.swing.JPanel();
        headingLabel = new javax.swing.JLabel();
        messageLabel = new javax.swing.JLabel();
        referenceTitleLabel = new javax.swing.JLabel();
        referenceValueLabel = new javax.swing.JLabel();
        copyButton = new RoundedButton("Copy reference");
        doneButton = new RoundedButton("Done");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Registration Complete");
        contentPanel.setBackground(new Color(0, 34, 41));
        cardPanel.setBackground(new Color(0, 52, 61));
        cardPanel.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new Color(35, 91, 98)),
                javax.swing.BorderFactory.createEmptyBorder(24, 30, 24, 30)));
        headingLabel.setFont(new Font("Segoe UI", Font.BOLD, 25));
        headingLabel.setForeground(Color.WHITE);
        headingLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        headingLabel.setText("Registration successful");
        messageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        messageLabel.setForeground(new Color(190, 210, 213));
        messageLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        messageLabel.setText("Your registration details were saved.");
        referenceTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));
        referenceTitleLabel.setForeground(new Color(190, 210, 213));
        referenceTitleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        referenceTitleLabel.setText("Reference");
        referenceValueLabel.setBackground(new Color(0, 34, 41));
        referenceValueLabel.setFont(new Font("Segoe UI", Font.BOLD, 40));
        referenceValueLabel.setForeground(new Color(0, 230, 180));
        referenceValueLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        referenceValueLabel.setOpaque(true);
        referenceValueLabel.setText("BG10001");
        copyButton.setBackground(new Color(0, 184, 144));
        copyButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        copyButton.setForeground(Color.WHITE);
        copyButton.setText("Copy reference");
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
            .addComponent(referenceTitleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(referenceValueLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, cardPanelLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(doneButton, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(copyButton, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)));
        cardPanelLayout.setVerticalGroup(cardPanelLayout.createSequentialGroup()
            .addComponent(headingLabel)
            .addGap(8, 8, 8)
            .addComponent(messageLabel)
            .addGap(12, 12, 12)
            .addComponent(referenceTitleLabel)
            .addGap(5, 5, 5)
            .addComponent(referenceValueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(16, 16, 16)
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
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel cardPanel;
    private javax.swing.JButton copyButton;
    private javax.swing.JPanel contentPanel;
    private javax.swing.JButton doneButton;
    private javax.swing.JLabel headingLabel;
    private javax.swing.JLabel messageLabel;
    private javax.swing.JLabel referenceTitleLabel;
    private javax.swing.JLabel referenceValueLabel;
    // End of variables declaration//GEN-END:variables
}
