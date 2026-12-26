package com.mycompany.baggyoopproject.UI;
//done
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
/**
 *
 * @author navee
 */
public class DashboardButtonCard extends javax.swing.JPanel {

    public DashboardButtonCard(String buttonName, Runnable activity) {
        initComponents();
        setOpaque(false); //disable fill it's defaut color
        cardActivity(buttonName, activity); //reusable btn (name and action sent as an parameters)
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        CardBtn = new RoundedButton("");
        jLabel2 = new javax.swing.JLabel();

        setBackground(new java.awt.Color(29, 60, 63));

        CardBtn.setBackground(new java.awt.Color(0, 255, 228));
        CardBtn.setFont(new java.awt.Font("Segoe UI", 1, 14));
        CardBtn.setText("Data not loaded");
        CardBtn.addActionListener(this::CardBtnActionPerformed);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Untitled-3.png")));
        jLabel2.setText("jLabel2");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(CardBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 239, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(CardBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36))
        );
    }// </editor-fold>//GEN-END:initComponents
    //rounded corner 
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
    private void CardBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CardBtnActionPerformed
    }//GEN-LAST:event_CardBtnActionPerformed

    public void cardActivity(String buttonName, Runnable activity){
        CardBtn.setText(buttonName);
        CardBtn.addActionListener(event -> activity.run());
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CardBtn;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
