/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Vacations_Package;

import java.awt.Color;
import java.awt.ComponentOrientation;
import java.awt.Font;
import java.awt.HeadlessException;
import java.beans.PropertyVetoException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JFileChooser;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
/**
 *
 * @author Mos3b
 */
public class MonthlyReport_InternalFrame extends javax.swing.JInternalFrame {

    /**
     * Creates new form QEmpD_InternalFrame
     */
    public MonthlyReport_InternalFrame() {
        initComponents();
        MonthRep_font = new Font ( "SansSerif", Font.BOLD, 15);
        MonthRep_selectedSectionName_Field.setEditable(false); MonthRep_selectedSectionName_Field.setBackground(Color.WHITE);
        MonthRep_VStartDate_Field.setEditable(false); MonthRep_VStartDate_Field.setBackground(Color.WHITE);
        MonthRep_VEndDate_Field.setEditable(false); MonthRep_VEndDate_Field.setBackground(Color.WHITE);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        MonthRep_ToolBar = new javax.swing.JToolBar();
        MonthRep_newBt = new javax.swing.JButton();
        MonthRep_exportBt = new javax.swing.JButton();
        MonthRep_exitBt = new javax.swing.JButton();
        MonthRep_Panel = new javax.swing.JPanel();
        MonthRep_empDataPanel = new javax.swing.JPanel();
        MonthRep_reportAbout_Lbl = new javax.swing.JLabel();
        MonthRep_section_Box = new javax.swing.JComboBox();
        MonthRep_selectSection_Bt = new javax.swing.JButton();
        MonthRep_selectedSectionName_Field = new javax.swing.JTextField();
        MonthRep_VacationCriteriaPanel = new javax.swing.JPanel();
        MonthRep_VStartDate_Lbl = new javax.swing.JLabel();
        MonthRep_VStartDate_Field = new javax.swing.JTextField();
        MonthRep_VEndDate_Lbl = new javax.swing.JLabel();
        MonthRep_VEndDate_Field = new javax.swing.JTextField();
        MonthRep_query_Bt = new javax.swing.JButton();
        MonthRep_QStartDate_Bt = new javax.swing.JButton();
        MonthRep_QEndDate_Bt = new javax.swing.JButton();
        MonthRep_ScrollPane = new javax.swing.JScrollPane();
        MonthRep_table = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Query Employees Data");

        MonthRep_ToolBar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        MonthRep_ToolBar.setRollover(true);
        MonthRep_ToolBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        MonthRep_newBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        MonthRep_newBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/new.png"))); // NOI18N
        MonthRep_newBt.setText("  New  ");
        MonthRep_newBt.setToolTipText("New Employee Data");
        MonthRep_newBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        MonthRep_newBt.setFocusable(false);
        MonthRep_newBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        MonthRep_newBt.setMaximumSize(new java.awt.Dimension(80, 50));
        MonthRep_newBt.setPreferredSize(new java.awt.Dimension(70, 50));
        MonthRep_newBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        MonthRep_newBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MonthRep_newBtActionPerformed(evt);
            }
        });
        MonthRep_ToolBar.add(MonthRep_newBt);

        MonthRep_exportBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        MonthRep_exportBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/export.png"))); // NOI18N
        MonthRep_exportBt.setText("Export");
        MonthRep_exportBt.setToolTipText("Export Employee Data");
        MonthRep_exportBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        MonthRep_exportBt.setFocusable(false);
        MonthRep_exportBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        MonthRep_exportBt.setMaximumSize(new java.awt.Dimension(80, 50));
        MonthRep_exportBt.setPreferredSize(new java.awt.Dimension(70, 50));
        MonthRep_exportBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        MonthRep_exportBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MonthRep_exportBtActionPerformed(evt);
            }
        });
        MonthRep_ToolBar.add(MonthRep_exportBt);

        MonthRep_exitBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        MonthRep_exitBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/exit.png"))); // NOI18N
        MonthRep_exitBt.setText("  Exit  ");
        MonthRep_exitBt.setToolTipText("New Employee Data");
        MonthRep_exitBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        MonthRep_exitBt.setFocusable(false);
        MonthRep_exitBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        MonthRep_exitBt.setMaximumSize(new java.awt.Dimension(80, 50));
        MonthRep_exitBt.setPreferredSize(new java.awt.Dimension(70, 50));
        MonthRep_exitBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        MonthRep_exitBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MonthRep_exitBtActionPerformed(evt);
            }
        });
        MonthRep_ToolBar.add(MonthRep_exitBt);

        MonthRep_empDataPanel.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        MonthRep_reportAbout_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        MonthRep_reportAbout_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MonthRep_reportAbout_Lbl.setText(" ﬁ—Ì— ⁄‰");

        MonthRep_section_Box.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        MonthRep_section_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[]
            { "ﬁÿ«⁄", "≈œ«—… ⁄«„…", "≈œ«—…", "ﬁ”„"  }));
    MonthRep_section_Box.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            MonthRep_section_BoxActionPerformed(evt);
        }
    });

    MonthRep_selectSection_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    MonthRep_selectSection_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            MonthRep_selectSection_BtActionPerformed(evt);
        }
    });

    MonthRep_selectedSectionName_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    MonthRep_selectedSectionName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    javax.swing.GroupLayout MonthRep_empDataPanelLayout = new javax.swing.GroupLayout(MonthRep_empDataPanel);
    MonthRep_empDataPanel.setLayout(MonthRep_empDataPanelLayout);
    MonthRep_empDataPanelLayout.setHorizontalGroup(
        MonthRep_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, MonthRep_empDataPanelLayout.createSequentialGroup()
            .addContainerGap(237, Short.MAX_VALUE)
            .addComponent(MonthRep_selectedSectionName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 446, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(61, 61, 61)
            .addComponent(MonthRep_selectSection_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(MonthRep_section_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(MonthRep_reportAbout_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(130, Short.MAX_VALUE))
    );
    MonthRep_empDataPanelLayout.setVerticalGroup(
        MonthRep_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(MonthRep_empDataPanelLayout.createSequentialGroup()
            .addGap(25, 25, 25)
            .addGroup(MonthRep_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(MonthRep_selectedSectionName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(MonthRep_selectSection_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(MonthRep_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(MonthRep_reportAbout_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(MonthRep_section_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap(25, Short.MAX_VALUE))
    );

    MonthRep_section_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    MonthRep_VacationCriteriaPanel.setBorder(javax.swing.BorderFactory.createEtchedBorder());

    MonthRep_VStartDate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    MonthRep_VStartDate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    MonthRep_VStartDate_Lbl.setText("‰Â«Ì… «·› —…");

    MonthRep_VStartDate_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    MonthRep_VStartDate_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    MonthRep_VEndDate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    MonthRep_VEndDate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    MonthRep_VEndDate_Lbl.setText("‰Â«Ì… «·› —…");

    MonthRep_VEndDate_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    MonthRep_VEndDate_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    MonthRep_query_Bt.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    MonthRep_query_Bt.setText("≈” ⁄·«„");
    MonthRep_query_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            MonthRep_query_BtActionPerformed(evt);
        }
    });

    MonthRep_QStartDate_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    MonthRep_QStartDate_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            MonthRep_QStartDate_BtActionPerformed(evt);
        }
    });

    MonthRep_QEndDate_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    MonthRep_QEndDate_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            MonthRep_QEndDate_BtActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout MonthRep_VacationCriteriaPanelLayout = new javax.swing.GroupLayout(MonthRep_VacationCriteriaPanel);
    MonthRep_VacationCriteriaPanel.setLayout(MonthRep_VacationCriteriaPanelLayout);
    MonthRep_VacationCriteriaPanelLayout.setHorizontalGroup(
        MonthRep_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, MonthRep_VacationCriteriaPanelLayout.createSequentialGroup()
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(MonthRep_query_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(96, 96, 96)
            .addComponent(MonthRep_QEndDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(MonthRep_VEndDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(MonthRep_VEndDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(111, 111, 111)
            .addComponent(MonthRep_QStartDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(MonthRep_VStartDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addComponent(MonthRep_VStartDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );
    MonthRep_VacationCriteriaPanelLayout.setVerticalGroup(
        MonthRep_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(MonthRep_VacationCriteriaPanelLayout.createSequentialGroup()
            .addGap(25, 25, 25)
            .addGroup(MonthRep_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(MonthRep_query_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(MonthRep_QEndDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(MonthRep_QStartDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(MonthRep_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(MonthRep_VStartDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(MonthRep_VStartDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(MonthRep_VEndDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(MonthRep_VEndDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap(25, Short.MAX_VALUE))
    );

    javax.swing.GroupLayout MonthRep_PanelLayout = new javax.swing.GroupLayout(MonthRep_Panel);
    MonthRep_Panel.setLayout(MonthRep_PanelLayout);
    MonthRep_PanelLayout.setHorizontalGroup(
        MonthRep_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(MonthRep_empDataPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        .addComponent(MonthRep_VacationCriteriaPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
    );
    MonthRep_PanelLayout.setVerticalGroup(
        MonthRep_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(MonthRep_PanelLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(MonthRep_empDataPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(MonthRep_VacationCriteriaPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    MonthRep_ScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    MonthRep_ScrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    MonthRep_tableModel = new javax.swing.table.DefaultTableModel(
        new Object [][]
        {},
        new String []
        {
            "„","—ﬁ„ «·⁄«„·","«·≈”„","«·„Ã„Ê⁄… «·ÊŸÌ›Ì…","≈⁄ Ì«œÌ…","≈⁄ Ì«œÌ…","≈⁄ Ì«œÌ…","⁄«—÷…","⁄«—÷…","⁄«—÷…","„—÷Ì…","„—÷Ì…","„—÷Ì…"
        }

    )
    {public boolean isCellEditable(int row, int column){return false;}}
    ;
    //QV_tableModel.setFont( "Serif", Font.BOLD, 15));
    MonthRep_table.setModel(MonthRep_tableModel);

    MonthRep_table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
    /*
    MonthRep_table.setModel(new javax.swing.table.DefaultTableModel(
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
    MonthRep_table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
    MonthRep_ScrollPane.setViewportView(MonthRep_table);
    MonthRep_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    MonthRep_table.setDefaultRenderer(Object.class, new WidthRenderer());

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(MonthRep_ToolBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(MonthRep_Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(MonthRep_ScrollPane))
            .addContainerGap())
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(MonthRep_ToolBar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(MonthRep_Panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(MonthRep_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents

    private void MonthRep_newBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MonthRep_newBtActionPerformed
        ClearAllFields();
    }//GEN-LAST:event_MonthRep_newBtActionPerformed
        
    private void MonthRep_exportBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MonthRep_exportBtActionPerformed
        try
	{
            String reportData =  " ﬁ—Ì— √Ã«“«  "+"⁄‰ " 
                                + MonthRep_section_Box.getSelectedItem().toString() +"  "+MonthRep_selectedSectionName_Field.getText();
            String filename = "";
            HSSFWorkbook hwb = new HSSFWorkbook();
            HSSFSheet sheet =  hwb.createSheet("new sheet");
			
            sheet.setColumnWidth(0, 1500);
            sheet.setColumnWidth(1, 3000);
            sheet.setColumnWidth(2, 8000);
            sheet.setColumnWidth(3, 5500);
            sheet.setColumnWidth(4, 4000);
            sheet.setColumnWidth(5, 4000);
            sheet.setColumnWidth(6, 2000);
            sheet.setColumnWidth(7, 4000);
            sheet.setColumnWidth(8, 4000);
            sheet.setColumnWidth(9, 2000);
            sheet.setColumnWidth(10, 4000);
            sheet.setColumnWidth(11, 4000);
            sheet.setColumnWidth(12, 2000);
            Row headRow =   sheet.createRow((short)1);
            createCell(hwb, headRow, (short) 1, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,reportData);
            
            Row dateRow = sheet.createRow((short)3);
            createCell(hwb, dateRow, (short) 0, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,MonthRep_VEndDate_Field.getText());
            createCell(hwb, dateRow, (short) 1, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,MonthRep_VStartDate_Field.getText());
            createCell(hwb, dateRow, (short) 2, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"Œ·«· «·› —… „‰ : ≈·Ì ");
            
            Row rowhead1 = sheet.createRow((short)5);
            createCell(hwb, rowhead1, (short) 0, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"„");
            createCell(hwb, rowhead1, (short) 1, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"—ﬁ„ «·⁄«„·");
            createCell(hwb, rowhead1, (short) 2, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"«·≈”„");
            createCell(hwb, rowhead1, (short) 3, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"«·„Ã„Ê⁄… «·ÊŸÌ›Ì…");
            createCell(hwb, rowhead1, (short) 4, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"≈⁄ Ì«œÌ…");
            createCell(hwb, rowhead1, (short) 5, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"  ");
            createCell(hwb, rowhead1, (short) 6, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"  ");
            createCell(hwb, rowhead1, (short) 7, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"⁄«—÷…");
            createCell(hwb, rowhead1, (short) 8, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"  ");
            createCell(hwb, rowhead1, (short) 9, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"  ");
            createCell(hwb, rowhead1, (short) 10, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"„—÷Ì");
            createCell(hwb, rowhead1, (short) 11, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"  ");
            createCell(hwb, rowhead1, (short) 12, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"  ");
            
            Row rowhead2 = sheet.createRow((short)6);
            createCell(hwb, rowhead2, (short) 0, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"  ");
            createCell(hwb, rowhead2, (short) 1, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"  ");
            createCell(hwb, rowhead2, (short) 2, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"  ");
            createCell(hwb, rowhead2, (short) 3, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"  ");
            createCell(hwb, rowhead2, (short) 4, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"„‰");
            createCell(hwb, rowhead2, (short) 5, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"≈·Ì");
            createCell(hwb, rowhead2, (short) 6, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"⁄œœ «·√Ì«„");
            createCell(hwb, rowhead2, (short) 7, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"„‰");
            createCell(hwb, rowhead2, (short) 8, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"≈·Ì");
            createCell(hwb, rowhead2, (short) 9, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"⁄œœ «·√Ì«„");
            createCell(hwb, rowhead2, (short) 10, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"„‰");
            createCell(hwb, rowhead2, (short) 11, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"≈·Ì");
            createCell(hwb, rowhead2, (short) 12, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER,"⁄œœ «·√Ì«„");
            
            rowhead1.setHeight((short) 500);
            rowhead2.setHeight((short) 500);
            
            sheet.addMergedRegion(new CellRangeAddress(5,6,0,0));
            sheet.addMergedRegion(new CellRangeAddress(5,6,1,1));
            sheet.addMergedRegion(new CellRangeAddress(5,6,2,2));
            sheet.addMergedRegion(new CellRangeAddress(5,6,3,3));
            sheet.addMergedRegion(new CellRangeAddress(5,5,4,6));
            sheet.addMergedRegion(new CellRangeAddress(5,5,7,9));
            sheet.addMergedRegion(new CellRangeAddress(5,5,10,12));
            
            for(int i = 7;i < MonthRep_table.getModel().getRowCount() + 7;i++)
            {
		HSSFRow row =  sheet.createRow((short)i);
		createCell(hwb, row, (short) 0, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, MonthRep_table.getModel().getValueAt(i-7,0).toString());
		createCell(hwb, row, (short) 1, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, MonthRep_table.getModel().getValueAt(i-7,1).toString());
		createCell(hwb, row, (short) 2, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, MonthRep_table.getModel().getValueAt(i-7,2).toString());
		createCell(hwb, row, (short) 3, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, MonthRep_table.getModel().getValueAt(i-7,3).toString());
		createCell(hwb, row, (short) 4, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, MonthRep_table.getModel().getValueAt(i-7,4).toString());
                createCell(hwb, row, (short) 5, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, MonthRep_table.getModel().getValueAt(i-7,5).toString());
		createCell(hwb, row, (short) 6, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, MonthRep_table.getModel().getValueAt(i-7,6).toString());
		createCell(hwb, row, (short) 7, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, MonthRep_table.getModel().getValueAt(i-7,7).toString());
		createCell(hwb, row, (short) 8, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, MonthRep_table.getModel().getValueAt(i-7,8).toString());
		createCell(hwb, row, (short) 9, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, MonthRep_table.getModel().getValueAt(i-7,9).toString());
		createCell(hwb, row, (short) 10, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, MonthRep_table.getModel().getValueAt(i-7,10).toString());
		createCell(hwb, row, (short) 11, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, MonthRep_table.getModel().getValueAt(i-7,11).toString());
		createCell(hwb, row, (short) 12, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, MonthRep_table.getModel().getValueAt(i-7,12).toString());
		row.setHeight((short) 500);
            }
            JFileChooser c = new JFileChooser();
            int rVal = c.showSaveDialog(this);
            if(rVal == JFileChooser.APPROVE_OPTION)
            {
		filename =  c.getCurrentDirectory().toString()+"/"+c.getSelectedFile().getName()+".xls";
            }
            if(rVal == JFileChooser.CANCEL_OPTION)
            {}
            try (FileOutputStream fileOut = new FileOutputStream(filename)) 
            {
                hwb.write(fileOut);
                new Show_Message_Dialog(this ," „ Õ›Ÿ «·„·›") .setVisible(true);
            }
            //new Show_Message_Dialog(this ," „ Õ›Ÿ «·„·›") .setVisible(true);
        }
	catch ( HeadlessException | IOException ex )
	{
            System.out.println(ex);
	}
        
    }//GEN-LAST:event_MonthRep_exportBtActionPerformed
    
    private void MonthRep_query_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MonthRep_query_BtActionPerformed
       if(MonthRep_VStartDate_Field.getText().equals("")
				|| MonthRep_VEndDate_Field.getText().equals("")
				|| MonthRep_selectedSectionName_Field.getText().equals(""))
        {
            new Show_Message_Dialog(this ,"„‰ ›÷·ﬂ √ﬂ„· »Ì«‰«  «· ﬁ—Ì—") .setVisible(true);
        }
	else
	{
            try
            {
                if(MonthRep_table != null)
                {
                    for( int i = MonthRep_tableModel.getRowCount() - 1; i >= 0; i-- )
                    {
                        MonthRep_tableModel.removeRow(i);
                    }
                }
                Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
                MonthRep_Conn = new VacationsDB_Connection().getConnection();
                //MonthRep_Conn = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
            
		//Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
		//MonthRep_Conn = DriverManager.getConnection("jdbc:odbc:vacationsDB");
			
		String queryAll = "SELECT vacations.empNo,empTable2.empName,jobGroupTable.jobGroupName,vacations.vTypeId,"
				+ "vacations.vStartDayDate,vacations.vEndDayDate,vacations.noOfDays,empTable2.jobGroupID "
				+ "from vacations ,(empTable2 "
				+ "inner join jobGroupTable on empTable2.jobGroupID = jobGroupTable.jobGroupID) "
				+ "where vacations.empNo = empTable2.empNo "
				+ "and empTable2."+selectedDataString+" = " + selectedDataNo
				+ " and vStartDayDate >= ? and vStartDayDate <= ? " +" order by empTable2.jobGroupID ,"
				+ "vacations.empNo,vacations.vStartDayDate"; 
									
                MonthRep_pstm=MonthRep_Conn.prepareStatement(queryAll,ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
                MonthRep_pstm.setString(1,MonthRep_VStartDate_Field.getText());
                MonthRep_pstm.setString(2,MonthRep_VEndDate_Field.getText());
                MonthRep_Rs = MonthRep_pstm.executeQuery();
                
                int serial = 0;
                while(MonthRep_Rs.next())
                {
                    int vacationType ;
                    serial = serial+1;
                    
                    Object [] MonthRep_row = new Object[13];
                    MonthRep_row[0]= (serial);
                    MonthRep_row[1] = MonthRep_Rs.getInt(1);
                    MonthRep_row[2] = MonthRep_Rs.getString(2);
                    MonthRep_row[3] = MonthRep_Rs.getString(3);
                    vacationType = MonthRep_Rs.getInt(4);
                    switch (vacationType) 
                    {
                        case 1:
                            MonthRep_row[4] = MonthRep_Rs.getObject(5).toString().substring(0,10);
                            MonthRep_row[5] = MonthRep_Rs.getObject(6).toString().substring(0,10);
                            MonthRep_row[6] = (Object)MonthRep_Rs.getDouble(7);
                            MonthRep_row[7] ="0";
                            MonthRep_row[8] ="0";
                            MonthRep_row[9] ="0";
                            MonthRep_row[10] = "0";
                            MonthRep_row[11] ="0";
                            MonthRep_row[12] = "0";
                            break;
                        case 2:
                            MonthRep_row[4] = "0";
                            MonthRep_row[5] = "0";
                            MonthRep_row[6] = "0";
                            MonthRep_row[7] = MonthRep_Rs.getObject(5).toString().substring(0,10);
                            MonthRep_row[8] = MonthRep_Rs.getObject(6).toString().substring(0,10);
                            MonthRep_row[9] = (Object)MonthRep_Rs.getDouble(7);
                            MonthRep_row[10] = "0";
                            MonthRep_row[11] = "0";
                            MonthRep_row[12] = "0";
                            break;
                        case 3:
                            MonthRep_row[4] = "0";
                            MonthRep_row[5] = "0";
                            MonthRep_row[6] = "0";
                            MonthRep_row[7] = "0";
                            MonthRep_row[8] = "0";
                            MonthRep_row[9] = "0";
                            MonthRep_row[10] = MonthRep_Rs.getObject(5).toString().substring(0,10);
                            MonthRep_row[11] = MonthRep_Rs.getObject(6).toString().substring(0,10);
                            MonthRep_row[12] = (Object)MonthRep_Rs.getDouble(7);
                            break;
                        default:
                            break;
                    }
                    int aass = MonthRep_Rs.getInt(8);
                    MonthRep_tableModel.addRow(MonthRep_row);
                }
					
                MonthRep_table.setFont(MonthRep_font);
                MonthRep_table.setRowHeight(25);
                JTableHeader header2 = MonthRep_table.getTableHeader();
                header2.setFont(MonthRep_font);
                
                MonthRep_table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
                MonthRep_ScrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
				
            }
            catch(SQLException | ClassNotFoundException sqe)
            {
                new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ sqe,"/Vacations_Package/delete.png").setVisible(true);
            }
        }
    }//GEN-LAST:event_MonthRep_query_BtActionPerformed

    private void MonthRep_QStartDate_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MonthRep_QStartDate_BtActionPerformed
        MonthRep_VStartDate_Field.setText(new DatePickerFrame(this).setPickedDate());
    }//GEN-LAST:event_MonthRep_QStartDate_BtActionPerformed

    private void MonthRep_QEndDate_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MonthRep_QEndDate_BtActionPerformed
        MonthRep_VEndDate_Field.setText(new DatePickerFrame(this).setPickedDate());
    }//GEN-LAST:event_MonthRep_QEndDate_BtActionPerformed

    private void MonthRep_exitBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MonthRep_exitBtActionPerformed
        try 
        {        
            setClosed(true);
        } 
        catch (PropertyVetoException ex) 
        {
            new SQL_ErrorMessag_Dialog(this ,"PropertyVetoException : "+ ex,"/Vacations_Package/delete.png").setVisible(true);
        }
    }//GEN-LAST:event_MonthRep_exitBtActionPerformed

    private void MonthRep_section_BoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MonthRep_section_BoxActionPerformed
        MonthRep_selectedSectionName_Field.setText("");
    }//GEN-LAST:event_MonthRep_section_BoxActionPerformed

    private void MonthRep_selectSection_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MonthRep_selectSection_BtActionPerformed
        qq = new String[3];
        qq = new showTableForEmpDataReport(this,MonthRep_section_Box.getSelectedIndex()).getSelectedData();
        if(!qq[0].equals(""))  
        {
            selectedDataNo = Integer.parseInt(qq[0]);
            MonthRep_selectedSectionName_Field.setText(qq[1]);
            selectedDataString = qq[2];
        }

    }//GEN-LAST:event_MonthRep_selectSection_BtActionPerformed

    private void ClearAllFields()
    {
        MonthRep_selectedSectionName_Field.setText("");
        MonthRep_VStartDate_Field.setText("");
        MonthRep_VEndDate_Field.setText("");
        MonthRep_section_Box.setSelectedIndex(0);
        
        if(MonthRep_table != null)
        {
            for( int i = MonthRep_tableModel.getRowCount() - 1; i >= 0; i-- )
            {
                MonthRep_tableModel.removeRow(i);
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
     
    private DefaultTableModel MonthRep_tableModel;
    private Date SV_date1,SV_date2;					
    private String [] qq;
    private ArrayList MonthRep_list1,MonthRep_list15;
    private ResultSet MonthRep_Rs;
    private Connection MonthRep_Conn;
    private PreparedStatement MonthRep_pstm;
    private int selectedDataNo;
    private String selectedDataString;
    private final Font MonthRep_font;
   
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel MonthRep_Panel;
    private javax.swing.JButton MonthRep_QEndDate_Bt;
    private javax.swing.JButton MonthRep_QStartDate_Bt;
    private javax.swing.JScrollPane MonthRep_ScrollPane;
    private javax.swing.JToolBar MonthRep_ToolBar;
    private javax.swing.JTextField MonthRep_VEndDate_Field;
    private javax.swing.JLabel MonthRep_VEndDate_Lbl;
    private javax.swing.JTextField MonthRep_VStartDate_Field;
    private javax.swing.JLabel MonthRep_VStartDate_Lbl;
    private javax.swing.JPanel MonthRep_VacationCriteriaPanel;
    private javax.swing.JPanel MonthRep_empDataPanel;
    private javax.swing.JButton MonthRep_exitBt;
    private javax.swing.JButton MonthRep_exportBt;
    private javax.swing.JButton MonthRep_newBt;
    private javax.swing.JButton MonthRep_query_Bt;
    private javax.swing.JLabel MonthRep_reportAbout_Lbl;
    private javax.swing.JComboBox MonthRep_section_Box;
    private javax.swing.JButton MonthRep_selectSection_Bt;
    private javax.swing.JTextField MonthRep_selectedSectionName_Field;
    private javax.swing.JTable MonthRep_table;
    // End of variables declaration//GEN-END:variables
}