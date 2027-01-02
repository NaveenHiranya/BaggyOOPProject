package com.mycompany.baggyoopproject.UI;
//done
import com.mycompany.baggyoopproject.Database.PersonIDGenerator;
import com.mycompany.baggyoopproject.Database.PersonDAO;
import com.mycompany.baggyoopproject.Models.Person;
import com.mycompany.baggyoopproject.Models.Employee;
import com.mycompany.baggyoopproject.Models.Passenger;
import com.mycompany.baggyoopproject.Exceptions.InputValidation;
import java.awt.Dimension;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/**
 *
 * @author navee
 */
public class RegisterForm extends javax.swing.JPanel {

    private final MainFrame mainFrame;

    public RegisterForm(MainFrame mainFrame) {
        initComponents();
        setOpaque(false);
        this.mainFrame = mainFrame;
    }

    boolean EmpAuthenticationVar = false;

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        RoleRadioGroup = new javax.swing.ButtonGroup();
        RegisterLabel = new javax.swing.JLabel();
        FirstNameLabel = new javax.swing.JLabel();
        LastNameTextField =  new RoundedTextField();
        LastNameLabel = new javax.swing.JLabel();
        AddressTextField = new RoundedTextField();
        AddressLabel = new javax.swing.JLabel();
        FirstNameTextField =  new RoundedTextField();
        FirstNameLabel2 = new javax.swing.JLabel();
        EmployeeRadioButton = new javax.swing.JRadioButton();
        PassengerRadioButton = new javax.swing.JRadioButton();
        ContactNumberLabel = new javax.swing.JLabel();
        UserNameLabel = new javax.swing.JLabel();
        ContactNumberTextField = new RoundedTextField();
        PasswordLabel = new javax.swing.JLabel();
        RegisterBtn = new RoundedButton("Register");
        ErrorShowLabel = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new RoundedButton("Login");
        PasswordField =  new RoundedPasswordField();
        UserNameTextField = new RoundedTextField();

        setBackground(new java.awt.Color(29, 60, 63));
        setForeground(new java.awt.Color(255, 255, 255));

        RegisterLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        RegisterLabel.setForeground(new java.awt.Color(255, 255, 255));
        RegisterLabel.setText("Register");

        FirstNameLabel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        FirstNameLabel.setForeground(new java.awt.Color(255, 255, 255));
        FirstNameLabel.setText("First Name");

        LastNameTextField.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        LastNameLabel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        LastNameLabel.setForeground(new java.awt.Color(255, 255, 255));
        LastNameLabel.setText("Last Name");

        AddressTextField.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        AddressTextField.setBorder(null);
        AddressTextField.addActionListener(this::AddressTextFieldActionPerformed);

        AddressLabel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        AddressLabel.setForeground(new java.awt.Color(255, 255, 255));
        AddressLabel.setText("Address");

        FirstNameTextField.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        FirstNameLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        FirstNameLabel2.setForeground(new java.awt.Color(255, 255, 255));
        FirstNameLabel2.setText("Role:");

        EmployeeRadioButton.setBackground(new java.awt.Color(29, 60, 63));
        RoleRadioGroup.add(EmployeeRadioButton);
        EmployeeRadioButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        EmployeeRadioButton.setForeground(new java.awt.Color(255, 255, 255));
        EmployeeRadioButton.setText("Employee");

        PassengerRadioButton.setBackground(new java.awt.Color(29, 60, 63));
        RoleRadioGroup.add(PassengerRadioButton);
        PassengerRadioButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        PassengerRadioButton.setForeground(new java.awt.Color(255, 255, 255));
        PassengerRadioButton.setText("Passenger");

        ContactNumberLabel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        ContactNumberLabel.setForeground(new java.awt.Color(255, 255, 255));
        ContactNumberLabel.setText("Contact Number");

        UserNameLabel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        UserNameLabel.setForeground(new java.awt.Color(255, 255, 255));
        UserNameLabel.setText("User Name");

        ContactNumberTextField.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        ContactNumberTextField.setPreferredSize(new java.awt.Dimension(90, 22));

        PasswordLabel.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        PasswordLabel.setForeground(new java.awt.Color(255, 255, 255));
        PasswordLabel.setText("Password");

        RegisterBtn.setBackground(new java.awt.Color(0, 184, 144));
        RegisterBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        RegisterBtn.setForeground(new java.awt.Color(255, 255, 255));
        RegisterBtn.setText("Register");
        RegisterBtn.addActionListener(this::RegisterBtnActionPerformed);

        ErrorShowLabel.setBackground(new java.awt.Color(255, 255, 255));
        ErrorShowLabel.setForeground(new java.awt.Color(255, 255, 255));
        ErrorShowLabel.setText("None");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Have an account ?");

