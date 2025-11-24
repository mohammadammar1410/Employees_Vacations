/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Vacations_Package;

import java.awt.ComponentOrientation;
import java.awt.Font;
import java.awt.HeadlessException;
import java.beans.PropertyVetoException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JFileChooser;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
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
public class QEmpD_InternalFrame extends javax.swing.JInternalFrame 
{
    public QEmpD_InternalFrame() 
    {
        initComponents();
        QEmpD_font = new Font ( "SansSerif", Font.BOLD, 15); 
        QEmpD_deleteBt.setEnabled(false);
        QEmpD_table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
	QEmpD_ScrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        JTableHeader QED_header = QEmpD_table.getTableHeader();
	QED_header.setFont(QEmpD_font);
	QEmpD_table.setShowGrid(true);
	QEmpD_table.setFont(QEmpD_font);
	QEmpD_table.setRowHeight(25);
        
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        QEmpD_ToolBar = new javax.swing.JToolBar();
        QEmpD_newBt = new javax.swing.JButton();
        QEmpD_searchBt = new javax.swing.JButton();
        QEmpD_exportBt = new javax.swing.JButton();
        QEmpD_deleteBt = new javax.swing.JButton();
        QEmpD_newBt1 = new javax.swing.JButton();
        QEmpD_Panel = new javax.swing.JPanel();
        QEmpD_reportAbout_Lbl = new javax.swing.JLabel();
        QEmpD_section_Box = new javax.swing.JComboBox();
        QEmpD_selectedSectionName_Field = new javax.swing.JTextField();
        QEmpD_Separator = new javax.swing.JSeparator();
        EEmpD_selectSection_Bt = new javax.swing.JButton();
        QEmpD_ScrollPane = new javax.swing.JScrollPane();
        QEmpD_table = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Query Employees Data");

        QEmpD_ToolBar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        QEmpD_ToolBar.setRollover(true);
        QEmpD_ToolBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        QEmpD_newBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        QEmpD_newBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/new.png"))); // NOI18N
        QEmpD_newBt.setText("  New  ");
        QEmpD_newBt.setToolTipText("New Employee Data");
        QEmpD_newBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        QEmpD_newBt.setFocusable(false);
        QEmpD_newBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        QEmpD_newBt.setMaximumSize(new java.awt.Dimension(80, 50));
        QEmpD_newBt.setPreferredSize(new java.awt.Dimension(70, 50));
        QEmpD_newBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        QEmpD_newBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QEmpD_newBtActionPerformed(evt);
            }
        });
        QEmpD_ToolBar.add(QEmpD_newBt);

        QEmpD_searchBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        QEmpD_searchBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
        QEmpD_searchBt.setText("Search");
        QEmpD_searchBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        QEmpD_searchBt.setFocusable(false);
        QEmpD_searchBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        QEmpD_searchBt.setMaximumSize(new java.awt.Dimension(80, 50));
        QEmpD_searchBt.setMinimumSize(new java.awt.Dimension(45, 45));
        QEmpD_searchBt.setPreferredSize(new java.awt.Dimension(70, 50));
        QEmpD_searchBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        QEmpD_searchBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QEmpD_searchBtActionPerformed(evt);
            }
        });
        QEmpD_ToolBar.add(QEmpD_searchBt);

        QEmpD_exportBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        QEmpD_exportBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/export.png"))); // NOI18N
        QEmpD_exportBt.setText("  Export  ");
        QEmpD_exportBt.setToolTipText("Export Employee Data");
        QEmpD_exportBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        QEmpD_exportBt.setFocusable(false);
        QEmpD_exportBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        QEmpD_exportBt.setMaximumSize(new java.awt.Dimension(80, 50));
        QEmpD_exportBt.setPreferredSize(new java.awt.Dimension(70, 50));
        QEmpD_exportBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        QEmpD_exportBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QEmpD_exportBtActionPerformed(evt);
            }
        });
        QEmpD_ToolBar.add(QEmpD_exportBt);

        QEmpD_deleteBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        QEmpD_deleteBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/delete.png"))); // NOI18N
        QEmpD_deleteBt.setText("Delete");
        QEmpD_deleteBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        QEmpD_deleteBt.setFocusable(false);
        QEmpD_deleteBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        QEmpD_deleteBt.setMaximumSize(new java.awt.Dimension(80, 50));
        QEmpD_deleteBt.setPreferredSize(new java.awt.Dimension(70, 50));
        QEmpD_deleteBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        QEmpD_deleteBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QEmpD_deleteBtActionPerformed(evt);
            }
        });
        QEmpD_ToolBar.add(QEmpD_deleteBt);

        QEmpD_newBt1.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        QEmpD_newBt1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/exit.png"))); // NOI18N
        QEmpD_newBt1.setText("  Exit  ");
        QEmpD_newBt1.setToolTipText("New Employee Data");
        QEmpD_newBt1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        QEmpD_newBt1.setFocusable(false);
        QEmpD_newBt1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        QEmpD_newBt1.setMaximumSize(new java.awt.Dimension(80, 50));
        QEmpD_newBt1.setPreferredSize(new java.awt.Dimension(70, 50));
        QEmpD_newBt1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        QEmpD_newBt1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QEmpD_newBt1ActionPerformed(evt);
            }
        });
        QEmpD_ToolBar.add(QEmpD_newBt1);

        QEmpD_reportAbout_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        QEmpD_reportAbout_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        QEmpD_reportAbout_Lbl.setText(" ﬁ—Ì— ⁄‰");

        QEmpD_section_Box.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        QEmpD_section_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[]
            { "ﬁÿ«⁄", "≈œ«—… ⁄«„…", "≈œ«—…", "ﬁ”„"  }));
    QEmpD_section_Box.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            QEmpD_section_BoxActionPerformed(evt);
        }
    });

    QEmpD_selectedSectionName_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    QEmpD_selectedSectionName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    EEmpD_selectSection_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    EEmpD_selectSection_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            EEmpD_selectSection_BtActionPerformed(evt);
        }
    });

    QEmpD_ScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    QEmpD_ScrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    QEmpD_tableModel = new javax.swing.table.DefaultTableModel(
        new Object [][]
        {},
        new String []
        {
            "—ﬁ„ «·⁄«„·","≈”„ «·⁄«„·","«·—ﬁ„ «·ﬁÊ„Ì"," «—ÌŒ «·„Ì·«œ","⁄‰Ê«‰ «·„‰“·"," ·Ì›Ê‰ «·„‰“·"," ·Ì›Ê‰ «·⁄„·",
            "—ﬁ„ «·„Ê»«Ì·","«·„ƒÂ· «·Õ«·Ì","«· Œ’’","«·œ—Ã… «·⁄·„Ì…","”‰… «·„ƒÂ·","«· ﬁœÌ— «·⁄«„","«·ﬁÿ«⁄","«·≈œ«—… «·⁄«„…","«·≈œ«—…","«·ﬁ”„","⁄‰Ê«‰ «·⁄„·","«·„Ã„Ê⁄… «·ÊŸÌ›Ì…",
            "«·ÊŸÌ›…","«·⁄„· «·ﬁ«∆„ »Â"," «—ÌŒ «· ⁄ÌÌ‰","«·œ—Ã…"," «—ÌŒ «·œ—Ã…","«·—ﬁ„ «· «„Ì‰Ì","«·—ﬁ„ «·ÿ»Ì",
            "«·„Êﬁ› „‰ «· Ã‰Ìœ"," «—ÌŒ «·„Êﬁ› „‰ «· Ã‰Ìœ","«·—’Ìœ «·≈⁄ Ì«œÌ"
        }
    )
    {public boolean isCellEditable(int row, int column){return false;}}
    ;
    QEmpD_table.setModel(QEmpD_tableModel);

    /*
    QEmpD_table.setModel(null);
    */
    QEmpD_table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
    QEmpD_table.setGridColor(new java.awt.Color(51, 51, 51));
    QEmpD_ScrollPane.setViewportView(QEmpD_table);
    QEmpD_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    QEmpD_table.setDefaultRenderer(Object.class, new WidthRenderer());
    QEmpD_table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
    QEmpD_ScrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout QEmpD_PanelLayout = new javax.swing.GroupLayout(QEmpD_Panel);
    QEmpD_Panel.setLayout(QEmpD_PanelLayout);
    QEmpD_PanelLayout.setHorizontalGroup(
        QEmpD_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(QEmpD_PanelLayout.createSequentialGroup()
            .addContainerGap()
            .addGroup(QEmpD_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, QEmpD_PanelLayout.createSequentialGroup()
                    .addGap(0, 163, Short.MAX_VALUE)
                    .addComponent(QEmpD_selectedSectionName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(44, 44, 44)
                    .addComponent(EEmpD_selectSection_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(QEmpD_section_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(QEmpD_reportAbout_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 164, Short.MAX_VALUE))
                .addComponent(QEmpD_Separator, javax.swing.GroupLayout.Alignment.TRAILING))
            .addContainerGap())
        .addGroup(QEmpD_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(QEmpD_PanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(QEmpD_ScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 1134, Short.MAX_VALUE)
                .addContainerGap()))
    );
    QEmpD_PanelLayout.setVerticalGroup(
        QEmpD_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(QEmpD_PanelLayout.createSequentialGroup()
            .addGap(45, 45, 45)
            .addGroup(QEmpD_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(QEmpD_selectedSectionName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(QEmpD_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(QEmpD_reportAbout_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(QEmpD_section_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addComponent(EEmpD_selectSection_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(51, 51, 51)
            .addComponent(QEmpD_Separator, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(406, Short.MAX_VALUE))
        .addGroup(QEmpD_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(QEmpD_PanelLayout.createSequentialGroup()
                .addGap(157, 157, 157)
                .addComponent(QEmpD_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 371, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
    );

    QEmpD_section_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(QEmpD_ToolBar, javax.swing.GroupLayout.DEFAULT_SIZE, 1154, Short.MAX_VALUE)
                .addComponent(QEmpD_Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addContainerGap())
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(QEmpD_ToolBar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(QEmpD_Panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents

    private void QEmpD_newBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QEmpD_newBtActionPerformed
        ClearAllFields();
    }//GEN-LAST:event_QEmpD_newBtActionPerformed
    
    private void QEmpD_searchBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QEmpD_searchBtActionPerformed

	if(QEmpD_selectedSectionName_Field.getText().equals(""))
	{
            new Show_Message_Dialog(this ,"„‰ ›÷·ﬂ √ﬂ„· »Ì«‰«  «· ﬁ—Ì— √Ê·«").setVisible(true);    
	}
	else
	{
            QEmpD_exportBt.setEnabled(true);
            if(QEmpD_table != null)
            {
                for( int i = QEmpD_tableModel.getRowCount() - 1; i >= 0; i-- )
                {
                    QEmpD_tableModel.removeRow(i);
                }
            }
		
            try
            {
                Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
                QEmpD_search_Conn = new VacationsDB_Connection().getConnection();
                //QEmpD_search_Conn = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
            
                //Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
		//QEmpD_search_Conn = DriverManager.getConnection("jdbc:odbc:vacationsDB");
		//////////////////////////////////////////////////////////////////////////////////////////////////
                String QEmpD_query =("select  empTable2.empNo,"
                        + "empTable2.empName,"
                        + "empTable2.idNo,"
                        + "empTable2.birthDate,"
                        + "empTable2.homeAdd,"
                        +"empTable2.homeTelNo,"
                        + "empTable2.workTelNo,"
                        + "empTable2.mobileNo,"
                        + "Sectors.sectorName,"
                        +"generalManagements.generalManagementName,"
                        + "managements.managementName,"
                        + "departments.departmentName,"
                        + "empTable2.workAdd,"
                        +"jobGroupTable.jobGroupName,"
                        + "empTable2.employment,"
                        + "empTable2.work,"
                        + "empTable2.workStartDate,"
                        + "ranksTable.rankName,"
                        +"empTable2.rankDate,"
                        + "empTable2.tameenNo,"
                        + "empTable2.medicalNo,"
                        + "militaryStatusTable.MilitaryStatusName,"
                        + "empTable2.melitaryStatusDate,"
                        +"empTable2.noOfkindA"
                        +" from (((((((empTable2 "
                        +"inner join Sectors on empTable2.sectorNo = Sectors.sectorNo) "
                        +"inner join generalManagements on empTable2.generalManagementNo = generalManagements.generalManagementNo) "
                        +"inner join managements on empTable2.managementNo = managements.managementNo) "
                        +"inner join departments on empTable2.departmentNo = departments.departmentNo) "
                        +"inner join jobGroupTable on empTable2.jobGroupID = jobGroupTable.jobGroupID) "
                        +"inner join ranksTable on empTable2.rankID = ranksTable.RankID) "
                        +"inner join militaryStatusTable on empTable2.melitaryStatus = militaryStatusTable.MilitaryStatusID) "
                        +" where empTable2."+qq[2]+" = " + selectedDataNo);
                        
                QEmpD_st = QEmpD_search_Conn.createStatement();
		QEmpD_RSS = QEmpD_st.executeQuery(QEmpD_query);
		while(QEmpD_RSS.next())
		{
                    Object [] QEmpD_row = new Object[29];
                    Object [] zzzzzz;// = new Object[5];
                    
                    int empNoToFitchQua;// = 0;
                    empNoToFitchQua = QEmpD_RSS.getInt(1);
                    QEmpD_row[0] = empNoToFitchQua;
                    QEmpD_row[1] = QEmpD_RSS.getString(2);
                    QEmpD_row[2] = QEmpD_RSS.getString(3);
                    QEmpD_row[3] = QEmpD_RSS.getObject(4).toString().substring(0, 10);
                    QEmpD_row[4] = QEmpD_RSS.getString(5);
                    QEmpD_row[5] = QEmpD_RSS.getString(6);
                    QEmpD_row[6] = QEmpD_RSS.getString(7);
                    QEmpD_row[7] = QEmpD_RSS.getString(8);
                    zzzzzz = Fetch_LastQualifications(empNoToFitchQua);
                    QEmpD_row[8] = zzzzzz[0];
                    QEmpD_row[9] = zzzzzz[1];
                    QEmpD_row[10] = zzzzzz[2];
                    QEmpD_row[11] = zzzzzz[3];
                    QEmpD_row[12] = zzzzzz[4];
                    QEmpD_row[13] = QEmpD_RSS.getString(9);
                    QEmpD_row[14] = QEmpD_RSS.getString(10);
                    QEmpD_row[15] = QEmpD_RSS.getString(11);
                    QEmpD_row[16] = QEmpD_RSS.getString(12);
                    QEmpD_row[17] = QEmpD_RSS.getString(13);
                    QEmpD_row[18] = QEmpD_RSS.getString(14);
                    QEmpD_row[19] = QEmpD_RSS.getString(15);
                    QEmpD_row[20] = QEmpD_RSS.getString(16);
                    QEmpD_row[21] = QEmpD_RSS.getObject(17).toString().substring(0, 10);
                    QEmpD_row[22] = QEmpD_RSS.getString(18);
                    QEmpD_row[23] = QEmpD_RSS.getObject(19).toString().substring(0, 10);
                    QEmpD_row[24] = QEmpD_RSS.getString(20);
                    QEmpD_row[25] = QEmpD_RSS.getString(21);
                    QEmpD_row[26] = QEmpD_RSS.getString(22);
                    QEmpD_row[27] = QEmpD_RSS.getObject(23).toString().substring(0, 10);
                    QEmpD_row[28] = QEmpD_RSS.getString(24);
				
                    QEmpD_tableModel.addRow (QEmpD_row);
		}
                
		QEmpD_ScrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
                ListSelectionModel cellSelectionModel = QEmpD_table.getSelectionModel();
		cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		cellSelectionModel.addListSelectionListener(new ListSelectionListener()
		{
                    @Override
                    public void valueChanged(ListSelectionEvent e)
                    {
                        QEmpD_deleteBt.setEnabled(true);
                    }
		});
		/*
				
		QEmpD_table.addMouseListener(new MouseAdapter() 
		{
                    public void mouseClicked(MouseEvent e) 
                    {
                        if (e.getClickCount() == 2) 
			{
                            JTable target = (JTable)e.getSource();
                            int row = target.getSelectedRow();
                            DobleClicked_EEmpD_Frame qq = new DobleClicked_EEmpD_Frame(Integer.parseInt(QEmpD_table.getModel().getValueAt(row,0).toString()));
                            qq.setVisible(true);
			}
                    }
		});
		*/
            }
            catch(SQLException | ClassNotFoundException sqe)
            {
                new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ sqe,"/Vacations_Package/delete.png").setVisible(true);
            }
            finally
            {
                try
		{
                    if (QEmpD_search_Conn != null) QEmpD_search_Conn.close();
                    if (QEmpD_RSS != null) QEmpD_RSS.close();
                    if (QEmpD_st != null) QEmpD_st.close();
					
		}
		catch(SQLException se)
		{}
            }
	}
    }//GEN-LAST:event_QEmpD_searchBtActionPerformed

    private void QEmpD_deleteBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QEmpD_deleteBtActionPerformed
        
        QEmpD_delete_stm=null;
	try
	{
            if(new Show_Confirm_Dialog (this,"Â·  —Ìœ ›⁄·« Õ–› »Ì«‰«  «·⁄«„·","/Vacations_Package/delete.png").getConfirmation())
            {
                int selectedRowNo = (int) QEmpD_table.getValueAt( QEmpD_table.getSelectedRow(),0);
		((DefaultTableModel)QEmpD_table.getModel()).removeRow(QEmpD_table.getSelectedRow());
		
                QEmpD_delete_Conn = new VacationsDB_Connection().getConnection();
                //QEmpD_delete_Conn = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
                
                                        //QEmpD_delete_Conn = DriverManager.getConnection("jdbc:odbc:vacationsDB");
		String sql = "DELETE FROM empTable2 WHERE empNo =  "+selectedRowNo;
		QEmpD_delete_stm = QEmpD_delete_Conn.createStatement();
		int delete = QEmpD_delete_stm.executeUpdate(sql);
		if(delete == 1)
		{
                    new Show_Message_Dialog(this ,"  „ Õ–› »Ì«‰«  «·⁄«„·").setVisible(true);
		}
            }
            else {}
	}
        catch(SQLException sqe)
	{
            new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ sqe,"/Vacations_Package/delete.png").setVisible(true);
	}
	finally
	{
            try
            {
                if (QEmpD_delete_Conn != null) QEmpD_delete_Conn.close();
		if (QEmpD_delete_stm != null) QEmpD_delete_stm.close();
            }
            catch(SQLException se)
            {}
	}
	QEmpD_deleteBt.setEnabled(false);
    }//GEN-LAST:event_QEmpD_deleteBtActionPerformed
    
    private void QEmpD_exportBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QEmpD_exportBtActionPerformed
        
        try
	{
            String filename = "";
            HSSFWorkbook hwb = new HSSFWorkbook();
            HSSFSheet sheet =  hwb.createSheet("new sheet");
            Row rowhead = sheet.createRow((short)5);

            createCell(hwb, rowhead, (short) 0, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"—ﬁ„ «·⁄«„·");
            createCell(hwb, rowhead, (short) 1, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"≈”„ «·⁄«„·");
            createCell(hwb, rowhead, (short) 2, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·—ﬁ„ «·ﬁÊ„Ì");
            createCell(hwb, rowhead, (short) 3, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER," «—ÌŒ «·„Ì·«œ"); 
            createCell(hwb, rowhead, (short) 4, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"⁄‰Ê«‰ «·„‰“·");
            createCell(hwb, rowhead, (short) 5, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER," ·Ì›Ê‰ «·„‰“·");
            createCell(hwb, rowhead, (short) 6, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER," ·Ì›Ê‰ «·⁄„·");
            createCell(hwb, rowhead, (short) 7, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"—ﬁ„ «·„Ê»«Ì·");
            createCell(hwb, rowhead, (short) 8, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·„ƒÂ· «·Õ«·Ì");
            createCell(hwb, rowhead, (short) 9, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«· Œ’’");
            createCell(hwb, rowhead, (short) 10, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·œ—Ã… «·⁄·„Ì…");
            createCell(hwb, rowhead, (short) 11, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"”‰… «·„ƒÂ·");
            createCell(hwb, rowhead, (short) 12, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«· ﬁœÌ— «·⁄«„");
            createCell(hwb, rowhead, (short) 13, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·ﬁÿ«⁄");
            createCell(hwb, rowhead, (short) 14, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·≈œ«—… «·⁄«„…");
            createCell(hwb, rowhead, (short) 15, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·≈œ«—…");
            createCell(hwb, rowhead, (short) 16, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·ﬁ”„");
            createCell(hwb, rowhead, (short) 17, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"⁄‰Ê«‰ «·⁄„·");
            createCell(hwb, rowhead, (short) 18, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·„Ã„Ê⁄… «·ÊŸÌ›Ì…");
            createCell(hwb, rowhead, (short) 19, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·ÊŸÌ›…");
            createCell(hwb, rowhead, (short) 20, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·⁄„· «·ﬁ«∆„ »Â");
            createCell(hwb, rowhead, (short) 21, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER," «—ÌŒ «· ⁄ÌÌ‰");
            createCell(hwb, rowhead, (short) 22, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·œ—Ã…");
            createCell(hwb, rowhead, (short) 23, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER," «—ÌŒ «·œ—Ã…");
            createCell(hwb, rowhead, (short) 24, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·—ﬁ„ «· √„Ì‰Ì");
            createCell(hwb, rowhead, (short) 25, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·—ﬁ„ «·ÿ»Ì");
            createCell(hwb, rowhead, (short) 26, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·„Êﬁ› „‰ «· √„Ì‰");
            createCell(hwb, rowhead, (short) 27, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER," «—ÌŒ «·„Êﬁ› „‰ «· Ã‰Ìœ");
            createCell(hwb, rowhead, (short) 28, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_CENTER,"«·—’Ìœ «·≈⁄ Ì«œÌ");

            for(int i = 6;i < QEmpD_table.getModel().getRowCount()+6 ;i++)		
            {
                HSSFRow row =  sheet.createRow((short)i);
			
		createCell(hwb, row, (short) 0, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,0).toString());
		createCell(hwb, row, (short) 1, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,1).toString());
		createCell(hwb, row, (short) 2, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,2).toString());
		createCell(hwb, row, (short) 3, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,3).toString());
		createCell(hwb, row, (short) 4, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,4).toString());
		createCell(hwb, row, (short) 5, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,5).toString());
		createCell(hwb, row, (short) 6, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,6).toString());
		createCell(hwb, row, (short) 7, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,7).toString());
		createCell(hwb, row, (short) 8, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,8).toString());
		createCell(hwb, row, (short) 9, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,9).toString());
		createCell(hwb, row, (short) 10, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,10).toString());
		createCell(hwb, row, (short) 11, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,11).toString());
		createCell(hwb, row, (short) 12, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,12).toString());
		createCell(hwb, row, (short) 13, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,13).toString());
		createCell(hwb, row, (short) 14, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,14).toString());
		createCell(hwb, row, (short) 15, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,15).toString());
		createCell(hwb, row, (short) 16, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,16).toString());
		createCell(hwb, row, (short) 17, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,17).toString());
		createCell(hwb, row, (short) 18, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,18).toString());
		createCell(hwb, row, (short) 19, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,19).toString());
		createCell(hwb, row, (short) 20, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,20).toString());
		createCell(hwb, row, (short) 21, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,21).toString());
		createCell(hwb, row, (short) 22, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,22).toString());
		createCell(hwb, row, (short) 23, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,23).toString());
                createCell(hwb, row, (short) 24, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,24).toString());
                createCell(hwb, row, (short) 25, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,25).toString());
                createCell(hwb, row, (short) 26, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,26).toString());
                createCell(hwb, row, (short) 27, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,27).toString());
                createCell(hwb, row, (short) 28, CellStyle.ALIGN_CENTER_SELECTION, CellStyle.VERTICAL_CENTER, QEmpD_table.getModel().getValueAt(i-6,28).toString());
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
	catch ( HeadlessException | IOException ex )
	{
            new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ ex,"/Vacations_Package/delete.png").setVisible(true);
	}

    }//GEN-LAST:event_QEmpD_exportBtActionPerformed
    
    private void QEmpD_newBt1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QEmpD_newBt1ActionPerformed
        try 
        {        
            setClosed(true);
        } 
        catch (PropertyVetoException ex) 
        {
            new SQL_ErrorMessag_Dialog(this ,"PropertyVetoException Error : "+ ex,"/Vacations_Package/delete.png").setVisible(true);
        }
    }//GEN-LAST:event_QEmpD_newBt1ActionPerformed

    private void EEmpD_selectSection_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EEmpD_selectSection_BtActionPerformed
        qq = new String[3];
        qq = new showTableForEmpDataReport(this,QEmpD_section_Box.getSelectedIndex()).getSelectedData();
        
        if(!qq[0].equals(""))  
        {    
            selectedDataNo = Integer.parseInt(qq[0]);
            QEmpD_selectedSectionName_Field.setText(qq[1]);
        }
    }//GEN-LAST:event_EEmpD_selectSection_BtActionPerformed

    private void QEmpD_section_BoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QEmpD_section_BoxActionPerformed
        QEmpD_selectedSectionName_Field.setText("");
    }//GEN-LAST:event_QEmpD_section_BoxActionPerformed

    private void ClearAllFields()
    {
        QEmpD_selectedSectionName_Field.setText("");
        QEmpD_section_Box.setSelectedIndex(0);
        if(QEmpD_table != null)
        {
            for( int i = QEmpD_tableModel.getRowCount() - 1; i >= 0; i-- )
            {
                QEmpD_tableModel.removeRow(i);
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
    
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    private Object[] Fetch_LastQualifications( int aEmpNo_ToFitchQua)
    {
        int EmpNo_ToFitchQua = aEmpNo_ToFitchQua;
        Object [] Fetch_LastQua_Row = new Object[5];
        try
        {	
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            EEmpD_Fetch_LastQua_conn = new VacationsDB_Connection().getConnection();
            //EEmpD_Fetch_LastQua_conn = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
            
            //Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
            //EEmpD_Fetch_LastQua_conn = DriverManager.getConnection("jdbc:odbc:vacationsDB");
              
            String EEmpD_Fetch_LastQua_query = ("select QualificationsTable.Q_Name,QualificationsTable.Q_Dept_Name,QualificationsTable.Q_Degree,"
                                                +"QualificationsTable.Q_Year,QualificationsTable.Q_Estimate"
                                                +" from QualificationsTable "
                                                +"where QualificationsTable.empNo = "+EmpNo_ToFitchQua+" order by QualificationsTable.Q_Year") ;
            EEmpD_Fetch_LastQua_stmt = EEmpD_Fetch_LastQua_conn.createStatement();
            EEmpD_Fetch_LastQua_Rs = EEmpD_Fetch_LastQua_stmt.executeQuery(EEmpD_Fetch_LastQua_query);
           
            while(EEmpD_Fetch_LastQua_Rs.next())
            {
                Fetch_LastQua_Row[0] = EEmpD_Fetch_LastQua_Rs.getString(1);
                Fetch_LastQua_Row[1] = EEmpD_Fetch_LastQua_Rs.getString(2);
                Fetch_LastQua_Row[2] = EEmpD_Fetch_LastQua_Rs.getString(3);
                Fetch_LastQua_Row[3] = EEmpD_Fetch_LastQua_Rs.getInt(4);
                Fetch_LastQua_Row[4] = EEmpD_Fetch_LastQua_Rs.getString(5);
            }	
            if(Fetch_LastQua_Row[0] == null)
            {
               Fetch_LastQua_Row[0] = "NA";
                Fetch_LastQua_Row[1] = "NA";
                Fetch_LastQua_Row[2] = "NA";
                Fetch_LastQua_Row[3] = "NA";
                Fetch_LastQua_Row[4] = "NA";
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
                if (EEmpD_Fetch_LastQua_conn != null) EEmpD_Fetch_LastQua_conn.close();
                if (EEmpD_Fetch_LastQua_stmt != null) EEmpD_Fetch_LastQua_stmt.close();
                //if (EEmpD_Fetch_LastQua_Rs != null) EEmpD_Fetch_LastQua_Rs.close();
            }
            catch(SQLException se)
            {}
        }
        return Fetch_LastQua_Row;
    }
///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////    
    
    private int selectedDataNo;
    private Connection QEmpD_search_Conn,QEmpD_delete_Conn,EEmpD_Fetch_LastQua_conn;             
    private Statement QEmpD_st,QEmpD_delete_stm,EEmpD_Fetch_LastQua_stmt;
    private ResultSet QEmpD_RSS,EEmpD_Fetch_LastQua_Rs;
    private String [] qq;
    private DefaultTableModel QEmpD_tableModel;
    private final Font QEmpD_font;
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton EEmpD_selectSection_Bt;
    private javax.swing.JPanel QEmpD_Panel;
    private javax.swing.JScrollPane QEmpD_ScrollPane;
    private javax.swing.JSeparator QEmpD_Separator;
    private javax.swing.JToolBar QEmpD_ToolBar;
    private javax.swing.JButton QEmpD_deleteBt;
    private javax.swing.JButton QEmpD_exportBt;
    private javax.swing.JButton QEmpD_newBt;
    private javax.swing.JButton QEmpD_newBt1;
    private javax.swing.JLabel QEmpD_reportAbout_Lbl;
    private javax.swing.JButton QEmpD_searchBt;
    private javax.swing.JComboBox QEmpD_section_Box;
    private javax.swing.JTextField QEmpD_selectedSectionName_Field;
    private javax.swing.JTable QEmpD_table;
    // End of variables declaration//GEN-END:variables
}
