package com.mycompany.baggyoopproject.UI;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
/**
 *
 * @author navee
 */
public class PassengerDashboardButtonCard extends javax.swing.JPanel {

    public PassengerDashboardButtonCard(String button1Name, String button2Name, String TagNumber, Runnable activity1, Runnable activity2) {
        initComponents();
        setOpaque(false);
        cardActivity(button1Name, button2Name, TagNumber, activity1, activity2);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        CardBtn2 = new RoundedButton("");
        CardBtn1 = new RoundedButton("");
        BaggageTagNumber = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(29, 60, 63));

        CardBtn2.setBackground(new java.awt.Color(0, 255, 228));
        CardBtn2.setFont(new java.awt.Font("Segoe UI", 1, 14));
        CardBtn2.setText("Data not loaded");
        CardBtn2.addActionListener(this::CardBtn2ActionPerformed);

        CardBtn1.setBackground(new java.awt.Color(0, 255, 228));
        CardBtn1.setFont(new java.awt.Font("Segoe UI", 1, 14));
        CardBtn1.setText("Data not loaded");
        CardBtn1.addActionListener(this::CardBtn1ActionPerformed);

        BaggageTagNumber.setFont(new java.awt.Font("Segoe UI", 1, 14));
        BaggageTagNumber.setForeground(new java.awt.Color(255, 255, 255));
        BaggageTagNumber.setText("Tag Number");
        BaggageTagNumber.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/UI/baggage3 1.png")));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 20, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(CardBtn2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(CardBtn1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(BaggageTagNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(BaggageTagNumber, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(CardBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(CardBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );
    }// </editor-fold>//GEN-END:initComponents
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
        g2.dispose();
    }
    private void CardBtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CardBtn2ActionPerformed
    }//GEN-LAST:event_CardBtn2ActionPerformed

    private void CardBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CardBtn1ActionPerformed
    }//GEN-LAST:event_CardBtn1ActionPerformed

    public void cardActivity(String button1Name, String button2Name, String tagNumber, Runnable activity1, Runnable activity2){
        CardBtn1.setText(button1Name);
        CardBtn2.setText(button2Name);
        BaggageTagNumber.setText(tagNumber);
        CardBtn1.addActionListener(event -> activity1.run());
        CardBtn2.addActionListener(event -> activity2.run());
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel BaggageTagNumber;
    private javax.swing.JButton CardBtn1;
    private javax.swing.JButton CardBtn2;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
