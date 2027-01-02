package com.mycompany.baggyoopproject.UI;
//partically done //openLostReportsFrame Make a UI

import com.mycompany.baggyoopproject.Models.Person;
import com.mycompany.baggyoopproject.Models.Employee;

/**
 *
 * @author navee
 */
public class EmployeeDashboard extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(EmployeeDashboard.class.getName());

    private final Person currentPerson;
    private final Employee currentEmployee;

    public EmployeeDashboard(Person person, Employee employee) {
        initComponents();
        this.currentPerson = person;
        this.currentEmployee = employee;
        loadHeader();
        LoadBody(person, employee);

    }

    private void loadHeader() {
        header.setLayout(new java.awt.BorderLayout());
        header.removeAll();
        header.add(new HeaderPannel("Hi " + currentPerson.getFirstName() + "!"), java.awt.BorderLayout.CENTER);
        header.revalidate();
        header.repaint();
    }

    //Administrator, service, handler
    public void openLostReportsFrame() {
        EmployeeLostReportsFrame frame = new EmployeeLostReportsFrame(currentEmployee);
        frame.setLocationRelativeTo(this);
        frame.setVisible(true);
    }

    public void ViewReports() {
        openLostReportsFrame();
    }

    private void openUserRegistration() {
        MainFrame registrationFrame = new MainFrame();
        registrationFrame.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        registrationFrame.showScreen("register");
        registrationFrame.setLocationRelativeTo(this);
        registrationFrame.setVisible(true);
    }

    private void openManageBaggageFrame() {
        AdminManageBaggageFrame frame = new AdminManageBaggageFrame();
        frame.setLocationRelativeTo(this);
        frame.setVisible(true);
    }

    //checking staff activities
    public void RegisterBaggageFrame() {
        BaggageRegisterForm RegisterForm = new BaggageRegisterForm();
        RegisterForm.setLocationRelativeTo(this); // center it relative to current frame
        RegisterForm.setVisible(true);
    }

    //Baggage Handler activities
    public void UpdateBaggageFrame() {
        UpdateBaggageForm UpdateForm = new UpdateBaggageForm(currentPerson);
        UpdateForm.setLocationRelativeTo(this); // center it relative to current frame
        UpdateForm.setVisible(true);
    }

    //customer service
    private void openBaggageLookupFrame() {
        BaggageLookUpFrame lookUpFrame = new BaggageLookUpFrame();
        lookUpFrame.setLocationRelativeTo(this);
        lookUpFrame.setVisible(true);

    }

    public void TrackBaggage() {
        openBaggageLookupFrame();
    }

    private void LoadBody(Person person, Employee employee) {
        RoleName.setText(employee.getRoleName());
        if (("Checking Staff").equals(employee.getRoleName())) {

            Body.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 10));
            Body.removeAll();

            DashboardButtonCard card
                    = new DashboardButtonCard("Register Baggage", this::RegisterBaggageFrame);

            card.setPreferredSize(new java.awt.Dimension(251, 292));
            DashboardButtonCard card2
                    = new DashboardButtonCard("Update Baggage", this::UpdateBaggageFrame);

            card2.setPreferredSize(new java.awt.Dimension(251, 292));

            DashboardButtonCard card3
                    = new DashboardButtonCard("View Reports", this::ViewReports);

            card3.setPreferredSize(new java.awt.Dimension(251, 292));
            Body.add(card3);
            Body.add(card);
            Body.add(card2);
            Body.revalidate();
            Body.repaint();

        } else if (("Baggage Handler").equals(employee.getRoleName())) {

            Body.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 10));
            Body.removeAll();

            DashboardButtonCard card
                    = new DashboardButtonCard("Update Baggage", this::UpdateBaggageFrame);

            card.setPreferredSize(new java.awt.Dimension(251, 292));
            Body.add(card);

            DashboardButtonCard reportsCard
                    = new DashboardButtonCard("View Reports", this::ViewReports);
            reportsCard.setPreferredSize(new java.awt.Dimension(251, 292));
            Body.add(reportsCard);

            Body.revalidate();
            Body.repaint();
        } else if (("Customer Service").equals(employee.getRoleName())) {
            Body.removeAll();
            Body.setBackground(new java.awt.Color(0, 34, 41));
            Body.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 10));
            DashboardButtonCard card
                    = new DashboardButtonCard("Track Baggage", this::TrackBaggage);
            card.setPreferredSize(new java.awt.Dimension(251, 292));
            Body.add(card);
            DashboardButtonCard reportsCard
                    = new DashboardButtonCard("View Reports", this::ViewReports);
            reportsCard.setPreferredSize(new java.awt.Dimension(251, 292));
            Body.add(reportsCard);
            Body.revalidate();
            Body.repaint();
        } else if (("Administrator").equals(employee.getRoleName())) {
            Body.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 10));
            Body.removeAll();

            DashboardButtonCard card
                    = new DashboardButtonCard("View Reports", this::ViewReports);

            card.setPreferredSize(new java.awt.Dimension(251, 292));
            Body.add(card);

            DashboardButtonCard card2
                    = new DashboardButtonCard("Manage Baggages", this::openManageBaggageFrame);

            card2.setPreferredSize(new java.awt.Dimension(251, 292));
            Body.add(card2);

            DashboardButtonCard registerUserCard
                    = new DashboardButtonCard("Register User / Employee", this::openUserRegistration);
            registerUserCard.setPreferredSize(new java.awt.Dimension(251, 292));
            Body.add(registerUserCard);

            Body.revalidate();
            Body.repaint();

        } else {
            AlertFrame alert = new AlertFrame("Something went wrong");
            alert.setLocationRelativeTo(this);
            alert.setVisible(true);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        header = new javax.swing.JPanel();
        Body = new javax.swing.JPanel();
        RoleName = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 34, 41));

        header.setBackground(new java.awt.Color(0, 110, 120));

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

        Body.setBackground(new java.awt.Color(0, 34, 41));

        javax.swing.GroupLayout BodyLayout = new javax.swing.GroupLayout(Body);
        Body.setLayout(BodyLayout);
        BodyLayout.setHorizontalGroup(
            BodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1135, Short.MAX_VALUE)
        );
        BodyLayout.setVerticalGroup(
            BodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 342, Short.MAX_VALUE)
        );

        RoleName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        RoleName.setForeground(new java.awt.Color(255, 255, 255));
        RoleName.setText("Role Name");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(header, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(Body, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(RoleName, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(RoleName)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Body, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(205, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
    private javax.swing.JPanel Body;
    private javax.swing.JLabel RoleName;
    private javax.swing.JPanel header;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
