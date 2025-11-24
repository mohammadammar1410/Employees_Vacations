/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Vacations_Package;

import java.awt.Color;
import java.awt.ComponentOrientation;
import java.awt.Font;
import java.beans.PropertyVetoException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
/**
 *
 * @author Mos3b
 */
public class QAVsWDet_InternalFrame extends javax.swing.JInternalFrame {

    /**
     * Creates new form QEmpD_InternalFrame
     */
    public QAVsWDet_InternalFrame() {
        initComponents();
        QAVsWDet_font = new Font ( "SansSerif", Font.BOLD, 15);
        QAVsWDet_selectedSectionName_Field.setEditable(false); QAVsWDet_selectedSectionName_Field.setBackground(Color.WHITE);
        QAVsWDet_VStartDate_Field.setEditable(false); QAVsWDet_VStartDate_Field.setBackground(Color.WHITE);
        QAVsWDet_VEndDate_Field.setEditable(false); QAVsWDet_VEndDate_Field.setBackground(Color.WHITE);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        QAVsWDet_ToolBar = new javax.swing.JToolBar();
        QAVsWDet_newBt = new javax.swing.JButton();
        QAVsWDet_exportBt = new javax.swing.JButton();
        QAVsWDet_exitBt = new javax.swing.JButton();
        QAllVs_Panel = new javax.swing.JPanel();
        QAVsWDet_empDataPanel = new javax.swing.JPanel();
        QAVsWDet_reportAbout_Lbl = new javax.swing.JLabel();
        QAVsWDet_section_Box = new javax.swing.JComboBox();
        QAVsWDet_selectSection_Bt = new javax.swing.JButton();
        QAVsWDet_selectedSectionName_Field = new javax.swing.JTextField();
        QAVsWDet_VacationCriteriaPanel = new javax.swing.JPanel();
        QAVsWDet_VStartDate_Lbl = new javax.swing.JLabel();
        QAVsWDet_VStartDate_Field = new javax.swing.JTextField();
        QAVsWDet_VEndDate_Lbl = new javax.swing.JLabel();
        QAVsWDet_VEndDate_Field = new javax.swing.JTextField();
        QAVsWDet_VType_Lbl = new javax.swing.JLabel();
        QAVsWDet_VType_Box = new javax.swing.JComboBox();
        QAVsWDet_query_Bt = new javax.swing.JButton();
        QAVsWDet_QStartDate_Bt = new javax.swing.JButton();
        QAVsWDet_QEndDate_Bt = new javax.swing.JButton();
        QAVsWDet_ScrollPane = new javax.swing.JScrollPane();
        QAVsWDet_table = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Query Employees Data");

        QAVsWDet_ToolBar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        QAVsWDet_ToolBar.setRollover(true);
        QAVsWDet_ToolBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        QAVsWDet_newBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        QAVsWDet_newBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/new.png"))); // NOI18N
        QAVsWDet_newBt.setText("  New  ");
        QAVsWDet_newBt.setToolTipText("New Employee Data");
        QAVsWDet_newBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        QAVsWDet_newBt.setFocusable(false);
        QAVsWDet_newBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        QAVsWDet_newBt.setMaximumSize(new java.awt.Dimension(80, 50));
        QAVsWDet_newBt.setPreferredSize(new java.awt.Dimension(70, 50));
        QAVsWDet_newBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        QAVsWDet_newBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QAVsWDet_newBtActionPerformed(evt);
            }
        });
        QAVsWDet_ToolBar.add(QAVsWDet_newBt);

        QAVsWDet_exportBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        QAVsWDet_exportBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/export.png"))); // NOI18N
        QAVsWDet_exportBt.setText("Export");
        QAVsWDet_exportBt.setToolTipText("Export Employee Data");
        QAVsWDet_exportBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        QAVsWDet_exportBt.setFocusable(false);
        QAVsWDet_exportBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        QAVsWDet_exportBt.setMaximumSize(new java.awt.Dimension(80, 50));
        QAVsWDet_exportBt.setPreferredSize(new java.awt.Dimension(70, 50));
        QAVsWDet_exportBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        QAVsWDet_exportBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QAVsWDet_exportBtActionPerformed(evt);
            }
        });
        QAVsWDet_ToolBar.add(QAVsWDet_exportBt);

        QAVsWDet_exitBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        QAVsWDet_exitBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/exit.png"))); // NOI18N
        QAVsWDet_exitBt.setText("  Exit  ");
        QAVsWDet_exitBt.setToolTipText("New Employee Data");
        QAVsWDet_exitBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        QAVsWDet_exitBt.setFocusable(false);
        QAVsWDet_exitBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        QAVsWDet_exitBt.setMaximumSize(new java.awt.Dimension(80, 50));
        QAVsWDet_exitBt.setPreferredSize(new java.awt.Dimension(70, 50));
        QAVsWDet_exitBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        QAVsWDet_exitBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QAVsWDet_exitBtActionPerformed(evt);
            }
        });
        QAVsWDet_ToolBar.add(QAVsWDet_exitBt);

        QAVsWDet_empDataPanel.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        QAVsWDet_reportAbout_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        QAVsWDet_reportAbout_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        QAVsWDet_reportAbout_Lbl.setText(" ﬁ—Ì— ⁄‰");

        QAVsWDet_section_Box.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        QAVsWDet_section_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[]
            { "ﬁÿ«⁄", "≈œ«—… ⁄«„…", "≈œ«—…", "ﬁ”„"  }));
    QAVsWDet_section_Box.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            QAVsWDet_section_BoxActionPerformed(evt);
        }
    });

    QAVsWDet_selectSection_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    QAVsWDet_selectSection_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            QAVsWDet_selectSection_BtActionPerformed(evt);
        }
    });

    QAVsWDet_selectedSectionName_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    QAVsWDet_selectedSectionName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    javax.swing.GroupLayout QAVsWDet_empDataPanelLayout = new javax.swing.GroupLayout(QAVsWDet_empDataPanel);
    QAVsWDet_empDataPanel.setLayout(QAVsWDet_empDataPanelLayout);
    QAVsWDet_empDataPanelLayout.setHorizontalGroup(
        QAVsWDet_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, QAVsWDet_empDataPanelLayout.createSequentialGroup()
            .addContainerGap(237, Short.MAX_VALUE)
            .addComponent(QAVsWDet_selectedSectionName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 446, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(61, 61, 61)
            .addComponent(QAVsWDet_selectSection_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(QAVsWDet_section_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(QAVsWDet_reportAbout_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(130, Short.MAX_VALUE))
    );
    QAVsWDet_empDataPanelLayout.setVerticalGroup(
        QAVsWDet_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(QAVsWDet_empDataPanelLayout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(QAVsWDet_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(QAVsWDet_selectedSectionName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(QAVsWDet_selectSection_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(QAVsWDet_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(QAVsWDet_reportAbout_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(QAVsWDet_section_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap(20, Short.MAX_VALUE))
    );

    QAVsWDet_section_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    QAVsWDet_VacationCriteriaPanel.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    QAVsWDet_VStartDate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    QAVsWDet_VStartDate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    QAVsWDet_VStartDate_Lbl.setText("»œ«Ì… «·ﬁ —…");

    QAVsWDet_VStartDate_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    QAVsWDet_VStartDate_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    QAVsWDet_VEndDate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    QAVsWDet_VEndDate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    QAVsWDet_VEndDate_Lbl.setText("‰Â«Ì… «·› —…");

    QAVsWDet_VEndDate_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    QAVsWDet_VEndDate_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    QAVsWDet_VType_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    QAVsWDet_VType_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    QAVsWDet_VType_Lbl.setText("‰Ê⁄ «·√Ã«“…");

    QAVsWDet_VType_Box.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    QAVsWDet_VType_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[]
        { "«·ﬂ·","≈⁄ Ì«œÌ","⁄«—÷…","„—÷Ì" }));

QAVsWDet_query_Bt.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
QAVsWDet_query_Bt.setText("≈” ⁄·«„");
QAVsWDet_query_Bt.addActionListener(new java.awt.event.ActionListener() {
    public void actionPerformed(java.awt.event.ActionEvent evt) {
        QAVsWDet_query_BtActionPerformed(evt);
    }
    });

    QAVsWDet_QStartDate_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    QAVsWDet_QStartDate_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            QAVsWDet_QStartDate_BtActionPerformed(evt);
        }
    });

    QAVsWDet_QEndDate_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    QAVsWDet_QEndDate_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            QAVsWDet_QEndDate_BtActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout QAVsWDet_VacationCriteriaPanelLayout = new javax.swing.GroupLayout(QAVsWDet_VacationCriteriaPanel);
    QAVsWDet_VacationCriteriaPanel.setLayout(QAVsWDet_VacationCriteriaPanelLayout);
    QAVsWDet_VacationCriteriaPanelLayout.setHorizontalGroup(
        QAVsWDet_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, QAVsWDet_VacationCriteriaPanelLayout.createSequentialGroup()
            .addContainerGap(92, Short.MAX_VALUE)
            .addComponent(QAVsWDet_query_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(90, 90, 90)
            .addComponent(QAVsWDet_VType_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(QAVsWDet_VType_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(66, 66, 66)
            .addComponent(QAVsWDet_QEndDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(QAVsWDet_VEndDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(QAVsWDet_VEndDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(62, 62, 62)
            .addComponent(QAVsWDet_QStartDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(QAVsWDet_VStartDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(QAVsWDet_VStartDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(62, Short.MAX_VALUE))
    );
    QAVsWDet_VacationCriteriaPanelLayout.setVerticalGroup(
        QAVsWDet_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(QAVsWDet_VacationCriteriaPanelLayout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(QAVsWDet_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(QAVsWDet_QEndDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(QAVsWDet_QStartDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(QAVsWDet_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(QAVsWDet_VStartDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(QAVsWDet_VStartDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(QAVsWDet_VEndDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(QAVsWDet_VEndDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(QAVsWDet_VType_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(QAVsWDet_VType_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(QAVsWDet_query_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap(20, Short.MAX_VALUE))
    );

    QAVsWDet_VType_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout QAllVs_PanelLayout = new javax.swing.GroupLayout(QAllVs_Panel);
    QAllVs_Panel.setLayout(QAllVs_PanelLayout);
    QAllVs_PanelLayout.setHorizontalGroup(
        QAllVs_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(QAVsWDet_empDataPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        .addComponent(QAVsWDet_VacationCriteriaPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
    );
    QAllVs_PanelLayout.setVerticalGroup(
        QAllVs_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(QAllVs_PanelLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(QAVsWDet_empDataPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(QAVsWDet_VacationCriteriaPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    QAVsWDet_ScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    QAVsWDet_ScrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    QAVsWDet_tableModel = new javax.swing.table.DefaultTableModel(
        new Object [][]
        {},
        new String []
        {
            "—ﬁ„ «·⁄«„·","≈”„ «·⁄«„·","»œ«Ì… «·√Ã«“…","‰Â«Ì… «·√Ã«“…","⁄œœ «·√Ì«„","‰Ê⁄ «·√Ã«“…"
        }

    )
    {public boolean isCellEditable(int row, int column){return false;}}
    ;
    //QV_tableModel.setFont( "Serif", Font.BOLD, 15));
    QAVsWDet_table.setModel(QAVsWDet_tableModel);

    QAVsWDet_table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
    /*
    QAVsWDet_table.setModel(new javax.swing.table.DefaultTableModel(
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
    QAVsWDet_table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
    QAVsWDet_ScrollPane.setViewportView(QAVsWDet_table);
    QAVsWDet_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    QAVsWDet_table.setDefaultRenderer(Object.class, new WidthRenderer());

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(QAVsWDet_ToolBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(QAllVs_Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(QAVsWDet_ScrollPane))
            .addContainerGap())
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(QAVsWDet_ToolBar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(QAllVs_Panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(QAVsWDet_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents

    private void QAVsWDet_newBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QAVsWDet_newBtActionPerformed
        ClearAllFields();
    }//GEN-LAST:event_QAVsWDet_newBtActionPerformed
        
    private void QAVsWDet_exportBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QAVsWDet_exportBtActionPerformed
        try
	{
            String reportData =  " ﬁ—Ì— √Ã«“«  "+"⁄‰ " +
                    QAVsWDet_section_Box.getSelectedItem().toString() +"  "+QAVsWDet_selectedSectionName_Field.getText();
            String filename = "";
            HSSFWorkbook hwb = new HSSFWorkbook();
            HSSFSheet sheet =  hwb.createSheet("new sheet");
            Row headRow =   sheet.createRow((short)1);
            createCell(hwb, headRow, (short) 1, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,reportData);
            
            Row dateRow = sheet.createRow((short)3);
            createCell(hwb, dateRow, (short) 0, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,QAVsWDet_VEndDate_Field.getText());
            createCell(hwb, dateRow, (short) 1, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,QAVsWDet_VStartDate_Field.getText());
            createCell(hwb, dateRow, (short) 2, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"Œ·«· «·› —… „‰  : ≈·Ì ");
            
            Row rowhead=   sheet.createRow((short)5);
            createCell(hwb, rowhead, (short) 5, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"—ﬁ„ «·⁄«„·");
            createCell(hwb, rowhead, (short) 4, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"«·≈”„");
            createCell(hwb, rowhead, (short) 3, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"»œ«Ì… «·√Ã«“…");
            createCell(hwb, rowhead, (short) 2, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"‰Â«Ì… «·√Ã«“…");
            createCell(hwb, rowhead, (short) 1, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"⁄œœ «·√Ì«„");
            createCell(hwb, rowhead, (short) 0, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"‰Ê⁄ «·√Ã«“…");
            
            for(int i = 6;i < QAVsWDet_table.getModel().getRowCount() + 6;i++)
            {
		String employeeNoString = QAVsWDet_table.getModel().getValueAt(i-6,5).toString();
		HSSFRow row =  sheet.createRow((short)i);
		createCell(hwb, row, (short) 5, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,QAVsWDet_table.getModel().getValueAt(i-6,0).toString());
		createCell(hwb, row, (short) 4, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_BOTTOM,QAVsWDet_table.getModel().getValueAt(i-6,1).toString());
		createCell(hwb, row, (short) 3, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_BOTTOM,QAVsWDet_table.getModel().getValueAt(i-6,2).toString());
		createCell(hwb, row, (short) 2, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_BOTTOM,QAVsWDet_table.getModel().getValueAt(i-6,3).toString());
		createCell(hwb, row, (short) 1, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_BOTTOM,QAVsWDet_table.getModel().getValueAt(i-6,4).toString());
		createCell(hwb, row, (short) 0, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, employeeNoString);
            }
            JFileChooser c = new JFileChooser();
            int rVal = c.showSaveDialog(this);
            if(rVal == JFileChooser.APPROVE_OPTION)
            {
		filename =  c.getCurrentDirectory().toString()+"/"+c.getSelectedFile().getName()+".xls";
            }
            if(rVal == JFileChooser.CANCEL_OPTION)
            {}
            try (FileOutputStream fileOut = new FileOutputStream(filename)) {
                hwb.write(fileOut);
            }
            new Show_Message_Dialog(this ," „ Õ›Ÿ «·„·›").setVisible(true);
            
	}
	catch ( IOException ex )
	{
            new SQL_ErrorMessag_Dialog(this ,"IO Error : "+ ex,"/Vacations_Package/delete.png").setVisible(true);
	}

    }//GEN-LAST:event_QAVsWDet_exportBtActionPerformed
    
    private void QAVsWDet_query_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QAVsWDet_query_BtActionPerformed
       		
        if(QAVsWDet_table != null)
        {
            for( int i = QAVsWDet_tableModel.getRowCount() - 1; i >= 0; i-- )
            {
                QAVsWDet_tableModel.removeRow(i);
            }
        }
        QAVsWDet_exportBt.setEnabled(true);
        if(QAVsWDet_VStartDate_Field.getText().equals("")
            || QAVsWDet_VEndDate_Field.getText().equals("")
            || QAVsWDet_selectedSectionName_Field.getText().equals(""))
        {
            new Show_Message_Dialog(this ,"„‰ ›÷·ﬂ √ﬂ„· «·»Ì«‰«  √Ê·«").setVisible(true);
          }
        else
        {
            try
            {
                Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
                QAVsWDet_Conn = new VacationsDB_Connection().getConnection();
                //QAVsWDet_Conn = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
            
                //Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
                //QAVsWDet_Conn = DriverManager.getConnection("jdbc:odbc:vacationsDB");
                String queriedVType;
                
                if(QAVsWDet_VType_Box.getSelectedIndex()==0)
                queriedVType=" ";
                else queriedVType=" and vacations.vTypeId = "+QAVsWDet_VType_Box.getSelectedIndex();
                	
                String queryAll =("select  vacations.empNo,"
                        + "empTable2.empName,"
                        + "vacations.vStartDayDate,"
                        + "vacations.vEndDayDate,"
                        + "vacations.noOfDays,"
                        +"vTypeTable.vType"
                        +" from ((vacations "
                        +"inner join empTable2 on vacations.empNo = empTable2.empNo) "
                        +"inner join vTypeTable on vacations.vTypeId = vTypeTable.vTypeId) "
                        +"where vacations.empNo = empTable2.empNo "
                        +"and empTable2."+selectedDataString+" = " + selectedDataNo
                        +" and vStartDayDate >= ? and vStartDayDate <= ? "+ queriedVType +" order by vacations.empNo"); 		
                QAVsWDet_pstm=QAVsWDet_Conn.prepareStatement(queryAll,ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
                QAVsWDet_pstm.setString(1,QAVsWDet_VStartDate_Field.getText());
                QAVsWDet_pstm.setString(2,QAVsWDet_VEndDate_Field.getText());
                
                QAVsWDet_Rs=QAVsWDet_pstm.executeQuery();
                    
                while(QAVsWDet_Rs.next())
                {
                    Object [] QAVsWDet_row =new Object [6];
                    QAVsWDet_row[0]=QAVsWDet_Rs.getInt(1);
                    QAVsWDet_row[1]=QAVsWDet_Rs.getString(2);
                    QAVsWDet_row[2]=QAVsWDet_Rs.getObject(3).toString().substring(0,10);
                    QAVsWDet_row[3]=QAVsWDet_Rs.getObject(4).toString().substring(0,10);
                    QAVsWDet_row[4]=QAVsWDet_Rs.getDouble(5);
                    QAVsWDet_row[5]=QAVsWDet_Rs.getString(6);
                    
                    QAVsWDet_tableModel.addRow(QAVsWDet_row);
                }
					
                QAVsWDet_table.setEnabled(false);
                JTableHeader header2 = QAVsWDet_table.getTableHeader();
                header2.setFont(QAVsWDet_font);
                
                QAVsWDet_table.setFont(QAVsWDet_font);
                QAVsWDet_table.setRowHeight(25);
                QAVsWDet_exportBt.setEnabled(true);
            }
            catch(SQLException | ClassNotFoundException sqe)
            {
                new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ sqe,"/Vacations_Package/delete.png").setVisible(true);
            }
        }
    }//GEN-LAST:event_QAVsWDet_query_BtActionPerformed

    private void QAVsWDet_QStartDate_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QAVsWDet_QStartDate_BtActionPerformed
        QAVsWDet_VStartDate_Field.setText(new DatePickerFrame(this).setPickedDate());
    }//GEN-LAST:event_QAVsWDet_QStartDate_BtActionPerformed

    private void QAVsWDet_QEndDate_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QAVsWDet_QEndDate_BtActionPerformed
        QAVsWDet_VEndDate_Field.setText(new DatePickerFrame(this).setPickedDate());
    }//GEN-LAST:event_QAVsWDet_QEndDate_BtActionPerformed

    private void QAVsWDet_exitBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QAVsWDet_exitBtActionPerformed
        try 
        {        
            setClosed(true);
        } 
        catch (PropertyVetoException ex) 
        {
            new SQL_ErrorMessag_Dialog(this ,"PropertyVetoException Error : "+ ex,"/Vacations_Package/delete.png").setVisible(true);
        }
    }//GEN-LAST:event_QAVsWDet_exitBtActionPerformed

    private void QAVsWDet_section_BoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QAVsWDet_section_BoxActionPerformed
        QAVsWDet_selectedSectionName_Field.setText("");
    }//GEN-LAST:event_QAVsWDet_section_BoxActionPerformed

    private void QAVsWDet_selectSection_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QAVsWDet_selectSection_BtActionPerformed
        qq = new String[3];
        qq = new showTableForEmpDataReport(this,QAVsWDet_section_Box.getSelectedIndex()).getSelectedData();
        if(!qq[0].equals(""))  
        {
            selectedDataNo = Integer.parseInt(qq[0]);
            QAVsWDet_selectedSectionName_Field.setText(qq[1]);
            selectedDataString = qq[2];
        }

    }//GEN-LAST:event_QAVsWDet_selectSection_BtActionPerformed

    private void ClearAllFields()
    {
        QAVsWDet_selectedSectionName_Field.setText("");
        QAVsWDet_VStartDate_Field.setText("");
        QAVsWDet_VEndDate_Field.setText("");
        QAVsWDet_section_Box.setSelectedIndex(0);
        QAVsWDet_VType_Box.setSelectedIndex(0);
        
        if(QAVsWDet_table != null)
        {
            for( int i = QAVsWDet_tableModel.getRowCount() - 1; i >= 0; i-- )
            {
                QAVsWDet_tableModel.removeRow(i);
            }
        }
    }
    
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
     
    private DefaultTableModel QAVsWDet_tableModel;
    private String [] qq;
    private ResultSet QAVsWDet_Rs;
    private Connection QAVsWDet_Conn;
    private PreparedStatement QAVsWDet_pstm;
    private int selectedDataNo;
    private String selectedDataString;
    private final Font QAVsWDet_font;
   
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton QAVsWDet_QEndDate_Bt;
    private javax.swing.JButton QAVsWDet_QStartDate_Bt;
    private javax.swing.JScrollPane QAVsWDet_ScrollPane;
    private javax.swing.JToolBar QAVsWDet_ToolBar;
    private javax.swing.JTextField QAVsWDet_VEndDate_Field;
    private javax.swing.JLabel QAVsWDet_VEndDate_Lbl;
    private javax.swing.JTextField QAVsWDet_VStartDate_Field;
    private javax.swing.JLabel QAVsWDet_VStartDate_Lbl;
    private javax.swing.JComboBox QAVsWDet_VType_Box;
    private javax.swing.JLabel QAVsWDet_VType_Lbl;
    private javax.swing.JPanel QAVsWDet_VacationCriteriaPanel;
    private javax.swing.JPanel QAVsWDet_empDataPanel;
    private javax.swing.JButton QAVsWDet_exitBt;
    private javax.swing.JButton QAVsWDet_exportBt;
    private javax.swing.JButton QAVsWDet_newBt;
    private javax.swing.JButton QAVsWDet_query_Bt;
    private javax.swing.JLabel QAVsWDet_reportAbout_Lbl;
    private javax.swing.JComboBox QAVsWDet_section_Box;
    private javax.swing.JButton QAVsWDet_selectSection_Bt;
    private javax.swing.JTextField QAVsWDet_selectedSectionName_Field;
    private javax.swing.JTable QAVsWDet_table;
    private javax.swing.JPanel QAllVs_Panel;
    // End of variables declaration//GEN-END:variables
}