        jButton1.setBackground(new java.awt.Color(0, 184, 144));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Login");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        PasswordField.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        UserNameTextField.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        UserNameTextField.setMinimumSize(new java.awt.Dimension(90, 22));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(RegisterLabel, javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(FirstNameLabel)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(FirstNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(LastNameLabel)
                                    .addComponent(LastNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(AddressLabel)
                            .addComponent(AddressTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 367, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(12, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(ContactNumberLabel)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jButton1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(RegisterBtn, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(PasswordField, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(UserNameTextField, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ContactNumberTextField, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(12, 12, 12))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(FirstNameLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(PassengerRadioButton)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(EmployeeRadioButton))
                            .addComponent(UserNameLabel)
                            .addComponent(PasswordLabel)
                            .addComponent(jLabel1)
                            .addComponent(ErrorShowLabel))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(RegisterLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(FirstNameLabel)
                    .addComponent(LastNameLabel))
                .addGap(4, 4, 4)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(FirstNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LastNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(AddressLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(AddressTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ContactNumberLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ContactNumberTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(UserNameLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(UserNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PasswordLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PasswordField, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(FirstNameLabel2)
                    .addComponent(PassengerRadioButton)
                    .addComponent(EmployeeRadioButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ErrorShowLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(RegisterBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(19, Short.MAX_VALUE))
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

        public void EmpAuthentication() {

            EmployeeAuthorization auth = new EmployeeAuthorization(mainFrame);

            auth.addWindowListener(new java.awt.event.WindowAdapter() {

                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {

                    if (auth.isAuthorized()) {
                        EmpAuthenticationVar = true;

                        AlertFrame alert = new AlertFrame("Employee authorization successful. Click Register again.");
                        alert.setLocationRelativeTo(mainFrame);
                        alert.setVisible(true);

                    } else {
                        EmpAuthenticationVar = false;
                    }
                }
            });

            auth.setVisible(true);
        }

        private void checkValues(
                String firstName,
                String lastName,
                String address,
                String contactNumber,
                String username,
                String password,
                String role
        ) throws InputValidation {

            // Check empty values
            if (firstName.isEmpty() || lastName.isEmpty()
                    || address.isEmpty() || contactNumber.isEmpty()
                    || username.isEmpty() || password.isEmpty()) {

                throw new InputValidation("Please fill in all required fields.");
            }

            // Check name data types
            if (!firstName.matches("[\\p{L} '-]+")) {
                throw new InputValidation("First name must contain letters only.");
            }

            if (!lastName.matches("[\\p{L} '-]+")) {
                throw new InputValidation("Last name must contain letters only.");
            }

            // Check contact number data type
            if (!contactNumber.matches("\\+?[0-9]{7,15}")) {
                throw new InputValidation(
                        "Contact number must contain 7-15 digits."
                );
            }

            // Check username length
            if (username.length() < 4) {
                throw new InputValidation(
                        "Username must contain at least 4 characters."
                );
            }

            // Check password length
            if (password.length() < 8) {
                throw new InputValidation(
                        "Password must contain at least 8 characters."
                );
            }

            // Check role
            if (role == null || role.isEmpty()) {
                throw new InputValidation("Please select a registration role.");
            }
        }
    private void RegisterBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegisterBtnActionPerformed

        try {

            String firstName = FirstNameTextField.getText().trim();
            String lastName = LastNameTextField.getText().trim();
            String address = AddressTextField.getText().trim();
            String contactNumber = ContactNumberTextField.getText().trim();
            String userName = UserNameTextField.getText().trim();
            String password = new String(PasswordField.getPassword());

            String role = null;

            if (PassengerRadioButton.isSelected()) {
                role = "Passenger";
            } else if (EmployeeRadioButton.isSelected()) {
                role = "Employee";
            }

            // Validate registration values
            checkValues(
                    firstName,
                    lastName,
                    address,
                    contactNumber,
                    userName,
                    password,
                    role
            );

            // Employee authorization
            if ("Employee".equals(role) && !EmpAuthenticationVar) {
                EmpAuthentication();
                return;
            }

            // Generate Person ID
            String personID = PersonIDGenerator.generateNextPersonID();

            // WARNING: Hash the password before saving; this currently stores it as plain text.
            String passwordHash = password;

            Person person = "Employee".equals(role)
                    ? new Employee(null, personID, null, null, firstName, lastName, address,
                            role, contactNumber, userName, passwordHash)
                    : new Passenger(null, personID, null, null, firstName, lastName, address,
                            role, contactNumber, userName, passwordHash);

            new PersonDAO().storePerson(person, passwordHash);

            AlertFrame alert = new AlertFrame("Account details saved");
            alert.setLocationRelativeTo(this);
            alert.setVisible(true);

            if ("Passenger".equals(role)) {
                mainFrame.showScreen("passengerRegister", person);

            } else if ("Employee".equals(role)) {
                mainFrame.showScreen("EmployeeRegister", person);
            }

        } catch (InputValidation e) {

            AlertFrame alert = new AlertFrame(e.getMessage());
            alert.setLocationRelativeTo(this);
            alert.setVisible(true);

        } catch (java.sql.SQLException ex) {
            String errorName = "23000".equals(ex.getSQLState())
                    ? "User already exists" : "Database error";
            AlertFrame alert = new AlertFrame(errorName);
            alert.setLocationRelativeTo(this);
            alert.setVisible(true);
        }
    }//GEN-LAST:event_RegisterBtnActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        mainFrame.showScreen("login");
    }//GEN-LAST:event_jButton1ActionPerformed

    private void AddressTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddressTextFieldActionPerformed
    }//GEN-LAST:event_AddressTextFieldActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel AddressLabel;
    private javax.swing.JTextField AddressTextField;
    private javax.swing.JLabel ContactNumberLabel;
    private javax.swing.JTextField ContactNumberTextField;
    private javax.swing.JRadioButton EmployeeRadioButton;
    private javax.swing.JLabel ErrorShowLabel;
    private javax.swing.JLabel FirstNameLabel;
    private javax.swing.JLabel FirstNameLabel2;
    private javax.swing.JTextField FirstNameTextField;
    private javax.swing.JLabel LastNameLabel;
    private javax.swing.JTextField LastNameTextField;
    private javax.swing.JRadioButton PassengerRadioButton;
    private javax.swing.JPasswordField PasswordField;
    private javax.swing.JLabel PasswordLabel;
    private javax.swing.JButton RegisterBtn;
    private javax.swing.JLabel RegisterLabel;
    private javax.swing.ButtonGroup RoleRadioGroup;
    private javax.swing.JLabel UserNameLabel;
    private javax.swing.JTextField UserNameTextField;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
