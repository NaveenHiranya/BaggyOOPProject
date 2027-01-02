package com.mycompany.baggyoopproject.UI;
//login form
//done

import com.mycompany.baggyoopproject.Database.PersonDAO;
import com.mycompany.baggyoopproject.Database.EmployeeDAO;
import com.mycompany.baggyoopproject.Database.PassengerDAO;
import java.awt.Dimension;
import javax.swing.JPanel;
import com.mycompany.baggyoopproject.Models.Person;
import com.mycompany.baggyoopproject.Models.Employee;
import com.mycompany.baggyoopproject.Models.Passenger;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import com.mycompany.baggyoopproject.Exceptions.InputValidation;
import com.mycompany.baggyoopproject.Exceptions.DBRecordException;

/**
 *
 * @author navee
 */
public class LoginForm extends javax.swing.JPanel {

    private final MainFrame mainFrame;

    public LoginForm(MainFrame mainFrame) {
        initComponents();
        setOpaque(false);
        this.mainFrame = mainFrame;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        PasswordLabel = new javax.swing.JLabel();
        UserNameTextField =  new RoundedTextField();
        UserNameLabel1 = new javax.swing.JLabel();
        PasswordField =  new RoundedPasswordField();
        RegisterBtn = new RoundedButton("Register");
        LoginBtn = new RoundedButton("Login");
        RegisterLabel = new javax.swing.JLabel();

        setBackground(new java.awt.Color(29, 60, 63));
        setForeground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Login");

        PasswordLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        PasswordLabel.setForeground(new java.awt.Color(255, 255, 255));
        PasswordLabel.setText("Password");

        UserNameTextField.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        UserNameLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        UserNameLabel1.setForeground(new java.awt.Color(255, 255, 255));
        UserNameLabel1.setText("User Name");

        PasswordField.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        PasswordField.addActionListener(this::PasswordFieldActionPerformed);

        RegisterBtn.setBackground(new java.awt.Color(0, 184, 144));
        RegisterBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        RegisterBtn.setForeground(new java.awt.Color(255, 255, 255));
        RegisterBtn.setText("Register");
        RegisterBtn.addActionListener(this::RegisterBtnActionPerformed);

        LoginBtn.setBackground(new java.awt.Color(0, 184, 144));
        LoginBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        LoginBtn.setForeground(new java.awt.Color(255, 255, 255));
        LoginBtn.setText("Login");
        LoginBtn.addActionListener(this::LoginBtnActionPerformed);

        RegisterLabel.setForeground(new java.awt.Color(255, 255, 255));
        RegisterLabel.setText("Haven't An account yet ?");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(RegisterLabel)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(RegisterBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(LoginBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(PasswordLabel, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(UserNameTextField, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(UserNameLabel1, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(PasswordField, javax.swing.GroupLayout.DEFAULT_SIZE, 388, Short.MAX_VALUE)))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(UserNameLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(UserNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(PasswordLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PasswordField, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(LoginBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(RegisterLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(RegisterBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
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
    private void PasswordFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PasswordFieldActionPerformed
    }//GEN-LAST:event_PasswordFieldActionPerformed
    //input validation (username and password)
    private void checkValues(String username, String password) throws InputValidation {

        if (username.isEmpty() && password.isEmpty()) {
            throw new InputValidation(
                    "Please enter values for username and password."
            );
        }

        if (username.isEmpty()) {
            throw new InputValidation(
                    "Please enter a username."
            );
        }

        if (password.isEmpty()) {
            throw new InputValidation(
                    "Please enter a password."
            );
        }
    }

    private void LoginBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoginBtnActionPerformed
        String username = UserNameTextField.getText().trim();
        String password = new String(PasswordField.getPassword());
        try {

            checkValues(username, password);

            Person person
                    = new PersonDAO().findPersonForLogin(username, password);

            if (person == null) {
                throw new InputValidation("Incorrect username or password.");
            }

            if ("Passenger".equalsIgnoreCase(person.getRole())) {

                Passenger passenger = new PassengerDAO()
                        .findByPersonID(person.getPersonID());

                if (passenger == null) {
                    throw new DBRecordException(
                            "No passenger record was found for this account."
                    );
                }

                mainFrame.showScreen("passengerdashboard", person, passenger);

            } else if ("Employee".equalsIgnoreCase(person.getRole())) {

                Employee employee = new EmployeeDAO()
                        .findByPersonID(person.getPersonID());

                if (employee == null) {
                    throw new DBRecordException(
                            "No employee record was found for this account."
                    );
                }

                mainFrame.showScreen("Employeedashboard", person, employee);

            } else {
                throw new DBRecordException(
                        "Unknown role: " + person.getRole()
                );
            }

        } catch (InputValidation e) {

            AlertFrame alert = new AlertFrame(e.getMessage());
            alert.setLocationRelativeTo(this);
            alert.setVisible(true);

        } catch(DBRecordException e){
            AlertFrame alert = new AlertFrame(e.getMessage());
            alert.setLocationRelativeTo(this);
            alert.setVisible(true);
        }
        catch (java.sql.SQLException ex) {
            AlertFrame alert = new AlertFrame("Database error");
            alert.setLocationRelativeTo(this);
            alert.setVisible(true);
        }

    }//GEN-LAST:event_LoginBtnActionPerformed

    private void RegisterBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegisterBtnActionPerformed
        mainFrame.showScreen("register");
    }//GEN-LAST:event_RegisterBtnActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton LoginBtn;
    private javax.swing.JPasswordField PasswordField;
    private javax.swing.JLabel PasswordLabel;
    private javax.swing.JButton RegisterBtn;
    private javax.swing.JLabel RegisterLabel;
    private javax.swing.JLabel UserNameLabel1;
    private javax.swing.JTextField UserNameTextField;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
