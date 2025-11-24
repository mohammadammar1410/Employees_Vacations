
package Vacations_Package;

import java.awt.*;
import java.beans.PropertyVetoException;
import javax.swing.*;
import java.sql.*;
import java.util.*;
import java.io.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;

/**
 *
 * @author Mos3b
 */
public class NEmpD_Frame_Internal extends javax.swing.JInternalFrame 
{
    public NEmpD_Frame_Internal() 
    {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        NEmpD_ToolBar = new javax.swing.JToolBar();
        NEmpD_newBt = new javax.swing.JButton();
        NEmpD_saveBt = new javax.swing.JButton();
        NEmpD_exportBt = new javax.swing.JButton();
        NEmpD_newBt1 = new javax.swing.JButton();
        NEmpD_TabbedPane = new javax.swing.JTabbedPane();
        NEmpD_personalDataPanel = new javax.swing.JPanel();
        NEmpD_empNo_Lbl = new javax.swing.JLabel();
        NEmpD_empNo_Field = new javax.swing.JTextField();
        NEmpD_empName_Lbl = new javax.swing.JLabel();
        NEmpD_empName_Field = new javax.swing.JTextField();
        NEmpD_homeAdd_Lbl = new javax.swing.JLabel();
        NEmpD_homeAdd_Field = new javax.swing.JTextField();
        NEmpD_qualificationName_Lbl = new javax.swing.JLabel();
        NEmpD_qualificationName_Field = new javax.swing.JTextField();
        NEmpD_qualificationDept_Lbl = new javax.swing.JLabel();
        NEmpD_qualificationDept_Field = new javax.swing.JTextField();
        NEmpD_qualificationDegree_Lbl = new javax.swing.JLabel();
        NEmpD_qualificationDegree_Box = new javax.swing.JComboBox();
        NEmpD_qualificationYear_Lbl = new javax.swing.JLabel();
        NEmpD_qualificationYear_Box = new javax.swing.JComboBox();
        NEmpD_qualificationEstimate_Lbl = new javax.swing.JLabel();
        NEmpD_qualificationEstimate_Box = new javax.swing.JComboBox();
        NEmpD_IdNo_Lbl = new javax.swing.JLabel();
        NEmpD_IdNo_Field = new javax.swing.JTextField();
        NEmpD_homeTelNo_Lbl = new javax.swing.JLabel();
        NEmpD_homeTelNo_Field = new javax.swing.JTextField();
        NEmpD_workTelNo_Lbl = new javax.swing.JLabel();
        NEmpD_workTelNo_Field = new javax.swing.JTextField();
        NEmpD_mobileNo_Lbl = new javax.swing.JLabel();
        NEmpD_mobileNo_Field = new javax.swing.JTextField();
        NEmpD_birthDate_Lbl = new javax.swing.JLabel();
        NEmpD_militaryStatus_Lbl = new javax.swing.JLabel();
        NEmpD_militaryStatus_Box = new javax.swing.JComboBox();
        NEmpD_militaryStatusDate_Lbl = new javax.swing.JLabel();
        NEmpD_birthDate_Field = new javax.swing.JTextField();
        NEmpD_militaryStatusDate_Field = new javax.swing.JTextField();
        NEmpD_birthDate_Bt = new javax.swing.JButton();
        NEmpD_militaryStatusDate_Bt = new javax.swing.JButton();
        NEmpD_jobDataPanel = new javax.swing.JPanel();
        NEmpD_Sector_Lbl = new javax.swing.JLabel();
        NEmpD_GManagement_Lbl = new javax.swing.JLabel();
        NEmpD_Management_Lbl = new javax.swing.JLabel();
        NEmpD_Dept_Lbl = new javax.swing.JLabel();
        NEmpD_jobGroup_Lbl = new javax.swing.JLabel();
        NEmpD_jobGroup_Box = new javax.swing.JComboBox();
        NEmpD_job_Lbl = new javax.swing.JLabel();
        NEmpD_job_Field = new javax.swing.JTextField();
        NEmpD_work_Lbl = new javax.swing.JLabel();
        NEmpD_work_Field = new javax.swing.JTextField();
        NEmpD_workAddress_Lbl = new javax.swing.JLabel();
        NEmpD_workAddress_Field = new javax.swing.JTextField();
        NEmpD_workStartDate_Lbl = new javax.swing.JLabel();
        NEmpD_insuranceNo_Lbl = new javax.swing.JLabel();
        NEmpD_insuranceNo_Field = new javax.swing.JTextField();
        NEmpD_medicalNo_Lbl = new javax.swing.JLabel();
        NEmpD_medicalNo_Field = new javax.swing.JTextField();
        NEmpD_rank_Lbl = new javax.swing.JLabel();
        NEmpD_rank_Box = new javax.swing.JComboBox();
        NEmpD_rankDate_Lbl = new javax.swing.JLabel();
        NEmpD_ordinaryVacaNo_Lbl = new javax.swing.JLabel();
        NEmpD_ordinaryVacaNo_Field = new javax.swing.JTextField();
        NEmpD_Dept_Field = new javax.swing.JTextField();
        NEmpD_Management_Field = new javax.swing.JTextField();
        NEmpD_GManagement_Field = new javax.swing.JTextField();
        NEmpD_Sector_Field = new javax.swing.JTextField();
        NEmpD_Sector_Bt = new javax.swing.JButton();
        NEmpD_GManagement_Bt = new javax.swing.JButton();
        NEmpD_Management_Bt = new javax.swing.JButton();
        NEmpD_Dept_Bt = new javax.swing.JButton();
        NEmpD_workStartDate_Field = new javax.swing.JTextField();
        NEmpD_workStartDate_Bt = new javax.swing.JButton();
        NEmpD_rankDate_Field = new javax.swing.JTextField();
        NEmpD_rankDate_Bt = new javax.swing.JButton();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("New Empolyee Data Internal Frame");
        setToolTipText("New Empolyee Data Frame");

        NEmpD_ToolBar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        NEmpD_ToolBar.setRollover(true);
        NEmpD_ToolBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        NEmpD_newBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        NEmpD_newBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/new.png"))); // NOI18N
        NEmpD_newBt.setText("  New  ");
        NEmpD_newBt.setToolTipText("New Employee Data");
        NEmpD_newBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        NEmpD_newBt.setFocusable(false);
        NEmpD_newBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        NEmpD_newBt.setMaximumSize(new java.awt.Dimension(80, 50));
        NEmpD_newBt.setPreferredSize(new java.awt.Dimension(70, 50));
        NEmpD_newBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        NEmpD_newBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NEmpD_newBtActionPerformed(evt);
            }
        });
        NEmpD_ToolBar.add(NEmpD_newBt);

        NEmpD_saveBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        NEmpD_saveBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/save.png"))); // NOI18N
        NEmpD_saveBt.setText("  Save  ");
        NEmpD_saveBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        NEmpD_saveBt.setFocusable(false);
        NEmpD_saveBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        NEmpD_saveBt.setMaximumSize(new java.awt.Dimension(80, 50));
        NEmpD_saveBt.setPreferredSize(new java.awt.Dimension(70, 50));
        NEmpD_saveBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        NEmpD_saveBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NEmpD_saveBtActionPerformed(evt);
            }
        });
        NEmpD_ToolBar.add(NEmpD_saveBt);

        NEmpD_exportBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        NEmpD_exportBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/export.png"))); // NOI18N
        NEmpD_exportBt.setText("  Export  ");
        NEmpD_exportBt.setToolTipText("Export Employee Data");
        NEmpD_exportBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        NEmpD_exportBt.setFocusable(false);
        NEmpD_exportBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        NEmpD_exportBt.setMaximumSize(new java.awt.Dimension(80, 50));
        NEmpD_exportBt.setPreferredSize(new java.awt.Dimension(70, 50));
        NEmpD_exportBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        NEmpD_exportBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NEmpD_exportBtActionPerformed(evt);
            }
        });
        NEmpD_ToolBar.add(NEmpD_exportBt);

        NEmpD_newBt1.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        NEmpD_newBt1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/exit.png"))); // NOI18N
        NEmpD_newBt1.setText("  Exit  ");
        NEmpD_newBt1.setToolTipText("New Employee Data");
        NEmpD_newBt1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        NEmpD_newBt1.setFocusable(false);
        NEmpD_newBt1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        NEmpD_newBt1.setMaximumSize(new java.awt.Dimension(80, 50));
        NEmpD_newBt1.setPreferredSize(new java.awt.Dimension(70, 50));
        NEmpD_newBt1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        NEmpD_newBt1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NEmpD_newBt1ActionPerformed(evt);
            }
        });
        NEmpD_ToolBar.add(NEmpD_newBt1);

        NEmpD_TabbedPane.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        NEmpD_TabbedPane.setFont(new java.awt.Font("SansSerif", 1, 22)); // NOI18N
        NEmpD_TabbedPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        NEmpD_empNo_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        NEmpD_empNo_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        NEmpD_empNo_Lbl.setText("—ﬁ„ «·⁄«„·");

        NEmpD_empNo_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NEmpD_empNo_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NEmpD_empNo_Field.requestFocus();

        NEmpD_empName_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        NEmpD_empName_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        NEmpD_empName_Lbl.setText("≈”„ «·⁄«„·");

        NEmpD_empName_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NEmpD_empName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        NEmpD_homeAdd_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        NEmpD_homeAdd_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        NEmpD_homeAdd_Lbl.setText("⁄‰Ê«‰ «·„‰“·");

        NEmpD_homeAdd_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NEmpD_homeAdd_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        NEmpD_qualificationName_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        NEmpD_qualificationName_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        NEmpD_qualificationName_Lbl.setText("«·„ƒÂ· «·Õ«·Ì");

        NEmpD_qualificationName_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NEmpD_qualificationName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        NEmpD_qualificationDept_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        NEmpD_qualificationDept_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        NEmpD_qualificationDept_Lbl.setText("«· Œ’’");

        NEmpD_qualificationDept_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NEmpD_qualificationDept_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        NEmpD_qualificationDegree_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        NEmpD_qualificationDegree_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        NEmpD_qualificationDegree_Lbl.setText("«·œ—Ã… «·⁄·„Ì…");

        NEmpD_qualificationDegree_Box.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NEmpD_qualificationDegree_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[] { " ", "»ﬂ«·Ê—ÌÊ”", "·Ì”«‰”", "À«‰ÊÌ… ⁄«„…" , "œ»·Ê„",
            "≈⁄œ«œÌ…", "≈» œ«∆Ì…","„ÕÊ √„Ì…","·« ÌÊÃœ"}));

