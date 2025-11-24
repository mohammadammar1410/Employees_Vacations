/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Vacations_Package;

import java.awt.Color;
import java.awt.ComponentOrientation;
import java.beans.PropertyVetoException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.StringTokenizer;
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
public class QV_InternalFrame extends javax.swing.JInternalFrame {

    /**
     * Creates new form QEmpD_InternalFrame
     */
    public QV_InternalFrame() {
        initComponents();
        QV_empName_Field.setEditable(false); QV_empName_Field.setBackground(Color.WHITE);
        QV_empManagment_Field.setEditable(false); QV_empManagment_Field.setBackground(Color.WHITE);
        QV_VStartDate_Field.setEditable(false); QV_VStartDate_Field.setBackground(Color.WHITE);
        QV_VEndDate_Field.setEditable(false); QV_VEndDate_Field.setBackground(Color.WHITE);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        QV_ToolBar = new javax.swing.JToolBar();
        QV_newBt = new javax.swing.JButton();
        QV_searchBt = new javax.swing.JButton();
        QV_exportBt = new javax.swing.JButton();
        QV_deleteBt = new javax.swing.JButton();
        QV_exitBt = new javax.swing.JButton();
        QV_Panel = new javax.swing.JPanel();
        QV_empDataPanel = new javax.swing.JPanel();
        QV_empNo_Lbl = new javax.swing.JLabel();
        QV_empNo_Field = new javax.swing.JTextField();
        QV_empName_Lbl = new javax.swing.JLabel();
        QV_empName_Field = new javax.swing.JTextField();
        QV_empManagment_Field = new javax.swing.JTextField();
        QV_empManagment_Lbl = new javax.swing.JLabel();
        QV_EmpName_Bt = new javax.swing.JButton();
        QV_VacationCriteriaPanel = new javax.swing.JPanel();
        QV_VStartDate_Lbl = new javax.swing.JLabel();
        QV_VStartDate_Field = new javax.swing.JTextField();
        QV_VEndDate_Lbl = new javax.swing.JLabel();
        QV_VEndDate_Field = new javax.swing.JTextField();
        QV_VType_Lbl = new javax.swing.JLabel();
        QV_VType_Box = new javax.swing.JComboBox();
        QV_query_Bt = new javax.swing.JButton();
        QV_QStartDate_Bt = new javax.swing.JButton();
        QV_QEndDate_Bt = new javax.swing.JButton();
        QV_ScrollPane = new javax.swing.JScrollPane();
        QV_table = new javax.swing.JTable();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("Query Employees Data");

        QV_ToolBar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        QV_ToolBar.setRollover(true);
        QV_ToolBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        QV_newBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        QV_newBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/new.png"))); // NOI18N
        QV_newBt.setText("  New  ");
        QV_newBt.setToolTipText("New Employee Data");
        QV_newBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        QV_newBt.setFocusable(false);
        QV_newBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        QV_newBt.setMaximumSize(new java.awt.Dimension(80, 50));
        QV_newBt.setPreferredSize(new java.awt.Dimension(70, 50));
        QV_newBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        QV_newBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QV_newBtActionPerformed(evt);
            }
        });
        QV_ToolBar.add(QV_newBt);

        QV_searchBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        QV_searchBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
        QV_searchBt.setText("Search");
        QV_searchBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        QV_searchBt.setFocusable(false);
        QV_searchBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        QV_searchBt.setMaximumSize(new java.awt.Dimension(80, 50));
        QV_searchBt.setMinimumSize(new java.awt.Dimension(45, 45));
        QV_searchBt.setPreferredSize(new java.awt.Dimension(70, 50));
        QV_searchBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        QV_searchBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QV_searchBtActionPerformed(evt);
            }
        });
        QV_ToolBar.add(QV_searchBt);

        QV_exportBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        QV_exportBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/export.png"))); // NOI18N
        QV_exportBt.setText("Export");
        QV_exportBt.setToolTipText("Export Employee Data");
        QV_exportBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        QV_exportBt.setFocusable(false);
        QV_exportBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        QV_exportBt.setMaximumSize(new java.awt.Dimension(80, 50));
        QV_exportBt.setPreferredSize(new java.awt.Dimension(70, 50));
        QV_exportBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        QV_exportBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QV_exportBtActionPerformed(evt);
            }
        });
        QV_ToolBar.add(QV_exportBt);

        QV_deleteBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        QV_deleteBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/delete.png"))); // NOI18N
        QV_deleteBt.setText("Delete");
        QV_deleteBt.setToolTipText("New Employee Data");
        QV_deleteBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        QV_deleteBt.setFocusable(false);
        QV_deleteBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        QV_deleteBt.setMaximumSize(new java.awt.Dimension(80, 50));
        QV_deleteBt.setPreferredSize(new java.awt.Dimension(70, 50));
        QV_deleteBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        QV_deleteBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QV_deleteBtActionPerformed(evt);
            }
        });
        QV_ToolBar.add(QV_deleteBt);

        QV_exitBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        QV_exitBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/exit.png"))); // NOI18N
        QV_exitBt.setText("  Exit  ");
        QV_exitBt.setToolTipText("New Employee Data");
        QV_exitBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        QV_exitBt.setFocusable(false);
        QV_exitBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        QV_exitBt.setMaximumSize(new java.awt.Dimension(80, 50));
        QV_exitBt.setPreferredSize(new java.awt.Dimension(70, 50));
        QV_exitBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        QV_exitBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QV_exitBtActionPerformed(evt);
            }
        });
        QV_ToolBar.add(QV_exitBt);

        QV_empDataPanel.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        QV_empNo_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        QV_empNo_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        QV_empNo_Lbl.setText("—ﬁ„ «·⁄«„·");

        QV_empNo_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        QV_empNo_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        QV_empNo_Field.requestFocus();
        QV_empNo_Field.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                QV_empNo_FieldKeyTyped(evt);
            }
        });

        QV_empName_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        QV_empName_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        QV_empName_Lbl.setText("≈”„ «·⁄«„·");

        QV_empName_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        QV_empName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        QV_empManagment_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        QV_empManagment_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        QV_empManagment_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        QV_empManagment_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        QV_empManagment_Lbl.setText("«·«œ«—…");

        QV_EmpName_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
        QV_EmpName_Bt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QV_EmpName_BtActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout QV_empDataPanelLayout = new javax.swing.GroupLayout(QV_empDataPanel);
        QV_empDataPanel.setLayout(QV_empDataPanelLayout);
        QV_empDataPanelLayout.setHorizontalGroup(
            QV_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(QV_empDataPanelLayout.createSequentialGroup()
                .addContainerGap(64, Short.MAX_VALUE)
                .addComponent(QV_empManagment_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(QV_empManagment_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(65, 65, 65)
                .addComponent(QV_EmpName_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(QV_empName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(QV_empName_Lbl)
                .addGap(78, 78, 78)
                .addComponent(QV_empNo_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(QV_empNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        QV_empDataPanelLayout.setVerticalGroup(
            QV_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(QV_empDataPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(QV_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(QV_EmpName_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(QV_empDataPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(QV_empNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(QV_empNo_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(QV_empName_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(QV_empManagment_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(QV_empManagment_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(QV_empName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        QV_VacationCriteriaPanel.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        QV_VStartDate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        QV_VStartDate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        QV_VStartDate_Lbl.setText("»œ«»… «·› —…");

        QV_VStartDate_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        QV_VStartDate_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        QV_empNo_Field.requestFocus();

        QV_VEndDate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        QV_VEndDate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        QV_VEndDate_Lbl.setText("‰Â«Ì… «·› —…");

        QV_VEndDate_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        QV_VEndDate_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        QV_empNo_Field.requestFocus();
        QV_VEndDate_Field.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                QV_VEndDate_FieldActionPerformed(evt);
            }
        });

        QV_VType_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        QV_VType_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        QV_VType_Lbl.setText("‰Ê⁄ «·√Ã«“…");

        QV_VType_Box.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        QV_VType_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[]
            { "«·ﬂ·","≈⁄ Ì«œÌ","⁄«—÷…","„—÷Ì" }));

    QV_query_Bt.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    QV_query_Bt.setText("≈” ⁄·«„");
    QV_query_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            QV_query_BtActionPerformed(evt);
        }
    });

    QV_QStartDate_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    QV_QStartDate_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            QV_QStartDate_BtActionPerformed(evt);
        }
    });

    QV_QEndDate_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
    QV_QEndDate_Bt.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            QV_QEndDate_BtActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout QV_VacationCriteriaPanelLayout = new javax.swing.GroupLayout(QV_VacationCriteriaPanel);
    QV_VacationCriteriaPanel.setLayout(QV_VacationCriteriaPanelLayout);
    QV_VacationCriteriaPanelLayout.setHorizontalGroup(
        QV_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, QV_VacationCriteriaPanelLayout.createSequentialGroup()
            .addContainerGap(100, Short.MAX_VALUE)
            .addComponent(QV_query_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(90, 90, 90)
            .addComponent(QV_VType_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(QV_VType_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(66, 66, 66)
            .addComponent(QV_QEndDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(QV_VEndDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(QV_VEndDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(62, 62, 62)
            .addComponent(QV_QStartDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(QV_VStartDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
            .addComponent(QV_VStartDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 88, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(71, Short.MAX_VALUE))
    );
    QV_VacationCriteriaPanelLayout.setVerticalGroup(
        QV_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(QV_VacationCriteriaPanelLayout.createSequentialGroup()
            .addGap(20, 20, 20)
            .addGroup(QV_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(QV_QEndDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(QV_QStartDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(QV_VacationCriteriaPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(QV_VStartDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(QV_VStartDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(QV_VEndDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(QV_VEndDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(QV_VType_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(QV_VType_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(QV_query_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addContainerGap(20, Short.MAX_VALUE))
    );

    QV_VType_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout QV_PanelLayout = new javax.swing.GroupLayout(QV_Panel);
    QV_Panel.setLayout(QV_PanelLayout);
    QV_PanelLayout.setHorizontalGroup(
        QV_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addComponent(QV_empDataPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        .addComponent(QV_VacationCriteriaPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
    );
    QV_PanelLayout.setVerticalGroup(
        QV_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(QV_PanelLayout.createSequentialGroup()
            .addContainerGap()
            .addComponent(QV_empDataPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(QV_VacationCriteriaPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    QV_ScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
    QV_ScrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    QV_tableModel = new javax.swing.table.DefaultTableModel(
        new Object [][]
        {},
        new String []
        {
            "—ﬁ„ «·√Ã«“…","ÌÊ„ »œ«Ì… «·√Ã«“…","»œ«Ì… «·√Ã«“…","ÌÊ„ ‰Â«Ì… «·√Ã«“…","‰Â«Ì… «·√Ã«“…","⁄œœ «·√Ì«„","‰Ê⁄ «·√Ã«“…"
        }

    )
    {public boolean isCellEditable(int row, int column){return false;}}
    ;
    //QV_tableModel.setFont( "Serif", Font.BOLD, 15));
    QV_table.setModel(QV_tableModel);

    QV_table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
    /*
    QV_table.setModel(new javax.swing.table.DefaultTableModel(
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
    QV_table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
    QV_ScrollPane.setViewportView(QV_table);
    QV_table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

    QV_table.setDefaultRenderer(Object.class, new WidthRenderer());

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(QV_ToolBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(QV_Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(QV_ScrollPane))
            .addContainerGap())
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(QV_ToolBar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(QV_Panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(QV_ScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents

    private void QV_newBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QV_newBtActionPerformed
        ClearAllFields();
    }//GEN-LAST:event_QV_newBtActionPerformed
    
    private void QV_searchBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QV_searchBtActionPerformed

        QV_search_stm=null;
	QV_search_rs=null;
			
	if(QV_empNo_Field.getText().equals(""))
	{
            new Show_Message_Dialog(this ,"„‰ ›÷·ﬂ √œŒ· —ﬁ„ «·⁄«„· √Ê·«").setVisible(true);
         }
	else
	{
            try
            {
                Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
                QV_searchConn = new VacationsDB_Connection().getConnection();
                //QV_searchConn = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
            
                //Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
		//QV_searchConn = DriverManager.getConnection("jdbc:odbc:vacationsDB");
		String query4=("select empTable2.empName,managements.managementName "
                                +"from (empTable2 "
				+"inner join managements on empTable2.managementNo = managements.managementNo) "
				+"where empTable2.empNo = "+Integer.parseInt(QV_empNo_Field.getText()));

                QV_search_stm=QV_searchConn.createStatement();
		QV_search_rs=QV_search_stm.executeQuery(query4);
		while(QV_search_rs.next())
		{
                    QV_empName_Field.setText(QV_search_rs.getString(1));
                    QV_empManagment_Field.setText (QV_search_rs.getString(2));
		}
		QV_query_Bt.setEnabled(true);
            }
            catch(SQLException | ClassNotFoundException sqe)
            {
                new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ sqe,"/Vacations_Package/delete.png").setVisible(true);
            }
	}
    }//GEN-LAST:event_QV_searchBtActionPerformed
    
    private void QV_exportBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QV_exportBtActionPerformed
        try
        {
            String filename = "";
            HSSFWorkbook hwb = new HSSFWorkbook();
            HSSFSheet sheet =  hwb.createSheet("new sheet");
            
            HSSFRow reportTitleRow =   sheet.createRow((short)1);
            reportTitleRow.createCell((short) 3).setCellValue(" ﬁ—Ì— √Õ«“«  ⁄‰ ⁄«„·");
                
            HSSFRow  empDataRow =   sheet.createRow((short)4);
            empDataRow.createCell((short) 0).setCellValue(QV_empManagment_Field.getText() +"");
            empDataRow.createCell((short) 1).setCellValue("«·≈œ«—…");
            empDataRow.createCell((short) 2).setCellValue(QV_empName_Field.getText() +"");
            empDataRow.createCell((short) 3).setCellValue("«·≈”„");
            empDataRow.createCell((short) 4).setCellValue(QV_empNo_Field.getText() +"");
            empDataRow.createCell((short) 5).setCellValue("—ﬁ„ «·⁄«„·");
            HSSFRow dateRow =   sheet.createRow((short)7);
            dateRow.createCell((short) 1).setCellValue(QV_VEndDate_Field.getText() +"");
            dateRow.createCell((short) 2).setCellValue("‰Â«Ì… «·› —…");
            dateRow.createCell((short) 4).setCellValue(QV_VStartDate_Field.getText() +"");
            dateRow.createCell((short) 5).setCellValue("»œ«Ì… «·› —…");
            
            Row rowhead=   sheet.createRow((short)10);
            createCell(hwb, rowhead, (short) 0, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"—ﬁ„ «·√Ã«“…");
            createCell(hwb, rowhead, (short) 1, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"ÌÊ„ »œ«Ì… «·√Ã«“…");
            createCell(hwb, rowhead, (short) 2, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM," «—ÌŒ »œ«Ì… «·√Ã«“…");
            createCell(hwb, rowhead, (short) 3, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"ÌÊ„ ‰Â«Ì… «·√Ã«“…");
            createCell(hwb, rowhead, (short) 4, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM," «—ÌŒ ‰Â«Ì… «·√Ã«“…");
            createCell(hwb, rowhead, (short) 5, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"⁄œœ «·√Ì«„");
            createCell(hwb, rowhead, (short) 6, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,"‰Ê⁄ «·√Ã«“…");
                
            for(int i=11;i < QV_table.getModel().getRowCount()+11;i++)
            {
                HSSFRow row = sheet.createRow((short)i);
                createCell(hwb, row, (short) 0, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,QV_table.getModel().getValueAt(i-11,0).toString());
                createCell(hwb, row, (short) 1, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,QV_table.getModel().getValueAt(i-11,1).toString());
                createCell(hwb, row, (short) 2, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,QV_table.getModel().getValueAt(i-11,2).toString());
                createCell(hwb, row, (short) 3, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,QV_table.getModel().getValueAt(i-11,3).toString());
                createCell(hwb, row, (short) 4, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,QV_table.getModel().getValueAt(i-11,4).toString());
                createCell(hwb, row, (short) 5, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,QV_table.getModel().getValueAt(i-11,5).toString());
                createCell(hwb, row, (short) 6, CellStyle.ALIGN_CENTER, CellStyle.VERTICAL_BOTTOM,QV_table.getModel().getValueAt(i-11,6).toString());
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
            new Show_Message_Dialog(this ," „ Õ›Ÿ «·„·›" ).setVisible(true);
         }
        catch ( IOException ex )
        {
            new SQL_ErrorMessag_Dialog(this ,"IO Error : "+ ex,"/Vacations_Package/delete.png").setVisible(true);
        }

    }//GEN-LAST:event_QV_exportBtActionPerformed
    
    private void QV_deleteBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QV_deleteBtActionPerformed
        
        try
        {
            if(new Show_Confirm_Dialog (this,"Â·  —Ìœ ›⁄·« Õ–› «·√Ã«“…","/Vacations_Package/delete.png").getConfirmation())
            {
                int ww = (int) QV_table.getValueAt( QV_table.getSelectedRow(),0);
                QV_tableModel.removeRow(QV_table.getSelectedRow());
                
                QV_deleteConn = new VacationsDB_Connection().getConnection();
                //QV_deleteConn = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
            
                //QV_deleteConn = DriverManager.getConnection("jdbc:odbc:vacationsDB");
                String sql = "DELETE FROM vacations WHERE vNo =  "+ww;
                QV_delete_stmt=QV_deleteConn.createStatement();
                int delete = QV_delete_stmt.executeUpdate(sql);
                if(delete == 1)
                {
                    new Show_Message_Dialog(this ," „ Õ–› «·√Ã«“…").setVisible(true);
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
                if (QV_deleteConn != null) QV_deleteConn.close();// 
                if (QV_delete_stmt != null) QV_delete_stmt.close();
            }
            catch(SQLException se)
            {}
        }
        QV_deleteBt.setEnabled(false);
    }//GEN-LAST:event_QV_deleteBtActionPerformed

    private void QV_empNo_FieldKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_QV_empNo_FieldKeyTyped

        char ch=evt.getKeyChar();
        if(ch < '0' || ch >'9' )
        evt.consume();
        QV_empNo_Field.addKeyListener(new keyTextFieldAutoComplete( QV_empNo_Field));
    }//GEN-LAST:event_QV_empNo_FieldKeyTyped

    private void QV_query_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QV_query_BtActionPerformed
           
	String queryOneTypeRS ;
        
        if(QV_tableModel.getRowCount()>0)
	{
            while (QV_tableModel.getRowCount() > 0)
            {
                QV_tableModel.removeRow(0);
            }
	}
        if(QV_VStartDate_Field.getText().equals("") || QV_VEndDate_Field.getText().equals(""))
        {
            new Show_Message_Dialog(this ,"„‰ ›÷·ﬂ √œŒ·  «—ÌŒ «·»œ«Ì… Ê  «—ÌŒ «·‰Â«Ì…").setVisible(true);
        }
        else
        {
            try
            {
                Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
                QV_query_Conn = new VacationsDB_Connection().getConnection();
                //QV_query_Conn = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
            
                //Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
		//QV_query_Conn = DriverManager.getConnection("jdbc:odbc:vacationsDB");
				
		if(QV_VType_Box.getSelectedIndex() ==0)
		{	
                    queryOneTypeRS 	= "SELECT vacations.vNo ,vacations.vStartDayName,vacations.vStartDayDate ,vacations.vEndDayName,vacations.vEndDayDate,"
                    			+ " vacations.noOfDays,vTypeTable.vType "
					+ " from (vacations "
					+ " inner join vTypeTable on vacations.vTypeId = vTypeTable.vTypeId) "
                                        + " where vacations.empNo = ? and vacations.vStartDayDate >= ? and vacations.vStartDayDate <= ?";
		}
		else
		{
                    queryOneTypeRS 	= "SELECT vacations.vNo ,vacations.vStartDayName,vacations.vStartDayDate ,vacations.vEndDayName,vacations.vEndDayDate,"
					+ " vacations.noOfDays,vTypeTable.vType "
					+ " from (vacations "
                                        + " inner join vTypeTable on vacations.vTypeId = vTypeTable.vTypeId) "
					+ " where vacations.empNo = ? and vacations.vStartDayDate >= ? and vacations.vStartDayDate <= ?"
					+ " and vacations.vTypeId = "+QV_VType_Box.getSelectedIndex();
		}
					
		QV_oneTypePstmt = QV_query_Conn.prepareStatement(queryOneTypeRS,ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
		QV_oneTypePstmt.setInt(1,Integer.parseInt(QV_empNo_Field.getText()));
		QV_oneTypePstmt.setString(2,QV_VStartDate_Field.getText());
		QV_oneTypePstmt.setString(3,QV_VEndDate_Field.getText());
					
		QV_oneTypeRs = QV_oneTypePstmt.executeQuery();
		QV_vsData = new Object [7];
		while(QV_oneTypeRs.next())
		{
                    QV_vsData[0] = QV_oneTypeRs.getInt(1);
                    QV_vsData[1] = QV_oneTypeRs.getString(2);
                    QV_vsData[2] = getMyDate (QV_oneTypeRs.getObject(3).toString());
                    QV_vsData[3] = QV_oneTypeRs.getString(4);
                    QV_vsData[4] = getMyDate (QV_oneTypeRs.getObject(5).toString());
                    QV_vsData[5] = QV_oneTypeRs.getDouble(6);
                    QV_vsData[6] = QV_oneTypeRs.getString(7);
                    QV_tableModel.addRow(QV_vsData);
		}
                JTableHeader QV_table_header = QV_table.getTableHeader();
                QV_table_header.setFont(new java.awt.Font("SansSerif", 1, 15));
		
                QV_table.setFont(new java.awt.Font("SansSerif", 1, 15));
                QV_table.setSelectionMode(0);
                QV_table.setRowHeight(30);
		ListSelectionModel cellSelectionModel = QV_table.getSelectionModel();
		cellSelectionModel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		cellSelectionModel.addListSelectionListener(new ListSelectionListener()
		{
                    @Override
                    public void valueChanged(ListSelectionEvent e)
                    {
			QV_deleteBt.setEnabled(true);
                    }
		});
            }
            catch(SQLException | ClassNotFoundException sqe)
            {
		new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ sqe,"/Vacations_Package/delete.png").setVisible(true);
            }
            finally
            {
		try
		{
                    if (QV_query_Conn != null) QV_query_Conn.close();
                    if (QV_oneTypeRs != null) QV_oneTypeRs.close();
                    if (QV_oneTypePstmt != null) QV_oneTypePstmt.close();
		}
		catch(SQLException se)
		{}
            }
	}
    }//GEN-LAST:event_QV_query_BtActionPerformed

    private void QV_QStartDate_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QV_QStartDate_BtActionPerformed
        QV_VStartDate_Field.setText(new DatePickerFrame(this).setPickedDate());
    }//GEN-LAST:event_QV_QStartDate_BtActionPerformed

    private void QV_QEndDate_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QV_QEndDate_BtActionPerformed
        QV_VEndDate_Field.setText(new DatePickerFrame(this).setPickedDate());
    }//GEN-LAST:event_QV_QEndDate_BtActionPerformed

    private void QV_exitBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QV_exitBtActionPerformed
        try 
        {        
            setClosed(true);
        } 
        catch (PropertyVetoException ex) 
        {
            new SQL_ErrorMessag_Dialog(this ,"PropertyVetoException Error : "+ ex,"/Vacations_Package/delete.png").setVisible(true);
        }
    }//GEN-LAST:event_QV_exitBtActionPerformed

    private void QV_VEndDate_FieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QV_VEndDate_FieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_QV_VEndDate_FieldActionPerformed

    private void QV_EmpName_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_QV_EmpName_BtActionPerformed
        ClearAllFields();
        String [] pp ;//= new String[2];
        pp = new showTableToSelectEmployees(this).getSelectedData();
        QV_empNo_Field.setText(pp[0]);
        QV_empName_Field.setText(pp[1]);
    }//GEN-LAST:event_QV_EmpName_BtActionPerformed

    private void ClearAllFields()
    {
        QV_empNo_Field.setText("");
        QV_empName_Field.setText("");
        QV_empManagment_Field.setText("");
        QV_VStartDate_Field.setText("");
        QV_VEndDate_Field.setText("");
        QV_VType_Box.setSelectedIndex(0);
        
        if(QV_table != null)
        {
            for( int i = QV_tableModel.getRowCount() - 1; i >= 0; i-- )
            {
                QV_tableModel.removeRow(i);
            }
        }
    }
    public String getMyDate (String str)
    {
	String str1=str;
	StringTokenizer t = new StringTokenizer(str1," ");
	String ss = t.nextToken();
	return ss;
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
     
    private Connection QV_deleteConn,QV_searchConn,QV_query_Conn;             
    private PreparedStatement QV_oneTypePstmt;
    private Statement QV_delete_stmt,QV_search_stm;
    private ResultSet QV_search_rs,QV_oneTypeRs;
    private DefaultTableModel QV_tableModel;
    private Object [] QV_vsData;
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton QV_EmpName_Bt;
    private javax.swing.JPanel QV_Panel;
    private javax.swing.JButton QV_QEndDate_Bt;
    private javax.swing.JButton QV_QStartDate_Bt;
    private javax.swing.JScrollPane QV_ScrollPane;
    private javax.swing.JToolBar QV_ToolBar;
    private javax.swing.JTextField QV_VEndDate_Field;
    private javax.swing.JLabel QV_VEndDate_Lbl;
    private javax.swing.JTextField QV_VStartDate_Field;
    private javax.swing.JLabel QV_VStartDate_Lbl;
    private javax.swing.JComboBox QV_VType_Box;
    private javax.swing.JLabel QV_VType_Lbl;
    private javax.swing.JPanel QV_VacationCriteriaPanel;
    private javax.swing.JButton QV_deleteBt;
    private javax.swing.JPanel QV_empDataPanel;
    private javax.swing.JTextField QV_empManagment_Field;
    private javax.swing.JLabel QV_empManagment_Lbl;
    private javax.swing.JTextField QV_empName_Field;
    private javax.swing.JLabel QV_empName_Lbl;
    private javax.swing.JTextField QV_empNo_Field;
    private javax.swing.JLabel QV_empNo_Lbl;
    private javax.swing.JButton QV_exitBt;
    private javax.swing.JButton QV_exportBt;
    private javax.swing.JButton QV_newBt;
    private javax.swing.JButton QV_query_Bt;
    private javax.swing.JButton QV_searchBt;
    private javax.swing.JTable QV_table;
    // End of variables declaration//GEN-END:variables
}
