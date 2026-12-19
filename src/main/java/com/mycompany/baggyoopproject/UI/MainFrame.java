package com.mycompany.baggyoopproject.UI;

import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JPanel;
import com.mycompany.baggyoopproject.Models.Person;
import com.mycompany.baggyoopproject.Models.Employee;
import com.mycompany.baggyoopproject.Models.Passenger;

/**
 *
 * @author navee
 */
public final class MainFrame extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainFrame.class.getName());

    public MainFrame() {
        initComponents();
        loadHeader();
        showScreen("login");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        MainPannel = new javax.swing.JPanel();
        header = new javax.swing.JPanel();
        Body = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new java.awt.GridLayout(1, 0));

        MainPannel.setBackground(new java.awt.Color(0, 34, 41));
        MainPannel.setPreferredSize(new java.awt.Dimension(1141, 642));

        header.setBackground(new java.awt.Color(0, 110, 120));

        javax.swing.GroupLayout headerLayout = new javax.swing.GroupLayout(header);
        header.setLayout(headerLayout);
        headerLayout.setHorizontalGroup(
            headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1141, Short.MAX_VALUE)
        );
        headerLayout.setVerticalGroup(
            headerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 62, Short.MAX_VALUE)
        );

        Body.setBackground(new java.awt.Color(0, 34, 41));

        javax.swing.GroupLayout BodyLayout = new javax.swing.GroupLayout(Body);
        Body.setLayout(BodyLayout);
        BodyLayout.setHorizontalGroup(
            BodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        BodyLayout.setVerticalGroup(
            BodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 568, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout MainPannelLayout = new javax.swing.GroupLayout(MainPannel);
        MainPannel.setLayout(MainPannelLayout);
        MainPannelLayout.setHorizontalGroup(
            MainPannelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(header, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(MainPannelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Body, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        MainPannelLayout.setVerticalGroup(
            MainPannelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MainPannelLayout.createSequentialGroup()
                .addComponent(header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Body, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(MainPannel);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void loadHeader() {
        header.setLayout(new java.awt.BorderLayout());
        header.removeAll();
        header.add(new HeaderPannel("Register/login"), java.awt.BorderLayout.CENTER);
        header.revalidate();
        header.repaint();
    }

    public void showScreen(String screenName) {
        JPanel screen;

        switch (screenName.toLowerCase()) {
            case "login":
                screen = new LoginForm(this);
                screen.setPreferredSize(new java.awt.Dimension(410, 395)); 
                break;

            case "register":
                screen = new RegisterForm(this);
                screen.setPreferredSize(new java.awt.Dimension(393, 603)); // use your RegisterForm size
                break;

            default:
                throw new IllegalArgumentException(
                        "Unknown screen: " + screenName
                );
        }

        Body.setLayout(new java.awt.GridBagLayout());
        Body.removeAll();
        Body.add(screen);
        Body.revalidate();
        Body.repaint();
    }

    public void showScreen(String screenName, Person person) {
        if ("passengerregister".equalsIgnoreCase(screenName)) {
            JPanel screen = new PassengerForm(this, person);
            screen.setPreferredSize(new Dimension(391, 561));
            displayScreen(screen);

        }  else if ("Employeeregister".equalsIgnoreCase(screenName)) {

            JPanel screen = new EmployeeForm(this, person);
            screen.setPreferredSize(new Dimension(391, 561));
            displayScreen(screen);

        }  else {
            throw new IllegalArgumentException(
                    "Unknown screen: " + screenName
            );
        }
    }

    public void showScreen(String screenName, Person person, Employee employee){
        if ("Employeedashboard".equalsIgnoreCase(screenName)) {
            EmployeeDashboard dashboard = new EmployeeDashboard(person, employee);
            dashboard.setLocationRelativeTo(this);
            dashboard.setVisible(true);
            this.dispose();
        }
    }

    public void showScreen(String screenName, Person person, Passenger passenger){
        if ("passengerdashboard".equalsIgnoreCase(screenName)) {
            PassengerDashboard dashboard = new PassengerDashboard(person, passenger);
            dashboard.setLocationRelativeTo(this);
            dashboard.setVisible(true);
            this.dispose();

        }
    }

    private void displayScreen(JPanel screen) {
        Body.setLayout(new java.awt.GridBagLayout());
        Body.removeAll();
        Body.add(screen);
        Body.revalidate();
        Body.repaint();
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
        java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Body;
    private javax.swing.JPanel MainPannel;
    private javax.swing.JPanel header;
    // End of variables declaration//GEN-END:variables
}