NEmpD_qualificationYear_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_qualificationYear_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_qualificationYear_Lbl.setText("”‰… «·„ƒÂ·");

NEmpD_qualificationYear_Box.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_qualificationYear_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

NEmpD_qualificationEstimate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_qualificationEstimate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_qualificationEstimate_Lbl.setText("«· ﬁœÌ— «·⁄«„");

NEmpD_qualificationEstimate_Box.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_qualificationEstimate_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

NEmpD_IdNo_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_IdNo_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_IdNo_Lbl.setText("«·—ﬁ„ «·ﬁÊ„Ì");

NEmpD_IdNo_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_IdNo_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

NEmpD_homeTelNo_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_homeTelNo_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_homeTelNo_Lbl.setText(" ·Ì›Ê‰ «·„‰“·");

NEmpD_homeTelNo_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_homeTelNo_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

NEmpD_workTelNo_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_workTelNo_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_workTelNo_Lbl.setText(" ·Ì›Ê‰ «·⁄„·");

NEmpD_workTelNo_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_workTelNo_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

NEmpD_mobileNo_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_mobileNo_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_mobileNo_Lbl.setText("—ﬁ„ «·„Ê»«Ì·");

NEmpD_mobileNo_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_mobileNo_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

NEmpD_birthDate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_birthDate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_birthDate_Lbl.setText(" «—ÌŒ «·„Ì·«œ");

NEmpD_militaryStatus_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_militaryStatus_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_militaryStatus_Lbl.setText("«·„Êﬁ› „‰ «· Ã‰Ìœ");

