//import libraries

import java.sql.*;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class SubjectForm extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SubjectForm.class.getName());

    public SubjectForm() {

        initComponents();

        setLocationRelativeTo(null);
        setTitle("Subject Management");

        jLabel1.setText("Subject Management");

        setupTable();
        loadTableData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        StudentManagementBtn = new javax.swing.JButton();
        SubjectManagementBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        SubjectManagementBtn2 = new javax.swing.JButton();
        SubjectManagementBtn1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        studentIDTxtField = new javax.swing.JTextField();
        descriptiveTitleTxtField = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        subjectCodeTxtField = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        midtermGradeTxtField = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        finaltermGradeTxtField = new javax.swing.JTextField();
        SaveBtn = new javax.swing.JButton();
        UpdateBtn = new javax.swing.JButton();
        DeleteBtn = new javax.swing.JButton();
        ClearBtn = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();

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

        SubjectManagementBtn2.setBackground(new java.awt.Color(0, 102, 102));
        SubjectManagementBtn2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        SubjectManagementBtn2.setForeground(new java.awt.Color(255, 255, 255));
        SubjectManagementBtn2.setText("Logout");
        SubjectManagementBtn2.addActionListener(this::SubjectManagementBtn2ActionPerformed);

        SubjectManagementBtn1.setBackground(new java.awt.Color(0, 102, 102));
        SubjectManagementBtn1.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        SubjectManagementBtn1.setForeground(new java.awt.Color(255, 255, 255));
        SubjectManagementBtn1.setText("Enrollment Records");
        SubjectManagementBtn1.addActionListener(this::SubjectManagementBtn1ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(97, 97, 97)
                .addComponent(StudentManagementBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(SubjectManagementBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(SubjectManagementBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(SubjectManagementBtn2, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(SubjectManagementBtn)
                        .addComponent(StudentManagementBtn)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(SubjectManagementBtn1)
                            .addComponent(SubjectManagementBtn2))))
                .addGap(21, 21, 21))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(102, 102, 102), 2));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Subject Form");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel2.setText("Student ID:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel4.setText("Descriptive Title:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel5.setText("Subject Code:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel6.setText("Midterm Grade:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        jLabel7.setText("Finalterm Grade:");

        SaveBtn.setBackground(new java.awt.Color(51, 204, 0));
        SaveBtn.setForeground(new java.awt.Color(255, 255, 255));
        SaveBtn.setText("Save");
        SaveBtn.addActionListener(this::SaveBtnActionPerformed);

        UpdateBtn.setBackground(new java.awt.Color(51, 51, 255));
        UpdateBtn.setForeground(new java.awt.Color(255, 255, 255));
        UpdateBtn.setText("Update");
        UpdateBtn.addActionListener(this::UpdateBtnActionPerformed);

        DeleteBtn.setBackground(new java.awt.Color(255, 0, 0));
        DeleteBtn.setForeground(new java.awt.Color(255, 255, 255));
        DeleteBtn.setText("Delete");
        DeleteBtn.addActionListener(this::DeleteBtnActionPerformed);

        ClearBtn.setBackground(new java.awt.Color(255, 153, 0));
        ClearBtn.setForeground(new java.awt.Color(255, 255, 255));
        ClearBtn.setText("Clear");
        ClearBtn.addActionListener(this::ClearBtnActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel7)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(midtermGradeTxtField, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(finaltermGradeTxtField, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(9, 9, 9))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(32, 32, 32)
                                    .addComponent(descriptiveTitleTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel5)
                                    .addGap(32, 32, 32)
                                    .addComponent(subjectCodeTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(32, 32, 32)
                                        .addComponent(studentIDTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(SaveBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(UpdateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(DeleteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(ClearBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addGap(23, 23, 23))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jLabel3)
                .addGap(31, 31, 31)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(studentIDTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(subjectCodeTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(descriptiveTitleTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(midtermGradeTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(finaltermGradeTxtField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SaveBtn)
                    .addComponent(UpdateBtn)
                    .addComponent(DeleteBtn)
                    .addComponent(ClearBtn))
                .addContainerGap(158, Short.MAX_VALUE))
        );

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Student ID", "Subject Code", "Descriptive Title", "Midterm Grade", "Finalterm Grade", "Final Grade", "Remarks"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel8.setText("Subject Record");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1)))
                .addGap(0, 39, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void StudentManagementBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_StudentManagementBtnActionPerformed
        // TODO add your handling code here:
        new StudentForm().setVisible(true);
        this.dispose();

    }//GEN-LAST:event_StudentManagementBtnActionPerformed

    private void SubjectManagementBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SubjectManagementBtnActionPerformed
        // TODO add your handling code here:
        loadTableData();
        clearFields();
    }//GEN-LAST:event_SubjectManagementBtnActionPerformed

    private void SaveBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveBtnActionPerformed
        // TODO add your handling code here:

        saveSubject(false);
    }//GEN-LAST:event_SaveBtnActionPerformed

    private void UpdateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateBtnActionPerformed
        // TODO add your handling code here:
        saveSubject(true);
    }//GEN-LAST:event_UpdateBtnActionPerformed

    private void saveSubject(boolean update) {

        try {

            int student_id = Integer.parseInt(
                    studentIDTxtField.getText().trim());

            String subject_code
                    = subjectCodeTxtField.getText()
                            .trim().toUpperCase();

            String descriptive_title
                    = descriptiveTitleTxtField.getText().trim();

            double midterm = Double.parseDouble(
                    midtermGradeTxtField.getText().trim());

            double finalterm = Double.parseDouble(
                    finaltermGradeTxtField.getText().trim());

            if (student_id <= 0) {

                JOptionPane.showMessageDialog(this,
                        "Student ID must be positive.");

                return;
            }

            if (subject_code.isEmpty()
                    || descriptive_title.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please complete all subject fields.");

                return;
            }

            if (!Double.isFinite(midterm)
                    || !Double.isFinite(finalterm)
                    || midterm < 0 || midterm > 100
                    || finalterm < 0 || finalterm > 100) {

                JOptionPane.showMessageDialog(this,
                        "Grades must be between 0 and 100.");

                return;
            }

            midterm = Math.round(midterm * 100) / 100.0;
            finalterm = Math.round(finalterm * 100) / 100.0;

            double finalGrade
                    = calculateFinalGrade(midterm, finalterm);

            String remarks = calculateRemarks(finalGrade);

            if (!studentExists(student_id)) {

                JOptionPane.showMessageDialog(this,
                        "Student ID does not exist. "
                        + "Register the student first.");

                return;
            }

            String sql;

            if (update) {

                sql = "UPDATE subject_tbl SET "
                        + "descriptive_title = ?, "
                        + "midterm_grade = ?, "
                        + "finalterm_grade = ?, "
                        + "final_grade = ?, "
                        + "remarks = ? "
                        + "WHERE student_id = ? "
                        + "AND subject_code = ?";

            } else {

                sql = "INSERT INTO subject_tbl "
                        + "(descriptive_title, midterm_grade, "
                        + "finalterm_grade, final_grade, remarks, "
                        + "student_id, subject_code) "
                        + "VALUES (?, ?, ?, ?, ?, ?, ?)";
            }

            try (Connection con = DatabaseConnection.connect(); PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, descriptive_title);
                pst.setDouble(2, midterm);
                pst.setDouble(3, finalterm);
                pst.setDouble(4, finalGrade);
                pst.setString(5, remarks);
                pst.setInt(6, student_id);
                pst.setString(7, subject_code);

                int rows = pst.executeUpdate();

                if (rows > 0) {

                    if (update) {

                        JOptionPane.showMessageDialog(this,
                                "Subject updated successfully!");

                    } else {

                        JOptionPane.showMessageDialog(this,
                                "Subject enrolled successfully!");
                    }

                    loadTableData();
                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Subject record not found.");
                }
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid Student ID and grades.");

        } catch (SQLIntegrityConstraintViolationException ex) {

            JOptionPane.showMessageDialog(this,
                    "Subject already exists for this student "
                    + "or the student no longer exists.");

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(this,
                    "Database error: " + ex.getMessage());
        }
    }

    private boolean studentExists(int student_id)
            throws SQLException {

        String sql = "SELECT student_id FROM student_tbl "
                + "WHERE student_id = ?";

        try (Connection con = DatabaseConnection.connect(); PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, student_id);

            try (ResultSet rs = pst.executeQuery()) {

                return rs.next();
            }
        }
    }

    private double calculateFinalGrade(
            double midterm, double finalterm) {

        double average = (midterm + finalterm) / 2.0;

        return Math.round(average * 100) / 100.0;
    }

    private String calculateRemarks(double finalGrade) {

        if (finalGrade >= 75) {

            return "PASSED";

        } else {

            return "FAILED";
        }
    }

    private void DeleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteBtnActionPerformed
        // TODO add your handling code here:
        try {

            int student_id = Integer.parseInt(
                    studentIDTxtField.getText().trim());

            String subject_code
                    = subjectCodeTxtField.getText()
                            .trim().toUpperCase();

            if (subject_code.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Please enter the subject code.");

                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Delete this subject record?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm != JOptionPane.YES_OPTION) {
                return;
            }

            String sql = "DELETE FROM subject_tbl "
                    + "WHERE student_id = ? "
                    + "AND subject_code = ?";

            try (Connection con = DatabaseConnection.connect(); PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setInt(1, student_id);
                pst.setString(2, subject_code);

                int rows = pst.executeUpdate();

                if (rows > 0) {

                    JOptionPane.showMessageDialog(this,
                            "Subject deleted successfully!");

                    loadTableData();
                    clearFields();

                } else {

                    JOptionPane.showMessageDialog(this,
                            "Subject record not found.");
                }
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(this,
                    "Please enter a valid Student ID.");

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(this,
                    "Delete error: " + ex.getMessage());
        }
    }//GEN-LAST:event_DeleteBtnActionPerformed

    private void ClearBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ClearBtnActionPerformed
        // TODO add your handling code here:
        clearFields();

    }//GEN-LAST:event_ClearBtnActionPerformed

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

    private void clearFields() {
        jTable1.clearSelection();

        studentIDTxtField.setEditable(true);
        subjectCodeTxtField.setEditable(true);

        studentIDTxtField.setText("");
        subjectCodeTxtField.setText("");
        descriptiveTitleTxtField.setText("");
        midtermGradeTxtField.setText("");
        finaltermGradeTxtField.setText("");

        studentIDTxtField.requestFocus();
    }

    //Load Data into table
    private void loadTableData() {

        DefaultTableModel model
                = (DefaultTableModel) jTable1.getModel();

        model.setRowCount(0);

        String sql = "SELECT * FROM subject_tbl "
                + "ORDER BY student_id, subject_code";

        try (Connection con = DatabaseConnection.connect(); PreparedStatement pst = con.prepareStatement(sql); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Object[] row = {
                    rs.getInt("student_id"),
                    rs.getString("subject_code"),
                    rs.getString("descriptive_title"),
                    rs.getBigDecimal("midterm_grade"),
                    rs.getBigDecimal("finalterm_grade"),
                    rs.getBigDecimal("final_grade"),
                    rs.getString("remarks")

                };

                model.addRow(row);
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(this,
                    "Error loading subjects: " + ex.getMessage());
        }
    }

    private void setupTable() {

        DefaultTableModel model = new DefaultTableModel(
                new String[]{
                    "Student ID",
                    "Subject Code",
                    "Descriptive Title",
                    "Midterm Grade",
                    "Finalterm Grade",
                    "Final Grade",
                    "Remarks"
                }, 0
        ) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        jTable1.setModel(model);

        jTable1.setAutoCreateRowSorter(true);

        jTable1.setSelectionMode(
                javax.swing.ListSelectionModel.SINGLE_SELECTION);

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

                    studentIDTxtField.setText(
                            model.getValueAt(row, 0).toString());

                    subjectCodeTxtField.setText(
                            model.getValueAt(row, 1).toString());

                    descriptiveTitleTxtField.setText(
                            model.getValueAt(row, 2).toString());

                    midtermGradeTxtField.setText(
                            model.getValueAt(row, 3).toString());

                    finaltermGradeTxtField.setText(
                            model.getValueAt(row, 4).toString());

                    studentIDTxtField.setEditable(false);
                    subjectCodeTxtField.setEditable(false);
                });
    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new SubjectForm().setVisible(true));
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
    private javax.swing.JTextField descriptiveTitleTxtField;
    private javax.swing.JTextField finaltermGradeTxtField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField midtermGradeTxtField;
    private javax.swing.JTextField studentIDTxtField;
    private javax.swing.JTextField subjectCodeTxtField;
    // End of variables declaration//GEN-END:variables
}
