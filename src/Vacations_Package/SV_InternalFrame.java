/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Vacations_Package;

import java.awt.Color;
import java.awt.Component;
import java.awt.ComponentOrientation;
import java.awt.Container;
import java.awt.Font;
import java.beans.PropertyVetoException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
/**
 *
 * @author Mos3b
 */
public class SV_InternalFrame extends javax.swing.JInternalFrame 
{
    public SV_InternalFrame() 
    {
        initComponents();
        SV_saveBt.setEnabled(false);
        SV_delete_Bt.setEnabled(false);
        
        int year = Calendar.getInstance().get(Calendar.YEAR);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        
        Calendar s_cal = Calendar.getInstance();
        s_cal.set(year, 0, 1);
        Calendar e_cal = Calendar.getInstance();
        e_cal.set(year, 11, 31);
        Start_ofThisYear_Date = sdf.format(s_cal.getTime());
        End_ofThisYear_Date = sdf.format(e_cal.getTime());
        
        SV_empName_Field.setEditable(false); SV_empName_Field.setBackground(Color.WHITE);
        SV_empManagment_Field.setEditable(false); SV_empManagment_Field.setBackground(Color.WHITE);
        SV_OrdinaryReset_Field.setEditable(false); SV_OrdinaryReset_Field.setBackground(Color.WHITE);
        SV_EmergancyReset_Field.setEditable(false); SV_EmergancyReset_Field.setBackground(Color.WHITE);
        SV_medical_Field.setEditable(false); SV_medical_Field.setBackground(Color.WHITE);
        SV_VStartDate_Field.setEditable(false); SV_VStartDate_Field.setBackground(Color.WHITE);
        SV_VEndDate_Field.setEditable(false); SV_VEndDate_Field.setBackground(Color.WHITE);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        SV_ToolBar = new javax.swing.JToolBar();
        SV_newBt = new javax.swing.JButton();
        SV_searchBt = new javax.swing.JButton();
        SV_saveBt = new javax.swing.JButton();
        SV_exitBt = new javax.swing.JButton();
        SV_Panel = new javax.swing.JPanel();
        SV_ScrollPane = new javax.swing.JScrollPane();
        SV_table = new javax.swing.JTable();
        SV_empDataPanel = new javax.swing.JPanel();
        SV_empNo_Lbl = new javax.swing.JLabel();
        SV_empNo_Field = new javax.swing.JTextField();
        SV_empName_Lbl = new javax.swing.JLabel();
        SV_empName_Field = new javax.swing.JTextField();
        SV_empManagment_Field = new javax.swing.JTextField();
        SV_empManagment_Lbl = new javax.swing.JLabel();
        SV_OrdinaryReset_Lbl = new javax.swing.JLabel();
        SV_OrdinaryReset_Field = new javax.swing.JTextField();
        SV_EmergancyReset_Lbl = new javax.swing.JLabel();
        SV_EmergancyReset_Field = new javax.swing.JTextField();
        SV_medical_Lbl = new javax.swing.JLabel();
        SV_medical_Field = new javax.swing.JTextField();
        SV_EmpName_Bt = new javax.swing.JButton();
        SV_VacationCriteriaPanel = new javax.swing.JPanel();
        SV_VStartDate_Lbl = new javax.swing.JLabel();
        SV_VStartDate_Field = new javax.swing.JTextField();
        SV_VEndDate_Lbl = new javax.swing.JLabel();
        SV_VEndDate_Field = new javax.swing.JTextField();
        SV_VType_Lbl = new javax.swing.JLabel();
        SV_VType_Box = new javax.swing.JComboBox();
        SV_delete_Bt = new javax.swing.JButton();
        SV_add_Bt = new javax.swing.JButton();
        SV_VStartDate_Bt = new javax.swing.JButton();
        SV_VEndDate_Bt = new javax.swing.JButton();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Query Employees Data");

        SV_ToolBar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        SV_ToolBar.setRollover(true);
        SV_ToolBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        SV_newBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        SV_newBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/new.png"))); // NOI18N
        SV_newBt.setText("  New  ");
        SV_newBt.setToolTipText("New Employee Data");
        SV_newBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        SV_newBt.setFocusable(false);
        SV_newBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        SV_newBt.setMaximumSize(new java.awt.Dimension(80, 50));
        SV_newBt.setPreferredSize(new java.awt.Dimension(70, 50));
        SV_newBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        SV_newBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SV_newBtActionPerformed(evt);
            }
        });
        SV_ToolBar.add(SV_newBt);

        SV_searchBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        SV_searchBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
        SV_searchBt.setText("Search");
        SV_searchBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        SV_searchBt.setFocusable(false);
        SV_searchBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        SV_searchBt.setMaximumSize(new java.awt.Dimension(80, 50));
        SV_searchBt.setMinimumSize(new java.awt.Dimension(45, 45));
        SV_searchBt.setPreferredSize(new java.awt.Dimension(70, 50));
        SV_searchBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        SV_searchBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SV_searchBtActionPerformed(evt);
            }
        });
        SV_ToolBar.add(SV_searchBt);

        SV_saveBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        SV_saveBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/save.png"))); // NOI18N
        SV_saveBt.setText("Save");
        SV_saveBt.setToolTipText("Export Employee Data");
        SV_saveBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        SV_saveBt.setFocusable(false);
        SV_saveBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        SV_saveBt.setMaximumSize(new java.awt.Dimension(80, 50));
        SV_saveBt.setPreferredSize(new java.awt.Dimension(70, 50));
        SV_saveBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        SV_saveBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SV_saveBtActionPerformed(evt);
            }
        });
        SV_ToolBar.add(SV_saveBt);

        SV_exitBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        SV_exitBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/exit.png"))); // NOI18N
        SV_exitBt.setText("  Exit  ");
        SV_exitBt.setToolTipText("New Employee Data");
        SV_exitBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        SV_exitBt.setFocusable(false);
        SV_exitBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        SV_exitBt.setMaximumSize(new java.awt.Dimension(80, 50));
        SV_exitBt.setPreferredSize(new java.awt.Dimension(70, 50));
        SV_exitBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        SV_exitBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SV_exitBtActionPerformed(evt);
            }
        });
        SV_ToolBar.add(SV_exitBt);

        SV_ScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        SV_ScrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        SV_tableModel = new javax.swing.table.DefaultTableModel(
            new Object [][]
            {},
            new String []
            {
                "—ﬁ„ «·⁄«„·","≈”„ «·⁄«„·","»œ«Ì… «·√Ã«“…","‰Â«Ì… «·√Ã«“…","‰Ê⁄ «·√Ã«“…","⁄œœ «·√Ì«„"
            }
        )
        {public boolean isCellEditable(int row, int column){return false;}}
        ;
        SV_table.setModel(SV_tableModel);

        SV_table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        /*
        SV_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][]
            {

                { null,null,null,null,null,null}},
            new String []
            {
                "—ﬁ„ ”Ã· «·„ƒÂ·","≈”„ «·„ƒÂ·", "œ—Ã… «·„ƒÂ·", "«· Œ’’", " «—ÌŒ «·Õ’Ê· ⁄·ÌÂ","«· ﬁœÌ— «·⁄«„"

            }
        )
        {public boolean isCellEditable(int row, int column){return false;}}
    );
    */
    SV_table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
    SV_ScrollPane.setViewportView(SV_table);
    SV_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    SV_table.setDefaultRenderer(Object.class, new WidthRenderer());

    SV_empDataPanel.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    SV_empNo_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    SV_empNo_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    SV_empNo_Lbl.setText("—ﬁ„ «·⁄«„·");

    SV_empNo_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    SV_empNo_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    SV_empNo_Field.requestFocus();
    SV_empNo_Field.addKeyListener(new java.awt.event.KeyAdapter() {
        public void keyTyped(java.awt.event.KeyEvent evt) {
            SV_empNo_FieldKeyTyped(evt);
        }
    });

    SV_empName_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    SV_empName_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    SV_empName_Lbl.setText("≈”„ «·⁄«„·");

    SV_empName_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    SV_empName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    SV_empManagment_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    SV_empManagment_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    SV_empManagment_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    SV_empManagment_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    SV_empManagment_Lbl.setText("«·≈œ«—…");

    SV_OrdinaryReset_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    SV_OrdinaryReset_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    SV_OrdinaryReset_Lbl.setText("„ »ﬁÌ «·≈⁄ Ì«œÌ");

    SV_OrdinaryReset_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    SV_OrdinaryReset_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    SV_empNo_Field.requestFocus();

    SV_EmergancyReset_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    SV_EmergancyReset_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    SV_EmergancyReset_Lbl.setText("„ »ﬁÌ «·⁄«—÷…");

    SV_EmergancyReset_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    SV_EmergancyReset_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    SV_empNo_Field.requestFocus();

    SV_medical_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    SV_medical_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    SV_medical_Lbl.setText("«·„—÷Ì");

    SV_medical_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    SV_medical_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    SV_empNo_Field.requestFocus();

    SV_EmpName_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    SV_EmpName_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            SV_EmpName_BtActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout SV_empDataPanelLayout = new javax.swing.GroupLayout(SV_empDataPanel);
    SV_empDataPanel.setLayout(SV_empDataPanelLayout);
    SV_empDataPanelLayout.setHorizontalGroup(
        SV_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(SV_empDataPanelLayout.createSequentialGroup()
            .addContainerGap(54, Short.MAX_VALUE)
            .addGroup(SV_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(SV_empDataPanelLayout.createSequentialGroup()
                    .addComponent(SV_empManagment_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 478, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(SV_empManagment_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE))
                .addGroup(SV_empDataPanelLayout.createSequentialGroup()
                    .addComponent(SV_medical_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(SV_medical_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(SV_EmergancyReset_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(SV_EmergancyReset_Lbl)
                    .addGap(79, 79, 79)))
            .addGap(24, 24, 24)
            .addGroup(SV_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(SV_empDataPanelLayout.createSequentialGroup()
                    .addComponent(SV_EmpName_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(18, 18, 18)
                    .addComponent(SV_empName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(SV_empName_Lbl))
                .addGroup(SV_empDataPanelLayout.createSequentialGroup()
                    .addComponent(SV_OrdinaryReset_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(SV_OrdinaryReset_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(65, 65, 65)
                    .addComponent(SV_empNo_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(SV_empNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGap(52, 52, 52))
    );
    SV_empDataPanelLayout.setVerticalGroup(
        SV_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(SV_empDataPanelLayout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(SV_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addGroup(SV_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SV_empManagment_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SV_empManagment_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(SV_empDataPanelLayout.createSequentialGroup()
                    .addGroup(SV_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(SV_empNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(SV_empNo_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(SV_OrdinaryReset_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(SV_OrdinaryReset_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(SV_EmergancyReset_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(SV_EmergancyReset_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(SV_medical_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(SV_medical_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(20, 20, 20)
                    .addGroup(SV_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(SV_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(SV_empName_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(SV_empName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(SV_EmpName_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))))
            .addContainerGap(20, Short.MAX_VALUE))
    );

    SV_VacationCriteriaPanel.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    SV_VStartDate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    SV_VStartDate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    SV_VStartDate_Lbl.setText("»œ«Ì… «·√Ã«“…");

    SV_VStartDate_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    SV_VStartDate_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    SV_empNo_Field.requestFocus();

    SV_VEndDate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    SV_VEndDate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    SV_VEndDate_Lbl.setText("‰Â«Ì… «·√Ã«“…");

    SV_VEndDate_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    SV_VEndDate_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    SV_empNo_Field.requestFocus();

    SV_VType_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    SV_VType_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    SV_VType_Lbl.setText("‰Ê⁄ «·√Ã«“…");

    SV_VType_Box.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    SV_VType_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[]
        { " ","≈⁄ Ì«œÌ","‰’› ÌÊ„","⁄«—÷…","„—÷Ì" }));

SV_delete_Bt.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
SV_delete_Bt.setText("Õ–›");
SV_delete_Bt.addActionListener(new java.awt.event.ActionListener() {
    public void actionPerformed(java.awt.event.ActionEvent evt) {
        SV_delete_BtActionPerformed(evt);
    }
    });

    SV_add_Bt.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    SV_add_Bt.setText("≈÷«›…");
    SV_add_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            SV_add_BtActionPerformed(evt);
        }
    });

    SV_VStartDate_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    SV_VStartDate_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            SV_VStartDate_BtActionPerformed(evt);
        }
    });

    SV_VEndDate_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    SV_VEndDate_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            SV_VEndDate_BtActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout SV_VacationCriteriaPanelLayout = new javax.swing.GroupLayout(SV_VacationCriteriaPanel);
    SV_VacationCriteriaPanel.setLayout(SV_VacationCriteriaPanelLayout);
    SV_VacationCriteriaPanelLayout.setHorizontalGroup(
        SV_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, SV_VacationCriteriaPanelLayout.createSequentialGroup()
            .addGap(18, 18, 18)
            .addComponent(SV_delete_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
            .addComponent(SV_add_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 38, Short.MAX_VALUE)
            .addComponent(SV_VType_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(SV_VType_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(66, 66, 66)
            .addComponent(SV_VEndDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(SV_VEndDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(SV_VEndDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(62, 62, 62)
            .addComponent(SV_VStartDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(SV_VStartDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(SV_VStartDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(30, Short.MAX_VALUE))
    );
    SV_VacationCriteriaPanelLayout.setVerticalGroup(
        SV_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(SV_VacationCriteriaPanelLayout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(SV_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(SV_VEndDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(SV_VStartDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(SV_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SV_VStartDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SV_VStartDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SV_VEndDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SV_VEndDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SV_VType_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SV_VType_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SV_delete_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SV_add_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap(20, Short.MAX_VALUE))
    );

    SV_VType_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout SV_PanelLayout = new javax.swing.GroupLayout(SV_Panel);
    SV_Panel.setLayout(SV_PanelLayout);
    SV_PanelLayout.setHorizontalGroup(
        SV_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(SV_PanelLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(SV_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(SV_VacationCriteriaPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(SV_empDataPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGap(17, 17, 17))
        .addGroup(SV_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SV_PanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(SV_ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 1134, Short.MAX_VALUE)
                .addContainerGap()))
    );
    SV_PanelLayout.setVerticalGroup(
        SV_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(SV_PanelLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(SV_empDataPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(SV_VacationCriteriaPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(320, Short.MAX_VALUE))
        .addGroup(SV_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SV_PanelLayout.createSequentialGroup()
                .addGap(244, 244, 244)
                .addComponent(SV_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 295, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
    );

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(SV_ToolBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(SV_Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap())
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(SV_ToolBar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(SV_Panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents

    private void SV_newBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SV_newBtActionPerformed
        ClearAllFields();
    }//GEN-LAST:event_SV_newBtActionPerformed
    
    private void SV_searchBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SV_searchBtActionPerformed
        if(SV_empNo_Field.getText().equals(""))
	{
            new Show_Message_Dialog(this,"„‰ ›÷·ﬂ √œŒ· —ﬁ„ «·⁄«„· √Ê·«").setVisible(true);
        }
	else
	{
            try
            { 
		SV_OrdinaryReset_Field.setText("");
		SV_EmergancyReset_Field.setText("");
		SV_medical_Field.setText(""); 
		SV_empName_Field.setText("");
		SV_empManagment_Field.setText("");
                  
                Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
                SV_search_Conn = new VacationsDB_Connection().getConnection();
                //SV_search_Conn = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
            
		//Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
		//SV_search_Conn = DriverManager.getConnection("jdbc:odbc:vacationsDB");     
		String SV_empData_query = " SELECT empTable2.empName,managements.managementName,empTable2.noOfkindA "
					 + " from (empTable2 "
					 + "inner join managements on empTable2.managementNo = managements.managementNo) "
					 + " where empNo = " + Integer.parseInt( SV_empNo_Field.getText().trim());
		SV_search_Stmt = SV_search_Conn.createStatement();
		SV_search_RS = SV_search_Stmt.executeQuery(SV_empData_query);
                             
		while(SV_search_RS.next())
		{
                    SV_empName_Field.setText(SV_search_RS.getString(1));
                    SV_empManagment_Field.setText(SV_search_RS.getString(2));
                    SV_ordinaryVBalance = SV_search_RS.getInt(3);
		}	   
		String get_emp_Vdata = " SELECT vTypeId,noOfDays FROM vacations "
                                     + " where empNo = " + Integer.parseInt( SV_empNo_Field.getText().trim())
                                     + " and vStartDayDate >= ?"
                                     + " and vEndDayDate <= ? order by vacations.empNo";
                   
		SV_search_Vdata_PStmt = SV_search_Conn.prepareStatement(get_emp_Vdata);
		SV_search_Vdata_PStmt.setString(1,Start_ofThisYear_Date);
                SV_search_Vdata_PStmt.setString(2,End_ofThisYear_Date);
                
                SV_search_Vdata_RS=SV_search_Vdata_PStmt.executeQuery();
                             
		while(SV_search_Vdata_RS.next())
		{
                    SV_vacationType = SV_search_Vdata_RS.getInt(1);
                    SV_vacationDays =  SV_search_Vdata_RS.getDouble(2);
                    
                    switch (SV_vacationType) 
                    {
                        case 1:
                            SV_allOrdinaryV = SV_allOrdinaryV + SV_vacationDays;
                            break;
                        case 2:
                            SV_allEmergancyV = SV_allEmergancyV + SV_vacationDays;
                            break;
                        case 3:
                            SV_allMedicalV = SV_allMedicalV + SV_vacationDays;
                            break;
                    }    
		}  
                		
		SV_resetOrdinaryV = SV_ordinaryVBalance - SV_allOrdinaryV; 				
		EmergancyV = (int) SV_allEmergancyV;  
		SV_resetEmergancyV = 7 - EmergancyV; 
		MedicalV = (int) SV_allMedicalV;
		SV_OrdinaryReset_Field.setText(""+ SV_resetOrdinaryV);
		SV_EmergancyReset_Field.setText(""+ SV_resetEmergancyV);
		SV_medical_Field.setText(""+ MedicalV);	
					
		if(SV_resetOrdinaryV < 10 && SV_resetOrdinaryV >= 5)
		SV_OrdinaryReset_Field.setBackground( Color.YELLOW);
		else if(SV_resetOrdinaryV < 5)
		SV_OrdinaryReset_Field.setBackground(Color.RED);
		else SV_OrdinaryReset_Field.setBackground(Color.WHITE);
                          
		if(SV_resetEmergancyV < 4 && SV_resetEmergancyV >= 2)
		SV_EmergancyReset_Field.setBackground( Color.YELLOW);
		else if(SV_resetEmergancyV < 2)
		SV_EmergancyReset_Field.setBackground(Color.RED);
		else SV_EmergancyReset_Field.setBackground(Color.WHITE);
            }
            catch(SQLException | ClassNotFoundException sqe)
            {
                new Show_Message_Dialog(this,"SQl error"+ sqe).setVisible(true);
            } 
					
	} 
	SV_allOrdinaryV=0;SV_allMedicalV=0;SV_allEmergancyV=0; 
    }//GEN-LAST:event_SV_searchBtActionPerformed
    
    private void SV_saveBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SV_saveBtActionPerformed
        if(SV_tableModel.getRowCount()==0)
	{
            new Show_Message_Dialog(this,"„‰ ›÷·ﬂ √ﬂ„· »Ì«‰«  «·√Ã«“… √Ê·«").setVisible(true);
        }
	else
	{
            try
            { 
                Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
                SV_save_Conn = new VacationsDB_Connection().getConnection();
                //SV_save_Conn = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
            
		//Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
		//SV_save_Conn = DriverManager.getConnection("jdbc:odbc:vacationsDB");     	
		String SV_save_Query = " select vNo from vacations order by vNo";
		SV_save_getVNoStmt = SV_save_Conn.createStatement();
		SV_save_getVNoRs = SV_save_getVNoStmt.executeQuery(SV_save_Query);
		SV_rowCount=0;
                         
		while(SV_save_getVNoRs.next())
		{
                    SV_rowCount = SV_save_getVNoRs.getInt(1);   
		}   
		SV_lastRowCount = SV_rowCount+1;
               
		for(int  i=0  ; i < SV_tableModel.getRowCount();i++)
		{
                    String dayNames[] = new DateFormatSymbols().getWeekdays();
                           
                    int [] startDayName;// = new int[3];
                    int [] endDayName ;//= new int[3];
                              
                    int VEmpNo = Integer.parseInt( SV_tableModel.getValueAt(i,0).toString());
                    startDayName = getVDate(SV_tableModel.getValueAt(i,2).toString());
                    endDayName = getVDate(SV_tableModel.getValueAt(i,3).toString());
                    SV_SDate = new GregorianCalendar(startDayName[2],startDayName[1]-1,startDayName[0]);
                    SV_EDate = new GregorianCalendar(endDayName[2],endDayName[1]-1,endDayName[0]);
                    double VNoOfDays = Double.parseDouble( SV_tableModel.getValueAt(i,5).toString());
					
                    SV_save_Vpstm = SV_save_Conn.prepareStatement("insert into vacations values(?,?,?,?,?,?,?,?)");

                    SV_save_Vpstm.setInt(1,SV_lastRowCount+i);
                    SV_save_Vpstm.setInt(2,VEmpNo);
                    SV_save_Vpstm.setString(3,dayNames[SV_SDate.get(Calendar.DAY_OF_WEEK)]);
                    SV_save_Vpstm.setString(4,dayNames[SV_EDate.get(Calendar.DAY_OF_WEEK)]);
                    SV_save_Vpstm.setObject(5,SV_tableModel.getValueAt(i,2));
                    SV_save_Vpstm.setObject(6,SV_tableModel.getValueAt(i,3));
                    SV_save_Vpstm.setDouble(7,VNoOfDays);
                    SV_save_Vpstm.setInt(8,getVType(SV_tableModel.getValueAt(i,4).toString()));
                    
                    SV_save_Vpstm.executeUpdate();
		}
                SV_save_Conn.commit();
                new Show_Message_Dialog(this," „ Õ›Ÿ «·»Ì«‰« ").setVisible(true);
		              
		SV_saveBt.setEnabled(false);
                SV_add_Bt.setEnabled(true); 
		SV_delete_Bt.setEnabled(true);    
		SV_OrdinaryReset_Field.setText("");
		SV_EmergancyReset_Field.setText("");
		SV_medical_Field.setText(""); 
		SV_empName_Field.setText("");
		SV_empManagment_Field.setText("");
                SV_empNo_Field.setText("");
                			
		if(SV_tableModel.getRowCount()>0)
		{
                    while (SV_tableModel.getRowCount() > 0)
                    {
                        SV_tableModel.removeRow(0);
                    }
		}
		SV_empNo_Field.requestFocus();	
            }
					
            catch(SQLException | ClassNotFoundException sqe)
            {
                new Show_Message_Dialog(this,"Error : "+sqe).setVisible(true);
             }
            finally
            {
                try
		{
                    if (SV_save_Conn != null) SV_save_Conn.close();
                    if (SV_save_getVNoStmt != null) SV_save_getVNoStmt.close();
                    if (SV_save_Vpstm != null) SV_save_Vpstm.close();
                    if (SV_save_getVNoRs != null) SV_save_getVNoRs.close();
		}
		catch(SQLException se)
		{}
            }	 
	}

    }//GEN-LAST:event_SV_saveBtActionPerformed
    
    private void SV_exitBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SV_exitBtActionPerformed
        try 
        {        
            setClosed(true);
        } 
        catch (PropertyVetoException ex) 
        {
            new SQL_ErrorMessag_Dialog(this ,"PropertyVetoException Error : "+ ex,"/Vacations_Package/delete.png").setVisible(true);
        }
    }//GEN-LAST:event_SV_exitBtActionPerformed

    private void SV_empNo_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_SV_empNo_FieldKeyTyped
        char ch=evt.getKeyChar();
        if(ch < '0' || ch >'9' )
        evt.consume();
        SV_empNo_Field.addKeyListener(new keyTextFieldAutoComplete( SV_empNo_Field));
    }//GEN-LAST:event_SV_empNo_FieldKeyTyped

    private void SV_delete_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SV_delete_BtActionPerformed
        SV_tableModel.removeRow(SV_table.getSelectedRow());
    }//GEN-LAST:event_SV_delete_BtActionPerformed

    private void SV_add_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SV_add_BtActionPerformed
        if(SV_VType_Box.getSelectedItem().toString().equals("")||SV_VStartDate_Field.getText().equals("")||SV_VEndDate_Field.getText().equals(""))
        {
            new Show_Message_Dialog(this,"„‰ ›÷·ﬂ √ﬂ„· »Ì«‰«  «·√Ã«“…").setVisible(true);
        }
        else
        {
            if(SV_tableModel.getRowCount() == 0)
            {
                SV_mostOrdinaryV = daysBetween(SV_VStartDate_Field.getText() , SV_VEndDate_Field.getText());
                SV_mostEmergV = daysBetween(SV_VStartDate_Field.getText() , SV_VEndDate_Field.getText());
            }
            else
            {
                SV_mostOrdinaryV = 0;
                SV_mostEmergV = 0;
                for(int i=0; i<SV_table.getRowCount();i++)
                {
                    
                    if (SV_table.getValueAt(i,4).toString().equals(SV_VType_Box.getItemAt(3)))
                    {
                        SV_mostEmergV = SV_mostEmergV + Integer.parseInt(SV_table.getValueAt(i,5).toString())
                        + daysBetween(SV_VStartDate_Field.getText() , SV_VEndDate_Field.getText());
                    }
                    else if (SV_table.getValueAt(i,4).toString().equals(SV_VType_Box.getItemAt(1)))
                    {
                        SV_mostOrdinaryV = SV_mostOrdinaryV + Double.parseDouble(SV_table.getValueAt(i,5).toString())
                        + daysBetween(SV_VStartDate_Field.getText() , SV_VEndDate_Field.getText());
                    }
                }
            }
            double SV_OrdinaryReset = Double.parseDouble(SV_OrdinaryReset_Field.getText());
            int SV_EmergancyReset = Integer.parseInt(SV_EmergancyReset_Field.getText());
            if(SV_OrdinaryReset == 0 & SV_VType_Box.getSelectedIndex() == 1)
            {
                new Show_Message_Dialog(this,"⁄›Ê« ·« ÌÊÃœ —’Ìœ ﬂ«›Ì „‰ «·√Ã«“«  «·≈⁄ Ì«œÌ").setVisible(true);
            }
            else if(SV_OrdinaryReset == 0 & SV_VType_Box.getSelectedIndex() == 2)
            {
                new Show_Message_Dialog(this,"⁄›Ê« ·« ÌÊÃœ —’Ìœ ﬂ«›Ì „‰ «·√Ã«“«  «·≈⁄ Ì«œÌ").setVisible(true);
            }
            else if(SV_EmergancyReset == 0 & SV_VType_Box.getSelectedIndex() == 3)
            {
                new Show_Message_Dialog(this,"⁄›Ê« ·« ÌÊÃœ —’Ìœ ﬂ«›Ì „‰ «·√Ã«“«  «·⁄«—÷…").setVisible(true);
            }
            else
            {
                
                if (daysBetween(SV_VStartDate_Field.getText() , SV_VEndDate_Field.getText()) < 1)
                {
                    new Show_Message_Dialog(this," «—ÌŒ »œ«Ì… «·√Ã«“… ÌÃ» √‰ ÌﬂÊ‰ √ﬂ»— „‰ √Ê Ì”«ÊÌ  «—ÌŒ ‰Â«Ì… «·√Ã«“…").setVisible(true);
                }
                else if (SV_OrdinaryReset < SV_mostOrdinaryV & SV_VType_Box.getSelectedIndex() == 1 )
                {
                    new Show_Message_Dialog(this,"⁄›Ê« ·« ÌÊÃœ —’Ìœ ﬂ«›Ì „‰ «·√Ã«“«  «·≈⁄ Ì«œÌ").setVisible(true);
                }
                else if (SV_EmergancyReset < SV_mostEmergV & SV_VType_Box.getSelectedIndex() == 3)
                {
                    new Show_Message_Dialog(this,"⁄›Ê« ·« ÌÊÃœ —’Ìœ ﬂ«›Ì „‰ «·√Ã«“«  «·⁄«—÷…").setVisible(true);
                }
                else if (daysBetween(SV_VStartDate_Field.getText() , SV_VEndDate_Field.getText()) > 1 & SV_VType_Box.getSelectedIndex() == 2)
                {
                    new Show_Message_Dialog(this," «—ÌŒ »œ«Ì… «·√Ã«“… ÌÃ» √‰ Ì”«ÊÌ  «—ÌŒ ‰Â«Ì… «·√Ã«“… ·√‰ „œ… «·√Ã«“… ‰’› ÌÊ„").setVisible(true);
                }
                else if (SV_OrdinaryReset < SV_mostOrdinaryV & SV_OrdinaryReset-SV_mostOrdinaryV < -0.5 &SV_VType_Box.getSelectedIndex() == 2)
                {
                    new Show_Message_Dialog(this,"⁄›Ê« ·« ÌÊÃœ —’Ìœ ﬂ«›Ì „‰ «·√Ã«“«  «·≈⁄ Ì«œÌ").setVisible(true);
                }
                else
                {
                    String[]  newRow = new String[6];
                    if(SV_VType_Box.getSelectedItem().toString().equals("‰’› ÌÊ„"))
                    {
                        newRow[5] = "0.5";
                        newRow[4] = "≈⁄ Ì«œÌ";
                    }
                    else
                    {
                        SV_noOfDays = daysBetween(SV_VStartDate_Field.getText(), SV_VEndDate_Field.getText());
                        newRow[5] = ""+SV_noOfDays;
                        newRow[4] = SV_VType_Box.getSelectedItem().toString();
                    }
                    newRow[3] = SV_VEndDate_Field.getText();
                    newRow[2] = SV_VStartDate_Field.getText();
                    newRow[1] = SV_empName_Field.getText();
                    newRow[0] = SV_empNo_Field.getText();
                    SV_tableModel.addRow(newRow);
                    JTableHeader SV_table_header = SV_table.getTableHeader();
                    SV_table_header.setFont(new java.awt.Font("SansSerif", 1, 15));
                    
                    SV_table.setFont(new java.awt.Font("SansSerif", 1, 15));
                    SV_table.setSelectionMode(0);
                    SV_table.setRowHeight(30);
                    
                    ListSelectionModel SV_cellSelectionModel = SV_table.getSelectionModel();
                    SV_cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
                    SV_cellSelectionModel.addListSelectionListener(new ListSelectionListener()
                    {
                        @Override
                        public void valueChanged(ListSelectionEvent e)
                        {
                            SV_delete_Bt.setEnabled(true);
                        }
                    });
                    SV_VStartDate_Field.setText("");
                    SV_VEndDate_Field.setText("");
                    SV_VType_Box.setSelectedIndex(0);
                    SV_saveBt.setEnabled(true);
                }
            }
        }
    }//GEN-LAST:event_SV_add_BtActionPerformed

    private void SV_VStartDate_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SV_VStartDate_BtActionPerformed
        SV_VStartDate_Field.setText(new DatePickerFrame(this).setPickedDate());
    }//GEN-LAST:event_SV_VStartDate_BtActionPerformed

    private void SV_VEndDate_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SV_VEndDate_BtActionPerformed
        SV_VEndDate_Field.setText(new DatePickerFrame(this).setPickedDate());
    }//GEN-LAST:event_SV_VEndDate_BtActionPerformed

    private void SV_EmpName_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SV_EmpName_BtActionPerformed
        ClearAllFields();
        String [] pp;// = new String[2];
        pp = new showTableToSelectEmployees(this).getSelectedData();
        SV_empNo_Field.setText(pp[0]);
        SV_empName_Field.setText(pp[1]);
    }//GEN-LAST:event_SV_EmpName_BtActionPerformed

    private void ClearAllFields()
    {
        SV_empNo_Field.setText("");
        SV_empName_Field.setText("");
        SV_empManagment_Field.setText("");
        SV_OrdinaryReset_Field.setText("");SV_OrdinaryReset_Field.setBackground(Color.WHITE);
        SV_EmergancyReset_Field.setText("");SV_EmergancyReset_Field.setBackground(Color.WHITE);
        SV_medical_Field.setText("");
        SV_VStartDate_Field.setText("");
        SV_VEndDate_Field.setText("");
        SV_VType_Box.setSelectedIndex(0);
        SV_saveBt.setEnabled(false);
        SV_delete_Bt.setEnabled(false);
        
        if(SV_table != null)
        {
            for( int i = SV_tableModel.getRowCount() - 1; i >= 0; i-- )
            {
                SV_tableModel.removeRow(i);
            }
        }
    }
    
    public static void changeFont ( Component component, Font font )
    {
        component.setFont ( font );
	if ( component instanceof Container )
	{
            for ( Component child : ( ( Container ) component ).getComponents () )
            {
		changeFont ( child, font );
            }
	}
    }
    
    public int daysBetween(String d1, String d2)
    {
	Calendar SV_cal1 = new GregorianCalendar();
	Calendar SV_cal2 = new GregorianCalendar(); 
	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
	try
	{
            SV_date1 = sdf.parse(d1);
            SV_cal1.setTime(SV_date1);
            SV_date2 = sdf.parse(d2);
            SV_cal2.setTime(SV_date2);
	}
	catch(ParseException pe)  
	{  
            System.err.println(pe.getMessage());  
	}
	int diffDays = (int)( (SV_date2.getTime() - SV_date1.getTime()) / (1000 * 60 * 60 * 24));	
	return diffDays + 1;
    }
    public int [] getVDate (String str)
    {
        int [] ww = new int [3];
        String str1=str;
        StringTokenizer t = new StringTokenizer(str1,"-");
        int Day =Integer.parseInt(t.nextToken());
        int month = Integer.parseInt(t.nextToken());
        int year= Integer.parseInt(t.nextToken());
        ww[0] = Day;
        ww[1] = month;
        ww[2] = year;
        return ww;
    }
    public int getVType(String str)
    {
        String str1 = str;
        int vType = 0;
        switch (str1) 
        {  
            case "≈⁄ Ì«œÌ":
                vType = 1;
                break;
            case "⁄«—÷…":
                vType = 2;
                break;
            case "„—÷Ì":
                vType = 3;
                break;
        }
        return vType;
    }
        
    private int SV_noOfDays,SV_rowCount,SV_lastRowCount, SV_mostEmergV,SV_vacationType,SV_ordinaryVBalance,MedicalV,EmergancyV,SV_resetEmergancyV; 
    private Connection SV_save_Conn,SV_search_Conn;             
    private PreparedStatement SV_save_Vpstm,SV_search_Vdata_PStmt;
    private Statement SV_save_getVNoStmt,SV_search_Stmt;
    private ResultSet SV_save_getVNoRs,SV_search_RS,SV_search_Vdata_RS;
    private DefaultTableModel SV_tableModel;
    private Date SV_date1,SV_date2;
    private GregorianCalendar SV_SDate,SV_EDate;
    private final String Start_ofThisYear_Date,End_ofThisYear_Date;
    private double SV_allOrdinaryV,SV_allMedicalV,SV_allEmergancyV,SV_vacationDays,SV_resetOrdinaryV,SV_mostOrdinaryV=0; 
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField SV_EmergancyReset_Field;
    private javax.swing.JLabel SV_EmergancyReset_Lbl;
    private javax.swing.JButton SV_EmpName_Bt;
    private javax.swing.JTextField SV_OrdinaryReset_Field;
    private javax.swing.JLabel SV_OrdinaryReset_Lbl;
    private javax.swing.JPanel SV_Panel;
    private javax.swing.JScrollPane SV_ScrollPane;
    private javax.swing.JToolBar SV_ToolBar;
    private javax.swing.JButton SV_VEndDate_Bt;
    private javax.swing.JTextField SV_VEndDate_Field;
    private javax.swing.JLabel SV_VEndDate_Lbl;
    private javax.swing.JButton SV_VStartDate_Bt;
    private javax.swing.JTextField SV_VStartDate_Field;
    private javax.swing.JLabel SV_VStartDate_Lbl;
    private javax.swing.JComboBox SV_VType_Box;
    private javax.swing.JLabel SV_VType_Lbl;
    private javax.swing.JPanel SV_VacationCriteriaPanel;
    private javax.swing.JButton SV_add_Bt;
    private javax.swing.JButton SV_delete_Bt;
    private javax.swing.JPanel SV_empDataPanel;
    private javax.swing.JTextField SV_empManagment_Field;
    private javax.swing.JLabel SV_empManagment_Lbl;
    private javax.swing.JTextField SV_empName_Field;
    private javax.swing.JLabel SV_empName_Lbl;
    private javax.swing.JTextField SV_empNo_Field;
    private javax.swing.JLabel SV_empNo_Lbl;
    private javax.swing.JButton SV_exitBt;
    private javax.swing.JTextField SV_medical_Field;
    private javax.swing.JLabel SV_medical_Lbl;
    private javax.swing.JButton SV_newBt;
    private javax.swing.JButton SV_saveBt;
    private javax.swing.JButton SV_searchBt;
    private javax.swing.JTable SV_table;
    // End of variables declaration//GEN-END:variables
}