NEmpD_militaryStatus_Box.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_militaryStatus_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[]
    { " ","√œÌ «·Œœ„…", "„ƒÃ·", "„⁄«› „ƒﬁ ", "„⁄«› ‰Â«∆Ì", "·„ Ì’»Â «·œÊ—" }));

    NEmpD_militaryStatusDate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    NEmpD_militaryStatusDate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NEmpD_militaryStatusDate_Lbl.setText(" «—ÌŒ «· Ã‰Ìœ");

    NEmpD_birthDate_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NEmpD_birthDate_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NEmpD_birthDate_Field.setEditable(false);
    NEmpD_birthDate_Field.setBackground(Color.white);

    NEmpD_militaryStatusDate_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NEmpD_militaryStatusDate_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NEmpD_militaryStatusDate_Field.setEditable(false);
    NEmpD_militaryStatusDate_Field.setBackground(Color.white);

    NEmpD_birthDate_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    NEmpD_birthDate_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NEmpD_birthDate_BtActionPerformed(evt);
        }
    });

    NEmpD_militaryStatusDate_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    NEmpD_militaryStatusDate_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NEmpD_militaryStatusDate_BtActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout NEmpD_personalDataPanelLayout = new javax.swing.GroupLayout(NEmpD_personalDataPanel);
    NEmpD_personalDataPanel.setLayout(NEmpD_personalDataPanelLayout);
    NEmpD_personalDataPanelLayout.setHorizontalGroup(
        NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NEmpD_personalDataPanelLayout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NEmpD_birthDate_Bt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_militaryStatusDate_Bt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(18, 18, 18)
            .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                .addComponent(NEmpD_IdNo_Field)
                .addComponent(NEmpD_homeTelNo_Field, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                .addComponent(NEmpD_workTelNo_Field, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                .addComponent(NEmpD_mobileNo_Field, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                .addComponent(NEmpD_militaryStatus_Box, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NEmpD_birthDate_Field, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                .addComponent(NEmpD_militaryStatusDate_Field, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
            .addGap(10, 10, 10)
            .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(NEmpD_militaryStatusDate_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)
                .addComponent(NEmpD_militaryStatus_Lbl, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)
                .addComponent(NEmpD_mobileNo_Lbl, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NEmpD_workTelNo_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NEmpD_homeTelNo_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NEmpD_IdNo_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NEmpD_birthDate_Lbl, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 261, Short.MAX_VALUE)
            .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(NEmpD_qualificationDept_Field, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NEmpD_qualificationName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(NEmpD_homeAdd_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(NEmpD_empName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(NEmpD_empNo_Field, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_qualificationEstimate_Box, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_qualificationDegree_Box, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_qualificationYear_Box, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(10, 10, 10)
            .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                .addComponent(NEmpD_empName_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NEmpD_homeAdd_Lbl, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NEmpD_qualificationName_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NEmpD_qualificationDept_Lbl, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NEmpD_qualificationDegree_Lbl, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                .addComponent(NEmpD_empNo_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NEmpD_qualificationYear_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NEmpD_qualificationEstimate_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGap(45, 45, 45))
    );
    NEmpD_personalDataPanelLayout.setVerticalGroup(
        NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(NEmpD_personalDataPanelLayout.createSequentialGroup()
            .addContainerGap(23, Short.MAX_VALUE)
            .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NEmpD_empNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_empNo_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_IdNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_IdNo_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(30, 30, 30)
            .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NEmpD_empName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_empName_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_homeTelNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_homeTelNo_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(30, 30, 30)
            .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NEmpD_homeAdd_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_homeAdd_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_workTelNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_workTelNo_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(30, 30, 30)
            .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NEmpD_qualificationName_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_qualificationName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_mobileNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_mobileNo_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(30, 30, 30)
            .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NEmpD_qualificationDept_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NEmpD_qualificationDept_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NEmpD_birthDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NEmpD_birthDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(NEmpD_birthDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(30, 30, 30)
            .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(NEmpD_personalDataPanelLayout.createSequentialGroup()
                    .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(NEmpD_qualificationDegree_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_qualificationDegree_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_militaryStatus_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_militaryStatus_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(30, 30, 30)
                    .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(NEmpD_qualificationYear_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_qualificationYear_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_militaryStatusDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_militaryStatusDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addComponent(NEmpD_militaryStatusDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(28, 28, 28)
            .addGroup(NEmpD_personalDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NEmpD_qualificationEstimate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_qualificationEstimate_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    NEmpD_qualificationDegree_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
    NEmpD_qualificationYear_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[] { " " }));
    int year = Calendar.getInstance().get(Calendar.YEAR);
    for(int i= year-50;i<=year+5;i++)
    {
        NEmpD_qualificationYear_Box.addItem(i);
    }
    NEmpD_qualificationEstimate_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[] { " ", "≈„ Ì«“", "ÃÌœ Ãœ«", "ÃÌœ","„ﬁ»Ê·" }));
    NEmpD_militaryStatus_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    //NEmpD_personalDataPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    NEmpD_TabbedPane.addTab("«·»Ì«‰«  «·‘Œ’Ì…", NEmpD_personalDataPanel);

    NEmpD_Sector_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    NEmpD_Sector_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NEmpD_Sector_Lbl.setText("«·ﬁÿ‹‹«⁄");

    NEmpD_GManagement_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    NEmpD_GManagement_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NEmpD_GManagement_Lbl.setText("«·≈œ«—… «·⁄«„…");

    NEmpD_Management_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    NEmpD_Management_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NEmpD_Management_Lbl.setText("«·≈œ«—…");

    NEmpD_Dept_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    NEmpD_Dept_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NEmpD_Dept_Lbl.setText("«·ﬁ‹”‹„");

    NEmpD_jobGroup_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    NEmpD_jobGroup_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    NEmpD_jobGroup_Lbl.setText("«·„Ã„Ê⁄… «·ÊŸÌ›Ì…");

    NEmpD_jobGroup_Box.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NEmpD_jobGroup_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[]
        { " ","„œÌ— ≈œ«—…", " Œ’’Ì… Â‰œ”Ì…", "«·≈œ«—Ì…", "Â‰œ”… „”«⁄œ…", "«·Õ—›Ì…","«·Œœ„… «·„⁄«Ê‰…" }));

NEmpD_job_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_job_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_job_Lbl.setText("«·ÊŸÌ›…");

NEmpD_job_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_job_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

NEmpD_work_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_work_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_work_Lbl.setText("«·⁄„· «·ﬁ«∆„ »Â");

NEmpD_work_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_work_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

NEmpD_workAddress_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_workAddress_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_workAddress_Lbl.setText("⁄‰Ê«‰ «·⁄„·");

NEmpD_workAddress_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_workAddress_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

NEmpD_workStartDate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_workStartDate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_workStartDate_Lbl.setText(" «—ÌŒ «· ⁄ÌÌ‰");

NEmpD_insuranceNo_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_insuranceNo_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_insuranceNo_Lbl.setText("«·—ﬁ‰ «· √„Ì‰Ì");

NEmpD_insuranceNo_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_insuranceNo_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

NEmpD_medicalNo_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_medicalNo_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_medicalNo_Lbl.setText("«·—ﬁ„ «·ÿ»Ì");

NEmpD_medicalNo_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_medicalNo_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

NEmpD_rank_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_rank_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_rank_Lbl.setText("«·œ—Ã…");

NEmpD_rank_Box.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_rank_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[]
    {" ", "—∆Ì” ﬁÿ«⁄", "„œÌ— ⁄«„", "„œÌ— ≈œ«—…", "—∆Ì” ﬁ”„" ,"ﬂ»Ì— ›‰ÌÌ‰", "«·√Ê·Ì", "«·À«‰Ì…",
        "«·À«·À…","«·—«»⁄…", "«·Œ«„”…", "«·”«œ”…", "«·”«»⁄…"}));

NEmpD_rankDate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_rankDate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_rankDate_Lbl.setText(" «—ÌŒ «·œ—Ã…");

NEmpD_ordinaryVacaNo_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
NEmpD_ordinaryVacaNo_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
NEmpD_ordinaryVacaNo_Lbl.setText("«·—’Ìœ «·≈⁄ Ì«œÌ");

NEmpD_ordinaryVacaNo_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_ordinaryVacaNo_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

NEmpD_Dept_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_Dept_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
NEmpD_Dept_Field.setEditable(false);
NEmpD_Dept_Field.setBackground(Color.white);

NEmpD_Management_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_Management_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
NEmpD_Management_Field.setEditable(false);
NEmpD_Management_Field.setBackground(Color.white);

NEmpD_GManagement_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_GManagement_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
NEmpD_GManagement_Field.setEditable(false);
NEmpD_GManagement_Field.setBackground(Color.white);

NEmpD_Sector_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
NEmpD_Sector_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
NEmpD_Sector_Field.setEditable(false);
NEmpD_Sector_Field.setBackground(Color.white);

NEmpD_Sector_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
NEmpD_Sector_Bt.addActionListener(new java.awt.event.ActionListener() {
public void actionPerformed(java.awt.event.ActionEvent evt) {
    NEmpD_Sector_BtActionPerformed(evt);
    }
    });

    NEmpD_GManagement_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    NEmpD_GManagement_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NEmpD_GManagement_BtActionPerformed(evt);
        }
    });

    NEmpD_Management_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    NEmpD_Management_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NEmpD_Management_BtActionPerformed(evt);
        }
    });

    NEmpD_Dept_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    NEmpD_Dept_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NEmpD_Dept_BtActionPerformed(evt);
        }
    });

    NEmpD_workStartDate_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NEmpD_workStartDate_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NEmpD_workStartDate_Field.setEditable(false);
    NEmpD_workStartDate_Field.setBackground(Color.white);

    NEmpD_workStartDate_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    NEmpD_workStartDate_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NEmpD_workStartDate_BtActionPerformed(evt);
        }
    });

    NEmpD_rankDate_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    NEmpD_rankDate_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    NEmpD_rankDate_Field.setEditable(false);
    NEmpD_rankDate_Field.setBackground(Color.white);

    NEmpD_rankDate_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    NEmpD_rankDate_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            NEmpD_rankDate_BtActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout NEmpD_jobDataPanelLayout = new javax.swing.GroupLayout(NEmpD_jobDataPanel);
    NEmpD_jobDataPanel.setLayout(NEmpD_jobDataPanelLayout);
    NEmpD_jobDataPanelLayout.setHorizontalGroup(
        NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NEmpD_jobDataPanelLayout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NEmpD_workStartDate_Bt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_rankDate_Bt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(18, 18, 18)
            .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NEmpD_ordinaryVacaNo_Field, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE)
                .addComponent(NEmpD_medicalNo_Field, javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(NEmpD_rank_Box, javax.swing.GroupLayout.Alignment.TRAILING, 0, 183, Short.MAX_VALUE)
                .addComponent(NEmpD_insuranceNo_Field, javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(NEmpD_workStartDate_Field, javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(NEmpD_rankDate_Field, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 183, Short.MAX_VALUE))
            .addGap(27, 27, 27)
            .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(NEmpD_workStartDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_insuranceNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_medicalNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_rank_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_rankDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_ordinaryVacaNo_Lbl))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 134, Short.MAX_VALUE)
            .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NEmpD_Sector_Bt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_GManagement_Bt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_Management_Bt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_Dept_Bt, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(18, 18, 18)
            .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                .addGroup(NEmpD_jobDataPanelLayout.createSequentialGroup()
                    .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(NEmpD_jobGroup_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_Dept_Field)
                        .addComponent(NEmpD_Management_Field)
                        .addComponent(NEmpD_GManagement_Field)
                        .addComponent(NEmpD_Sector_Field))
                    .addGap(23, 23, 23)
                    .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(NEmpD_Dept_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_jobGroup_Lbl)
                        .addComponent(NEmpD_Management_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_GManagement_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_Sector_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(NEmpD_jobDataPanelLayout.createSequentialGroup()
                    .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(NEmpD_job_Field)
                        .addComponent(NEmpD_work_Field)
                        .addComponent(NEmpD_workAddress_Field))
                    .addGap(23, 23, 23)
                    .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(NEmpD_workAddress_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_work_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_job_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))))
            .addGap(39, 39, 39))
    );
    NEmpD_jobDataPanelLayout.setVerticalGroup(
        NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(NEmpD_jobDataPanelLayout.createSequentialGroup()
            .addContainerGap(24, Short.MAX_VALUE)
            .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(NEmpD_jobDataPanelLayout.createSequentialGroup()
                    .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(NEmpD_Sector_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NEmpD_workStartDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NEmpD_Sector_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NEmpD_workStartDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(NEmpD_Sector_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_workStartDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NEmpD_jobDataPanelLayout.createSequentialGroup()
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(NEmpD_insuranceNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(NEmpD_insuranceNo_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(NEmpD_jobDataPanelLayout.createSequentialGroup()
                            .addGap(30, 30, 30)
                            .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(NEmpD_GManagement_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(NEmpD_GManagement_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(NEmpD_GManagement_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGap(1, 1, 1)))
                    .addGap(30, 30, 30)
                    .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(NEmpD_Management_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_medicalNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_medicalNo_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_Management_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addComponent(NEmpD_Management_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, NEmpD_jobDataPanelLayout.createSequentialGroup()
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                    .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(NEmpD_rank_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NEmpD_rank_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(NEmpD_jobDataPanelLayout.createSequentialGroup()
                    .addGap(30, 30, 30)
                    .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(NEmpD_Dept_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(NEmpD_Dept_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NEmpD_Dept_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGap(1, 1, 1)))
            .addGap(27, 27, 27)
            .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NEmpD_jobGroup_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NEmpD_jobGroup_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NEmpD_rankDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NEmpD_rankDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(NEmpD_rankDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(28, 28, 28)
            .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NEmpD_job_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_ordinaryVacaNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_ordinaryVacaNo_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_job_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(30, 30, 30)
            .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NEmpD_work_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_work_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(30, 30, 30)
            .addGroup(NEmpD_jobDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(NEmpD_workAddress_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(NEmpD_workAddress_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    NEmpD_jobGroup_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
    NEmpD_rank_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    //NEmpD_jobDataPanel.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    NEmpD_TabbedPane.addTab("«·»Ì«‰«  «·ÊŸÌ›Ì…", NEmpD_jobDataPanel);

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(NEmpD_ToolBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(NEmpD_TabbedPane, javax.swing.GroupLayout.DEFAULT_SIZE, 1164, Short.MAX_VALUE))
            .addContainerGap())
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(NEmpD_ToolBar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(NEmpD_TabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 537, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(16, Short.MAX_VALUE))
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents

    private void NEmpD_newBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NEmpD_newBtActionPerformed

        ClearAlFields();
    }//GEN-LAST:event_NEmpD_newBtActionPerformed

    @SuppressWarnings("SuspiciousIndentAfterControlStatement")
    private void NEmpD_saveBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NEmpD_saveBtActionPerformed

        try
        {
            if(NEmpD_empNo_Field.getText().trim().equals("")
                    ||NEmpD_workStartDate_Field.getText().trim().equals("")
                    ||NEmpD_birthDate_Field.getText().trim().equals("")
                    ||NEmpD_ordinaryVacaNo_Field.getText().trim().equals(""))
            {
                new Show_Message_Dialog(this,
                "ÌÃ» ≈œŒ«· «·»Ì«‰«  «·√”«”Ì… ÊÂÌ —ﬁ„ «·⁄«„· Ê  «—ÌŒ «·„Ì·«œ Ê  «—ÌŒ «· ⁄ÌÌ‰ Ê —’Ìœ «·√Ã«“«  «·«⁄ Ì«œÌ").setVisible(true);
            }
            else
            {
                Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
                NEmpD_save_conn = new VacationsDB_Connection().getConnection();
                //NEmpD_save_conn = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
                
                //Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
                //NEmpD_save_conn = DriverManager.getConnection("jdbc:odbc:vacationsDB");
                NEmpD_save_pstm1 = NEmpD_save_conn.prepareStatement("insert into empTable2 values(?,?,?,?,?,?,"
                        + "?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");

                 NEmpD_save_pstm1.setInt(1,Integer.parseInt(NEmpD_empNo_Field.getText().trim()));
                
                if(NEmpD_empName_Field.getText().equals(""))
                NEmpD_save_pstm1.setString(2,"NA");
                else NEmpD_save_pstm1.setString(2,NEmpD_empName_Field.getText());

                if(NEmpD_IdNo_Field.getText().equals(""))
                NEmpD_save_pstm1.setString(3,"NA");
                else NEmpD_save_pstm1.setString(3,NEmpD_IdNo_Field.getText());

                //if(NEmpD_birthDate_Field.getText().equals(""))
                //NEmpD_save_pstm1.setString(4,"1900-01-01");
                NEmpD_save_pstm1.setString(4,NEmpD_birthDate_Field.getText());

                if(NEmpD_homeAdd_Field.getText().equals(""))
                NEmpD_save_pstm1.setString(5, "NA");
                else NEmpD_save_pstm1.setString(5,NEmpD_homeAdd_Field.getText());

                if(NEmpD_homeTelNo_Field.getText().equals(""))
                NEmpD_save_pstm1.setString(6, "NA");
                else NEmpD_save_pstm1.setString(6,NEmpD_homeTelNo_Field.getText());

                if(NEmpD_workTelNo_Field.getText().equals(""))
                NEmpD_save_pstm1.setString(7, "NA");
                else NEmpD_save_pstm1.setString(7,NEmpD_workTelNo_Field.getText());

                if(NEmpD_mobileNo_Field.getText().equals(""))
                NEmpD_save_pstm1.setString(8,"NA");
                else NEmpD_save_pstm1.setString(8,NEmpD_mobileNo_Field.getText());

                if(NEmpD_Sector_Field.getText().equals(""))
                NEmpD_selectedSectorNo = 0;
                NEmpD_save_pstm1.setInt(9,NEmpD_selectedSectorNo);

                if(NEmpD_GManagement_Field.getText().equals(""))
                NEmpD_selectedGManagementNo = 0;
                NEmpD_save_pstm1.setInt(10,NEmpD_selectedGManagementNo );

                if(NEmpD_Management_Field.getText().equals(""))
                NEmpD_selectedManagementNo = 0;
                NEmpD_save_pstm1.setInt(11,NEmpD_selectedManagementNo);

                if(NEmpD_Dept_Field.getText().equals(""))
                NEmpD_selectedDeptNo = 0;
                NEmpD_save_pstm1.setInt(12,NEmpD_selectedDeptNo);

                if(NEmpD_workAddress_Field.getText().equals(""))
                NEmpD_save_pstm1.setString(13, "NA");
                else NEmpD_save_pstm1.setString(13,NEmpD_workAddress_Field.getText());

                NEmpD_save_pstm1.setInt(14,NEmpD_jobGroup_Box.getSelectedIndex());

                if(NEmpD_job_Field.getText().equals(""))
                NEmpD_save_pstm1.setString(15, "NA");
                else NEmpD_save_pstm1.setString(15,NEmpD_job_Field.getText());

                if(NEmpD_work_Field.getText().equals(""))
                NEmpD_save_pstm1.setString(16, "NA");
                else NEmpD_save_pstm1.setString(16,NEmpD_work_Field.getText());

                //if(NEmpD_workStartDate_Field.getText().equals(""))
                //NEmpD_save_pstm1.setString(17, "1900-01-01");
                NEmpD_save_pstm1.setString(17,NEmpD_workStartDate_Field.getText());
                
                NEmpD_save_pstm1.setInt(18,NEmpD_rank_Box.getSelectedIndex());

                if(NEmpD_rankDate_Field.getText().equals(""))
                NEmpD_save_pstm1.setString(19, "1900-01-01");
                else NEmpD_save_pstm1.setString(19,NEmpD_rankDate_Field.getText());

                if(NEmpD_insuranceNo_Field.getText().equals(""))
                NEmpD_save_pstm1.setString(20, "NA");
                else NEmpD_save_pstm1.setString(20,NEmpD_insuranceNo_Field.getText());

                if(NEmpD_medicalNo_Field.getText().equals(""))
                NEmpD_save_pstm1.setString(21,"NA");
                else NEmpD_save_pstm1.setString(21,NEmpD_medicalNo_Field.getText());

                NEmpD_save_pstm1.setInt(22,NEmpD_militaryStatus_Box.getSelectedIndex());

                if(NEmpD_militaryStatusDate_Field.getText().equals(""))
                NEmpD_save_pstm1.setString(23,"1900-01-01");
                else NEmpD_save_pstm1.setString(23,NEmpD_militaryStatusDate_Field.getText());

                //if(NEmpD_ordinaryVacaNo_Field.getText().equals(""))
                //NEmpD_save_pstm1.setDouble(24, Double.parseDouble("0"));
                NEmpD_save_pstm1.setDouble(24,Double.parseDouble(NEmpD_ordinaryVacaNo_Field.getText().trim()));

                NEmpD_save_pstm1.setInt(25,(int)7);
                NEmpD_save_pstm1.executeUpdate();
                ////////////////////////////////////////////////////////////////////////////
                String NEmpD_query1 = " select Q_ID from QualificationsTable order by Q_ID";
                NEmpD_HQ_IDStmt = NEmpD_save_conn.createStatement();
                NEmpD_HQ_IDRs = NEmpD_HQ_IDStmt.executeQuery(NEmpD_query1);
                NEmpD_HQ_rowCount = 0;

                while(NEmpD_HQ_IDRs.next())
                {
                    NEmpD_HQ_rowCount = NEmpD_HQ_IDRs.getInt(1);
                }
                NEmpD_HQ_lastRowCount = NEmpD_HQ_rowCount+1;
                ///////////////////////////////////////////////////////////////////////////
                NEmpD_save_pstm2 = NEmpD_save_conn.prepareStatement("insert into QualificationsTable values(?,?,?,?,?,?,?)");

                NEmpD_save_pstm2.setInt(1,NEmpD_HQ_lastRowCount);

                NEmpD_save_pstm2.setInt(2,Integer.parseInt(NEmpD_empNo_Field.getText().trim()));

                if(NEmpD_qualificationDegree_Box.getSelectedIndex()==0)
                NEmpD_qualificationDegree = "NA";
                else NEmpD_qualificationDegree = NEmpD_qualificationDegree_Box.getSelectedItem().toString();
                NEmpD_save_pstm2.setString(3,NEmpD_qualificationDegree);

                if(NEmpD_qualificationName_Field.getText().equals(""))
                NEmpD_qualificationName = "NA";
                else NEmpD_qualificationName = NEmpD_qualificationName_Field.getText();
                NEmpD_save_pstm2.setString(4,NEmpD_qualificationName);

                if(NEmpD_qualificationDept_Field.getText().equals(""))
                NEmpD_qualificationDept = "NA";
                else NEmpD_qualificationDept = NEmpD_qualificationDept_Field.getText();
                NEmpD_save_pstm2.setString(5,NEmpD_qualificationDept);

                if(NEmpD_qualificationYear_Box.getSelectedIndex()==0)
                NEmpD_qualificationYear = 0;
                else NEmpD_qualificationYear = Integer.parseInt(NEmpD_qualificationYear_Box.getSelectedItem().toString());
                NEmpD_save_pstm2.setInt(6,NEmpD_qualificationYear);

                if(NEmpD_qualificationEstimate_Box.getSelectedIndex()==0)
                NEmpD_qualificationEstimate = "NA";
                else NEmpD_qualificationEstimate = NEmpD_qualificationEstimate_Box.getSelectedItem().toString();
                NEmpD_save_pstm2.setString(7,NEmpD_qualificationEstimate);

                NEmpD_save_pstm2.executeUpdate();
                
                NEmpD_save_conn.commit();
                new Show_Message_Dialog(this, " „ Õ›Ÿ «·»Ì«‰« ").setVisible(true);
                
                ClearAlFields();
            }
        }
        catch(SQLException | ClassNotFoundException sqe)
        {
            new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ sqe,"/Vacations_Package/delete.png").setVisible(true);
        }
        finally
        {
            try
            {
                if (NEmpD_save_conn != null) NEmpD_save_conn.close();
                if (NEmpD_save_pstm1 != null) NEmpD_save_pstm1.close();
                if (NEmpD_HQ_IDStmt != null) NEmpD_HQ_IDStmt.close();
                if (NEmpD_HQ_IDRs != null) NEmpD_HQ_IDRs.close();
            }
            catch(SQLException se)
            {}
        }
        
    }//GEN-LAST:event_NEmpD_saveBtActionPerformed

    private void NEmpD_exportBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NEmpD_exportBtActionPerformed

        try
        {
            String NEmpD_filename = "";
            HSSFWorkbook NEmpD_hwb = new HSSFWorkbook();
            HSSFSheet NEmpD_sheet =  NEmpD_hwb.createSheet("new sheet");

            Row NEmpD_rowhead=   NEmpD_sheet.createRow((short)10);
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 0, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"—ﬁ„ «·⁄«„·");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 1, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"≈”„ «·⁄«„·");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 2, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"⁄‰Ê«‰ «·„‰“·");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 3, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·„ƒÂ·");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 4, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«· Œ’’");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 5, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"”‰… «· Œ—Ã");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 6, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·—ﬁ„ «·ﬁÊ„Ì");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 7, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM," ·Ì›Ê‰ «·„‰“·");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 8, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM," ·Ì›Ê‰ «·⁄„·");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 9, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"—ﬁ„ «·„Ê»«Ì·");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 10, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM," «—ÌŒ «·„Ì·«œ");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 11, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·„Êﬁ› „‰ «· Ã‰Ìœ");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 12, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM," «—ÌŒ «· Ã‰Ìœ");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 13, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·ﬁÿ«⁄");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 14, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·≈œ«—… «·⁄«„…");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 15, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·≈œ«—…");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 16, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·ﬁ”„");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 17, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·„Ã„Ê⁄… «·ÊŸÌ›Ì…");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 18, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·ÊŸÌ›…");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 19, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·⁄„· «·ﬁ«∆„ »Â");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 20, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"⁄‰Ê«‰ «·⁄„·");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 21, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM," «—ÌŒ «· ⁄ÌÌ‰");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 22, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·—ﬁ„ «· √„Ì‰Ì");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 23, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·—ﬁ„ «·ÿ»Ì");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 24, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·œ—Ã…");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 25, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM," «—ÌŒ «·œ—Ã…");
            createCell(NEmpD_hwb, NEmpD_rowhead, (short) 26, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·—’Ìœ «·≈⁄ Ì«œÌ");

            HSSFRow NEmpD_row = NEmpD_sheet.createRow((short)11);

            createCell(NEmpD_hwb, NEmpD_row, (short) 0, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_empNo_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 1, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_empName_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 2, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_homeAdd_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 3, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_qualificationName_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 4, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_qualificationDept_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 5, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_qualificationYear_Box.getSelectedItem().toString());
            createCell(NEmpD_hwb, NEmpD_row, (short) 6, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_IdNo_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 7, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_homeTelNo_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 8, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_workTelNo_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 9, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_mobileNo_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 10, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_birthDate_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 11, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_militaryStatus_Box.getSelectedItem().toString());
            createCell(NEmpD_hwb, NEmpD_row, (short) 12, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_militaryStatusDate_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 13, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_Sector_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 14, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_GManagement_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 15, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_Management_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 16, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_Dept_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 17, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_jobGroup_Box.getSelectedItem().toString());
            createCell(NEmpD_hwb, NEmpD_row, (short) 18, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_job_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 19, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_work_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 20, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_workAddress_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 21, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_workStartDate_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 22, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_insuranceNo_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 23, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_medicalNo_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 24, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_rank_Box.getSelectedItem().toString());
            createCell(NEmpD_hwb, NEmpD_row, (short) 25, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_rankDate_Field.getText());
            createCell(NEmpD_hwb, NEmpD_row, (short) 26, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,NEmpD_ordinaryVacaNo_Field.getText());

            JFileChooser NEmpD_c = new JFileChooser();
            int rVal = NEmpD_c.showSaveDialog(NEmpD_Frame_Internal.this);
            if(rVal == JFileChooser.APPROVE_OPTION)
            {
                NEmpD_filename =  NEmpD_c.getCurrentDirectory().toString()+"/"+NEmpD_c.getSelectedFile().getName()+".xls";
            }
            if(rVal == JFileChooser.CANCEL_OPTION)
            {
            }
            try (FileOutputStream NEmpD_fileOut = new FileOutputStream(NEmpD_filename)) {
                NEmpD_hwb.write(NEmpD_fileOut);
            }
            JOptionPane.showMessageDialog(null, " „ Õ›Ÿ «·„·›" ,"Õ‹›‹Ÿ",JOptionPane.INFORMATION_MESSAGE, new ImageIcon("save.png"));
            
            ClearAlFields();
        }
        catch ( IOException ex )
        {
            new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ ex,"/Vacations_Package/delete.png").setVisible(true);
        }
    }//GEN-LAST:event_NEmpD_exportBtActionPerformed

    private void NEmpD_birthDate_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NEmpD_birthDate_BtActionPerformed

        NEmpD_birthDate_Field.setText(new DatePickerFrame(NEmpD_Frame_Internal.this).setPickedDate());
    }//GEN-LAST:event_NEmpD_birthDate_BtActionPerformed

    private void NEmpD_militaryStatusDate_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NEmpD_militaryStatusDate_BtActionPerformed
        NEmpD_militaryStatusDate_Field.setText(new DatePickerFrame(NEmpD_Frame_Internal.this).setPickedDate());
    }//GEN-LAST:event_NEmpD_militaryStatusDate_BtActionPerformed

    private void NEmpD_Sector_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NEmpD_Sector_BtActionPerformed

        ww = new String[3];
        ww = new showTableToSelect(this,"Sectors",0).getSelectedData();
        if(!ww[0].equals(""))  
        {    
        
            NEmpD_selectedSectorNo = Integer.parseInt(ww[0]);
            NEmpD_Sector_Field.setText(ww[1]);
            NEmpD_GManagement_Field.setText("");
            NEmpD_Management_Field.setText("");
            NEmpD_Dept_Field.setText("");
        }
    }//GEN-LAST:event_NEmpD_Sector_BtActionPerformed

    private void NEmpD_GManagement_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NEmpD_GManagement_BtActionPerformed

        if(!NEmpD_Sector_Field.getText().equals(""))
        {
            ww = new String[3];
            ww = new showTableToSelect(this,"generalManagements",NEmpD_selectedSectorNo).getSelectedData();
            if(!ww[0].equals(""))  
            {
                NEmpD_selectedGManagementNo = Integer.parseInt( ww[0]);
                NEmpD_GManagement_Field.setText(ww[1]);
                NEmpD_Management_Field.setText("");
                NEmpD_Dept_Field.setText("");
            }
        }
    }//GEN-LAST:event_NEmpD_GManagement_BtActionPerformed

    private void NEmpD_Management_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NEmpD_Management_BtActionPerformed

        ww = new String[3];
        ww = new showTableToSelect(this,"managements",NEmpD_selectedGManagementNo).getSelectedData();
        if(!ww[0].equals(""))  
        {
            NEmpD_selectedManagementNo = Integer.parseInt( ww[0]);
            NEmpD_Management_Field.setText(ww[1]);
            NEmpD_Dept_Field.setText("");
        }
    }//GEN-LAST:event_NEmpD_Management_BtActionPerformed

    private void NEmpD_Dept_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NEmpD_Dept_BtActionPerformed

        ww = new String[3];
        ww = new showTableToSelect(this,"departments",NEmpD_selectedManagementNo).getSelectedData();
        if(!ww[0].equals(""))  
        {
            NEmpD_selectedDeptNo = Integer.parseInt( ww[0]);
            NEmpD_Dept_Field.setText(ww[1]);
        }
    }//GEN-LAST:event_NEmpD_Dept_BtActionPerformed

    private void NEmpD_workStartDate_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NEmpD_workStartDate_BtActionPerformed
        NEmpD_workStartDate_Field.setText(new DatePickerFrame(NEmpD_Frame_Internal.this).setPickedDate());
    }//GEN-LAST:event_NEmpD_workStartDate_BtActionPerformed

    private void NEmpD_rankDate_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NEmpD_rankDate_BtActionPerformed

        NEmpD_rankDate_Field.setText(new DatePickerFrame(NEmpD_Frame_Internal.this).setPickedDate());
    }//GEN-LAST:event_NEmpD_rankDate_BtActionPerformed

    private void NEmpD_newBt1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NEmpD_newBt1ActionPerformed
        try 
        {        
            setClosed(true);
        } 
        catch (PropertyVetoException ex) 
        {
            new SQL_ErrorMessag_Dialog(this ,"PropertyVetoException Error : "+ ex,"/Vacations_Package/delete.png").setVisible(true);
        }
    }//GEN-LAST:event_NEmpD_newBt1ActionPerformed

    private static void createCell(HSSFWorkbook wb, Row row, short column, short halign, short valign, String value)
	{
		Cell cell = row.createCell(column);
		cell.setCellValue(value);
		CellStyle cellStyle = wb.createCellStyle();
		cellStyle.setAlignment(halign);
		cellStyle.setVerticalAlignment(valign);

		cellStyle.setBorderBottom(CellStyle.BORDER_MEDIUM);
		//cellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
		cellStyle.setBorderLeft(CellStyle.BORDER_MEDIUM);
		//cellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
		cellStyle.setBorderRight(CellStyle.BORDER_MEDIUM);
		//cellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
		cellStyle.setBorderTop(CellStyle.BORDER_MEDIUM);
		//cellStyle.setBorderTop(CellStyle.BORDER_MEDIUM_DASHED);
		//cellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		cell.setCellStyle(cellStyle);
	}
    
    private void ClearAlFields()
            
    {
        NEmpD_Dept_Field.setText("");NEmpD_GManagement_Field.setText("");NEmpD_IdNo_Field.setText("");NEmpD_birthDate_Field.setText("");
        NEmpD_Sector_Field.setText("");NEmpD_empName_Field.setText("");NEmpD_empNo_Field.setText("");NEmpD_homeAdd_Field.setText("");
        NEmpD_homeTelNo_Field.setText("");NEmpD_insuranceNo_Field.setText("");NEmpD_jobGroup_Box.setSelectedIndex(0);NEmpD_job_Field.setText("");
        NEmpD_medicalNo_Field.setText("");NEmpD_mobileNo_Field.setText("");NEmpD_qualificationDept_Field.setText("");
        NEmpD_qualificationName_Field.setText("");NEmpD_qualificationYear_Box.setSelectedIndex(0);NEmpD_workTelNo_Field.setText("");
        NEmpD_work_Field.setText("");NEmpD_ordinaryVacaNo_Field.setText("");NEmpD_workAddress_Field.setText("");NEmpD_rank_Box.setSelectedIndex(0);
        NEmpD_militaryStatus_Box.setSelectedIndex(0);NEmpD_TabbedPane.setSelectedIndex(0);NEmpD_empNo_Field.requestFocus();
        NEmpD_qualificationDegree_Box.setSelectedIndex(0);NEmpD_qualificationEstimate_Box.setSelectedIndex(0);NEmpD_Management_Field.setText("");
        NEmpD_militaryStatusDate_Field.setText("");NEmpD_workStartDate_Field.setText("");NEmpD_rankDate_Field.setText("");
    }
    
    
    
    
    private int NEmpD_selectedSectorNo,NEmpD_selectedDeptNo,NEmpD_selectedManagementNo,NEmpD_selectedGManagementNo,NEmpD_HQ_rowCount,NEmpD_HQ_lastRowCount,
                NEmpD_qualificationYear;
    private Statement NEmpD_HQ_IDStmt;
    private ResultSet NEmpD_HQ_IDRs;
   
    private PreparedStatement NEmpD_save_pstm1,NEmpD_save_pstm2;
    private String NEmpD_qualificationName,NEmpD_qualificationDept,NEmpD_qualificationDegree,NEmpD_qualificationEstimate;
    private Connection NEmpD_save_conn;
    private String [] ww;
  
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton NEmpD_Dept_Bt;
    private javax.swing.JTextField NEmpD_Dept_Field;
    private javax.swing.JLabel NEmpD_Dept_Lbl;
    private javax.swing.JButton NEmpD_GManagement_Bt;
    private javax.swing.JTextField NEmpD_GManagement_Field;
    private javax.swing.JLabel NEmpD_GManagement_Lbl;
    private javax.swing.JTextField NEmpD_IdNo_Field;
    private javax.swing.JLabel NEmpD_IdNo_Lbl;
    private javax.swing.JButton NEmpD_Management_Bt;
    private javax.swing.JTextField NEmpD_Management_Field;
    private javax.swing.JLabel NEmpD_Management_Lbl;
    private javax.swing.JButton NEmpD_Sector_Bt;
    private javax.swing.JTextField NEmpD_Sector_Field;
    private javax.swing.JLabel NEmpD_Sector_Lbl;
    private javax.swing.JTabbedPane NEmpD_TabbedPane;
    private javax.swing.JToolBar NEmpD_ToolBar;
    private javax.swing.JButton NEmpD_birthDate_Bt;
    private javax.swing.JTextField NEmpD_birthDate_Field;
    private javax.swing.JLabel NEmpD_birthDate_Lbl;
    private javax.swing.JTextField NEmpD_empName_Field;
    private javax.swing.JLabel NEmpD_empName_Lbl;
    private javax.swing.JTextField NEmpD_empNo_Field;
    private javax.swing.JLabel NEmpD_empNo_Lbl;
    private javax.swing.JButton NEmpD_exportBt;
    private javax.swing.JTextField NEmpD_homeAdd_Field;
    private javax.swing.JLabel NEmpD_homeAdd_Lbl;
    private javax.swing.JTextField NEmpD_homeTelNo_Field;
    private javax.swing.JLabel NEmpD_homeTelNo_Lbl;
    private javax.swing.JTextField NEmpD_insuranceNo_Field;
    private javax.swing.JLabel NEmpD_insuranceNo_Lbl;
    private javax.swing.JPanel NEmpD_jobDataPanel;
    private javax.swing.JComboBox NEmpD_jobGroup_Box;
    private javax.swing.JLabel NEmpD_jobGroup_Lbl;
    private javax.swing.JTextField NEmpD_job_Field;
    private javax.swing.JLabel NEmpD_job_Lbl;
    private javax.swing.JTextField NEmpD_medicalNo_Field;
    private javax.swing.JLabel NEmpD_medicalNo_Lbl;
    private javax.swing.JButton NEmpD_militaryStatusDate_Bt;
    private javax.swing.JTextField NEmpD_militaryStatusDate_Field;
    private javax.swing.JLabel NEmpD_militaryStatusDate_Lbl;
    private javax.swing.JComboBox NEmpD_militaryStatus_Box;
    private javax.swing.JLabel NEmpD_militaryStatus_Lbl;
    private javax.swing.JTextField NEmpD_mobileNo_Field;
    private javax.swing.JLabel NEmpD_mobileNo_Lbl;
    private javax.swing.JButton NEmpD_newBt;
    private javax.swing.JButton NEmpD_newBt1;
    private javax.swing.JTextField NEmpD_ordinaryVacaNo_Field;
    private javax.swing.JLabel NEmpD_ordinaryVacaNo_Lbl;
    private javax.swing.JPanel NEmpD_personalDataPanel;
    private javax.swing.JComboBox NEmpD_qualificationDegree_Box;
    private javax.swing.JLabel NEmpD_qualificationDegree_Lbl;
    private javax.swing.JTextField NEmpD_qualificationDept_Field;
    private javax.swing.JLabel NEmpD_qualificationDept_Lbl;
    private javax.swing.JComboBox NEmpD_qualificationEstimate_Box;
    private javax.swing.JLabel NEmpD_qualificationEstimate_Lbl;
    private javax.swing.JTextField NEmpD_qualificationName_Field;
    private javax.swing.JLabel NEmpD_qualificationName_Lbl;
    private javax.swing.JComboBox NEmpD_qualificationYear_Box;
    private javax.swing.JLabel NEmpD_qualificationYear_Lbl;
    private javax.swing.JButton NEmpD_rankDate_Bt;
    private javax.swing.JTextField NEmpD_rankDate_Field;
    private javax.swing.JLabel NEmpD_rankDate_Lbl;
    private javax.swing.JComboBox NEmpD_rank_Box;
    private javax.swing.JLabel NEmpD_rank_Lbl;
    private javax.swing.JButton NEmpD_saveBt;
    private javax.swing.JTextField NEmpD_workAddress_Field;
    private javax.swing.JLabel NEmpD_workAddress_Lbl;
    private javax.swing.JButton NEmpD_workStartDate_Bt;
    private javax.swing.JTextField NEmpD_workStartDate_Field;
    private javax.swing.JLabel NEmpD_workStartDate_Lbl;
    private javax.swing.JTextField NEmpD_workTelNo_Field;
    private javax.swing.JLabel NEmpD_workTelNo_Lbl;
    private javax.swing.JTextField NEmpD_work_Field;
    private javax.swing.JLabel NEmpD_work_Lbl;
    // End of variables declaration//GEN-END:variables
}
