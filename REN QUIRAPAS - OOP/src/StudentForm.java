//import libraries

import java.sql.*;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

//CREATE DATABASE STUDENT_DB;
//
//USE STUDENT_DB;
//
//CREATE TABLE STUDENT_TBL (
//    STUDENT_ID INT PRIMARY KEY,
//    LASTNAME VARCHAR(50),
//    FIRSTNAME VARCHAR(50),
//    MIDDLENAME VARCHAR(50),
//    ADDRESS VARCHAR(150),
//    CONTACT_NUMBER VARCHAR(20),
//    COLLEGE VARCHAR(100)
//);
//
//CREATE TABLE SUBJECT_TBL (
//    SUBJECT_CODE VARCHAR(20),
//    DESCRIPTIVE_TITLE VARCHAR(100),
//    STUDENT_ID INT,
//    MIDTERM_GRADE DECIMAL(5,2),
//    FINALTERM_GRADE DECIMAL(5,2),
//    FINAL_GRADE DECIMAL(5,2),
//    REMARKS VARCHAR(30),
//
//    PRIMARY KEY (SUBJECT_CODE, STUDENT_ID),
//
//    FOREIGN KEY (STUDENT_ID)
//        REFERENCES STUDENT_TBL(STUDENT_ID)
//);
public class StudentForm extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(StudentForm.class.getName());

    public StudentForm() {

        initComponents();

        setLocationRelativeTo(null);
        setTitle("Student Management System");

        setupTable();
        loadTableData();
    }

    private void saveStudent(boolean update) {

        String idText
                = studentIDtxtField.getText().trim();

        String lastname
                = lastNameTxtField.getText().trim();

        String firstname
                = firstNameTxtField.getText().trim();

        String middlename
                = middleNameTxtField.getText().trim();

        String address
                = addressTxtField.getText().trim();

        String contactnumber
                = contactNumberTxtField.getText().trim();

        String college
                = collegeTxtField.getText().trim();

        if (idText.isEmpty()
                || lastname.isEmpty()
                || firstname.isEmpty()
                || college.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please complete the required fields.");

            return;
        }

        try {

            int student_id = Integer.parseInt(idText);

            if (student_id <= 0) {

                JOptionPane.showMessageDialog(this,
                        "Student ID must be positive.");

                return;
            }

            String sql;

            if (update) {

                sql = "UPDATE student_tbl SET "
                        + "lastname = ?, "
                        + "firstname = ?, "
                        + "middlename = ?, "
                        + "address = ?, "
                        + "contact_number = ?, "
                        + "college = ? "
                        + "WHERE student_id = ?";

            } else {

                sql = "INSERT INTO student_tbl "
                        + "(lastname, firstname, middlename, "
                        + "address, contact_number, college, "
                        + "student_id) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?)";
            }

            try (Connection con = DatabaseConnection.connect(); PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, lastname);
                pst.setString(2, firstname);
                pst.setString(3, middlename);
                pst.setString(4, address);
                pst.setString(5, contactnumber);
                pst.setString(6, college);
                pst.setInt(7, student_id);

                int rows = pst.executeUpdate();

                if (rows > 0) {

                    if (update) {

                        JOptionPane.showMessageDialog(this,
                                "Student updated successfully!");

                    } else {

                        JOptionPane.showMessageDialog(this,
                                "Student saved successfully!");
                    }

                    loadTableData();
                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Student record not found.");
                }
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid numeric Student ID.");

        } catch (SQLIntegrityConstraintViolationException ex) {

            JOptionPane.showMessageDialog(this,
                    "Student ID already exists.");

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(this,
                    "Database error: " + ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        StudentManagementBtn = new javax.swing.JButton();
        SubjectManagementBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        SubjectManagementBtn1 = new javax.swing.JButton();
        SubjectManagementBtn2 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        studentIDtxtField = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        lastNameTxtField = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        firstNameTxtField = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        middleNameTxtField = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        addressTxtField = new javax.swing.JTextField();
        contactNumberTxtField = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        collegeTxtField = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        SaveBtn = new javax.swing.JButton();
        DeleteBtn = new javax.swing.JButton();
        ClearBtn = new javax.swing.JButton();
        UpdateBtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));

        StudentManagementBtn.setBackground(new java.awt.Color(102, 153, 255));
        StudentManagementBtn.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        StudentManagementBtn.setForeground(new java.awt.Color(255, 255, 255));
        StudentManagementBtn.setText("Student Management");
        StudentManagementBtn.addActionListener(this::StudentManagementBtnActionPerformed);

        SubjectManagementBtn.setBackground(new java.awt.Color(0, 204, 204));
        SubjectManagementBtn.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        SubjectManagementBtn.setForeground(new java.awt.Color(255, 255, 255));
        SubjectManagementBtn.setText("Subject Management");
        SubjectManagementBtn.addActionListener(this::SubjectManagementBtnActionPerformed);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Student Managemernt");

        SubjectManagementBtn1.setBackground(new java.awt.Color(0, 102, 102));
        SubjectManagementBtn1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        SubjectManagementBtn1.setForeground(new java.awt.Color(255, 255, 255));
        SubjectManagementBtn1.setText("Enrollment Records");
        SubjectManagementBtn1.addActionListener(this::SubjectManagementBtn1ActionPerformed);

        SubjectManagementBtn2.setBackground(new java.awt.Color(0, 102, 102));
        SubjectManagementBtn2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        SubjectManagementBtn2.setForeground(new java.awt.Color(255, 255, 255));
        SubjectManagementBtn2.setText("Logout");
        SubjectManagementBtn2.addActionListener(this::SubjectManagementBtn2ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(SubjectManagementBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(StudentManagementBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SubjectManagementBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(SubjectManagementBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(23, 23, 23))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SubjectManagementBtn)
                    .addComponent(StudentManagementBtn)
                    .addComponent(SubjectManagementBtn1)
                    .addComponent(SubjectManagementBtn2))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 2));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel2.setText("Student ID:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Student Form");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel4.setText("Last Name:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel5.setText("First Name:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel6.setText("Middle Name:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel7.setText("Address:");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel8.setText("Contact Number:");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel9.setText("College:");

        SaveBtn.setBackground(new java.awt.Color(0, 204, 51));
        SaveBtn.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        SaveBtn.setForeground(new java.awt.Color(255, 255, 255));
        SaveBtn.setText("Save");
        SaveBtn.addActionListener(this::SaveBtnActionPerformed);

        DeleteBtn.setBackground(new java.awt.Color(255, 0, 0));
        DeleteBtn.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        DeleteBtn.setForeground(new java.awt.Color(255, 255, 255));
        DeleteBtn.setText("Delete");
        DeleteBtn.addActionListener(this::DeleteBtnActionPerformed);

        ClearBtn.setBackground(new java.awt.Color(255, 204, 0));
        ClearBtn.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        ClearBtn.setForeground(new java.awt.Color(255, 255, 255));
        ClearBtn.setText("Clear");
        ClearBtn.addActionListener(this::ClearBtnActionPerformed);

        UpdateBtn.setBackground(new java.awt.Color(102, 0, 255));
        UpdateBtn.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        UpdateBtn.setForeground(new java.awt.Color(255, 255, 255));
        UpdateBtn.setText("Update");
        UpdateBtn.addActionListener(this::UpdateBtnActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(SaveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(11, 11, 11)
                        .addComponent(UpdateBtn)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(DeleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(ClearBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(firstNameTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lastNameTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(studentIDtxtField, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(addressTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(middleNameTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(contactNumberTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(collegeTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(19, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel3)
                .addGap(27, 27, 27)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(studentIDtxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(lastNameTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(firstNameTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(middleNameTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(addressTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(contactNumberTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(collegeTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addGap(40, 40, 40)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SaveBtn)
                    .addComponent(DeleteBtn)
                    .addComponent(ClearBtn)
                    .addComponent(UpdateBtn))
                .addContainerGap(62, Short.MAX_VALUE))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Student ID", "Last Name", "First Name", "Middle Name", "Address", "Contact Number", "College"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel10.setText("Student Record");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(77, 77, 77)
                        .addComponent(jLabel10)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 73, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 667, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1)))
                .addContainerGap(81, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void SaveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveBtnActionPerformed
        // TODO add your handling code here:
        saveStudent(false);
    }//GEN-LAST:event_SaveBtnActionPerformed

    private void UpdateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateBtnActionPerformed
        // TODO add your handling code here:
        saveStudent(true);
    }//GEN-LAST:event_UpdateBtnActionPerformed

    private void DeleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteBtnActionPerformed
        // TODO add your handling code here:
        try {

            int student_id = Integer.parseInt(
                    studentIDtxtField.getText().trim());

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Delete Student ID: " + student_id
                    + " and all associated subject records?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            String sql = "DELETE FROM student_tbl "
                    + "WHERE student_id = ?";

            try (Connection con = DatabaseConnection.connect(); PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setInt(1, student_id);

                int rows = pst.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(this,
                            "Student deleted successfully!");

                    loadTableData();
                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Student not found.");
                }
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter or select a valid Student ID.");

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(this,
                    "Delete error: " + ex.getMessage());
        }
    }//GEN-LAST:event_DeleteBtnActionPerformed

    private void ClearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearBtnActionPerformed
        // TODO add your handling code here:
        clearFields();
    }//GEN-LAST:event_ClearBtnActionPerformed

    private void StudentManagementBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StudentManagementBtnActionPerformed
        // TODO add your handling code here:

        loadTableData();
        clearFields();
    }//GEN-LAST:event_StudentManagementBtnActionPerformed

    private void SubjectManagementBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SubjectManagementBtnActionPerformed
        // TODO add your handling code here:
        new SubjectForm().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_SubjectManagementBtnActionPerformed

    private void SubjectManagementBtn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SubjectManagementBtn1ActionPerformed
        // TODO add your handling code here:
        new EnrollmentForm().setVisible(true);

        this.dispose();
    }//GEN-LAST:event_SubjectManagementBtn1ActionPerformed

    private void SubjectManagementBtn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SubjectManagementBtn2ActionPerformed
        // TODO add your handling code here:
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to log out?",
                "Logout",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            new LoginForm().setVisible(true);

            this.dispose();
        }
    }//GEN-LAST:event_SubjectManagementBtn2ActionPerformed


    //Load Data into table
    private void loadTableData() {

        DefaultTableModel model
                = (DefaultTableModel) jTable1.getModel();

        model.setRowCount(0);

        String sql = "SELECT * FROM student_tbl "
                + "ORDER BY student_id";

        try (Connection con = DatabaseConnection.connect(); PreparedStatement pst = con.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Object[] row = {
                    rs.getInt("student_id"),
                    rs.getString("lastname"),
                    rs.getString("firstname"),
                    rs.getString("middlename"),
                    rs.getString("address"),
                    rs.getString("contact_number"),
                    rs.getString("college")

                };

                model.addRow(row);
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(this,
                    "Error loading students: " + ex.getMessage());
        }
    }

    private void setupTable() {

        DefaultTableModel model = new DefaultTableModel(
                new String[]{
                    "Student ID",
                    "Last Name",
                    "First Name",
                    "Middle Name",
                    "Address",
                    "Contact Number",
                    "College"
                }, 0
        ) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTable1.setModel(model);

        jTable1.setSelectionMode(
                javax.swing.ListSelectionModel.SINGLE_SELECTION);

        jTable1.setAutoCreateRowSorter(true);

        jTable1.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (e.getValueIsAdjusting()) {
                        return;
                    }

                    int row = jTable1.getSelectedRow();

                    if (row == -1) {
                        return;
                    }

                    row = jTable1.convertRowIndexToModel(row);

                    studentIDtxtField.setText(
                            getTableValue(row, 0));

                    lastNameTxtField.setText(
                            getTableValue(row, 1));

                    firstNameTxtField.setText(
                            getTableValue(row, 2));

                    middleNameTxtField.setText(
                            getTableValue(row, 3));

                    addressTxtField.setText(
                            getTableValue(row, 4));

                    contactNumberTxtField.setText(
                            getTableValue(row, 5));

                    collegeTxtField.setText(
                            getTableValue(row, 6));

                    studentIDtxtField.setEditable(false);
                });
    }

    private String getTableValue(int row, int column) {

        Object value = jTable1.getModel()
                .getValueAt(row, column);

        return value == null ? "" : value.toString();
    }

    private void clearFields() {
        jTable1.clearSelection();

        studentIDtxtField.setEditable(true);

        studentIDtxtField.setText("");
        lastNameTxtField.setText("");
        firstNameTxtField.setText("");
        middleNameTxtField.setText("");
        addressTxtField.setText("");
        contactNumberTxtField.setText("");
        collegeTxtField.setText("");

        studentIDtxtField.requestFocus();
    }

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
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
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new StudentForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ClearBtn;
    private javax.swing.JButton DeleteBtn;
    private javax.swing.JButton SaveBtn;
    private javax.swing.JButton StudentManagementBtn;
    private javax.swing.JButton SubjectManagementBtn;
    private javax.swing.JButton SubjectManagementBtn1;
    private javax.swing.JButton SubjectManagementBtn2;
    private javax.swing.JButton UpdateBtn;
    private javax.swing.JTextField addressTxtField;
    private javax.swing.JTextField collegeTxtField;
    private javax.swing.JTextField contactNumberTxtField;
    private javax.swing.JTextField firstNameTxtField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField lastNameTxtField;
    private javax.swing.JTextField middleNameTxtField;
    private javax.swing.JTextField studentIDtxtField;
    // End of variables declaration//GEN-END:variables
}
