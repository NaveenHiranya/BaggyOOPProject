package com.mycompany.baggyoopproject.UI;

import com.mycompany.baggyoopproject.Models.Passenger;
import java.awt.BorderLayout;
import java.awt.image.BufferedImage;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import java.util.Map;

/**
 *
 * @author navee
 */
public class PassengerBaggageRegisterFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PassengerBaggageRegisterFrame.class.getName());

    public PassengerBaggageRegisterFrame(Passenger passenger) {
        initComponents();
        loadBody(passenger);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        PassengerID = new javax.swing.JLabel();
        QrcodePannel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(29, 60, 63));

        PassengerID.setFont(new java.awt.Font("Segoe UI", 1, 14));
        PassengerID.setForeground(new java.awt.Color(255, 255, 255));
        PassengerID.setText("PassengerID: ");

        QrcodePannel.setBackground(new java.awt.Color(29, 60, 63));

        javax.swing.GroupLayout QrcodePannelLayout = new javax.swing.GroupLayout(QrcodePannel);
        QrcodePannel.setLayout(QrcodePannelLayout);
        QrcodePannelLayout.setHorizontalGroup(
            QrcodePannelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        QrcodePannelLayout.setVerticalGroup(
            QrcodePannelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 197, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(QrcodePannel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(89, 89, 89)
                .addComponent(PassengerID)
                .addContainerGap(182, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(QrcodePannel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(PassengerID)
                .addContainerGap(89, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private BufferedImage createQRCode(String value, int width, int height)
            throws Exception {

        Map<EncodeHintType, Object> hints = new java.util.HashMap<>();
        hints.put(EncodeHintType.MARGIN, 1);

        BitMatrix matrix = new MultiFormatWriter().encode(
                value,
                BarcodeFormat.QR_CODE,
                width,
                height,
                hints
        );

        return MatrixToImageWriter.toBufferedImage(matrix);
    }

    public void loadBody(Passenger passenger) {
        String passengerID = passenger.getPassengerID();

        PassengerID.setText("Passenger ID: " + passengerID);

        try {
            BufferedImage qrImage = createQRCode(passengerID, 250, 250);

            javax.swing.JLabel qrLabel
                    = new javax.swing.JLabel(new javax.swing.ImageIcon(qrImage));

            QrcodePannel.removeAll();
            QrcodePannel.setLayout(new BorderLayout());
            QrcodePannel.add(qrLabel, BorderLayout.CENTER);
            QrcodePannel.revalidate();
            QrcodePannel.repaint();

        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Could not create passenger QR code: " + ex.getMessage(),     //Work: Qr code exception handling
                    "QR code error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }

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
    private javax.swing.JLabel PassengerID;
    private javax.swing.JPanel QrcodePannel;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
