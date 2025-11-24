
package Vacations_Package;

import java.awt.Color;
import java.awt.ComponentOrientation;
import java.beans.PropertyVetoException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author Mos3b
 */
public class NewDeptInternalFrame extends javax.swing.JInternalFrame {

    /**
     * Creates new form NewDeptInternalFrame
     */
    public NewDeptInternalFrame() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        MDIF_Panel = new javax.swing.JPanel();
        NDIF_DName_Lbl = new javax.swing.JLabel();
        NDIF_DName_Field = new javax.swing.JTextField();
        NDIF_DAddress_Lbl = new javax.swing.JLabel();
        NDIF_DAddress_Field = new javax.swing.JTextField();
        NDIF_SectorName_Lbl = new javax.swing.JLabel();
        NDIF_SectorName_Field = new javax.swing.JTextField();
        NDIF_SectorName_Bt = new javax.swing.JButton();
        NDIF_GMName_Lbl = new javax.swing.JLabel();
        NDIF_GMName_Field = new javax.swing.JTextField();
        NDIF_GMName_Bt = new javax.swing.JButton();
        NDIF_MName_Lbl = new javax.swing.JLabel();
        NDIF_MName_Field = new javax.swing.JTextField();
        NDIF_MName_Bt = new javax.swing.JButton();
        NDIF_ToolBar = new javax.swing.JToolBar();
        NDIF_newBt = new javax.swing.JButton();
        NDIF_saveBt = new javax.swing.JButton();
        NDIF_exitBt = new javax.swing.JButton();

        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        setTitle("New Department Data Internal Frame");

        NDIF_DName_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        NDIF_DName_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        NDIF_DName_Lbl.setText("≈”„ «·ﬁ”„");

        NDIF_DName_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NDIF_DName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        NDIF_DAddress_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        NDIF_DAddress_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        NDIF_DAddress_Lbl.setText("⁄‰Ê«‰ «·ﬁ”„");

        NDIF_DAddress_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NDIF_DAddress_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        NDIF_SectorName_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        NDIF_SectorName_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        NDIF_SectorName_Lbl.setText("«·ﬁÿ«⁄ «· «»⁄ ·Â");

        NDIF_SectorName_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NDIF_SectorName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NDIF_SectorName_Field.setEditable(false);
        NDIF_SectorName_Field.setBackground(Color.white);

        NDIF_SectorName_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
        NDIF_SectorName_Bt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NDIF_SectorName_BtActionPerformed(evt);
            }
        });

        NDIF_GMName_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        NDIF_GMName_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        NDIF_GMName_Lbl.setText("«·≈œ«—… «·⁄«„… «· «»⁄ ·Â«");

        NDIF_GMName_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NDIF_GMName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NDIF_GMName_Field.setEditable(false);
        NDIF_GMName_Field.setBackground(Color.white);

        NDIF_GMName_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
        NDIF_GMName_Bt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NDIF_GMName_BtActionPerformed(evt);
            }
        });

        NDIF_MName_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        NDIF_MName_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        NDIF_MName_Lbl.setText("«·≈œ«—… «· «»⁄ ·Â«");

        NDIF_MName_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        NDIF_MName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NDIF_GMName_Field.setEditable(false);
        NDIF_GMName_Field.setBackground(Color.white);

        NDIF_MName_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
        NDIF_MName_Bt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NDIF_MName_BtActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout MDIF_PanelLayout = new javax.swing.GroupLayout(MDIF_Panel);
        MDIF_Panel.setLayout(MDIF_PanelLayout);
        MDIF_PanelLayout.setHorizontalGroup(
            MDIF_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MDIF_PanelLayout.createSequentialGroup()
                .addContainerGap(50, Short.MAX_VALUE)
                .addGroup(MDIF_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(MDIF_PanelLayout.createSequentialGroup()
                        .addComponent(NDIF_MName_Bt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(NDIF_MName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(23, 23, 23)
                        .addComponent(NDIF_MName_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(MDIF_PanelLayout.createSequentialGroup()
                        .addGroup(MDIF_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(MDIF_PanelLayout.createSequentialGroup()
                                .addComponent(NDIF_GMName_Bt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(NDIF_GMName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(NDIF_DAddress_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NDIF_DName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(MDIF_PanelLayout.createSequentialGroup()
                                .addComponent(NDIF_SectorName_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(NDIF_SectorName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(23, 23, 23)
                        .addGroup(MDIF_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(MDIF_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(NDIF_GMName_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(NDIF_DAddress_Lbl, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(NDIF_SectorName_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(NDIF_DName_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(81, Short.MAX_VALUE))
        );
        MDIF_PanelLayout.setVerticalGroup(
            MDIF_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MDIF_PanelLayout.createSequentialGroup()
                .addGap(77, 77, 77)
                .addGroup(MDIF_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NDIF_DName_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NDIF_DName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(MDIF_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NDIF_DAddress_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(NDIF_DAddress_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(MDIF_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(MDIF_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(NDIF_SectorName_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NDIF_SectorName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(NDIF_SectorName_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(MDIF_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(NDIF_GMName_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(MDIF_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(NDIF_GMName_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NDIF_GMName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30)
                .addGroup(MDIF_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(NDIF_MName_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(MDIF_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(NDIF_MName_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(NDIF_MName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(74, Short.MAX_VALUE))
        );

        NDIF_ToolBar.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        NDIF_ToolBar.setRollover(true);
        NDIF_ToolBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        NDIF_newBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        NDIF_newBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/new.png"))); // NOI18N
        NDIF_newBt.setText("  New  ");
        NDIF_newBt.setToolTipText("New Employee Data");
        NDIF_newBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        NDIF_newBt.setFocusable(false);
        NDIF_newBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        NDIF_newBt.setMaximumSize(new java.awt.Dimension(80, 50));
        NDIF_newBt.setPreferredSize(new java.awt.Dimension(70, 50));
        NDIF_newBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        NDIF_newBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NDIF_newBtActionPerformed(evt);
            }
        });
        NDIF_ToolBar.add(NDIF_newBt);

        NDIF_saveBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        NDIF_saveBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/save.png"))); // NOI18N
        NDIF_saveBt.setText("  Save  ");
        NDIF_saveBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        NDIF_saveBt.setFocusable(false);
        NDIF_saveBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        NDIF_saveBt.setMaximumSize(new java.awt.Dimension(80, 50));
        NDIF_saveBt.setPreferredSize(new java.awt.Dimension(70, 50));
        NDIF_saveBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        NDIF_saveBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NDIF_saveBtActionPerformed(evt);
            }
        });
        NDIF_ToolBar.add(NDIF_saveBt);

        NDIF_exitBt.setFont(new java.awt.Font("Tahoma", 0, 16)); // NOI18N
        NDIF_exitBt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/exit.png"))); // NOI18N
        NDIF_exitBt.setText("  Exit  ");
        NDIF_exitBt.setToolTipText("New Employee Data");
        NDIF_exitBt.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        NDIF_exitBt.setFocusable(false);
        NDIF_exitBt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        NDIF_exitBt.setMaximumSize(new java.awt.Dimension(80, 50));
        NDIF_exitBt.setPreferredSize(new java.awt.Dimension(70, 50));
        NDIF_exitBt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        NDIF_exitBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NDIF_exitBtActionPerformed(evt);
            }
        });
        NDIF_ToolBar.add(NDIF_exitBt);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(NDIF_ToolBar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(MDIF_Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(NDIF_ToolBar, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(MDIF_Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void NDIF_SectorName_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NDIF_SectorName_BtActionPerformed

        ww = new String[3];
        ww = new showTableToSelect(this,"Sectors",0).getSelectedData();
        if(!ww[0].equals(""))  
        {
            selectedSNo = Integer.parseInt(ww[0]);
            NDIF_SectorName_Field.setText(ww[1]);
            NDIF_GMName_Field.setText("");
            NDIF_MName_Field.setText("");
        }
    }//GEN-LAST:event_NDIF_SectorName_BtActionPerformed

    private void NDIF_GMName_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NDIF_GMName_BtActionPerformed

        ww = new String[3];
        ww = new showTableToSelect(this,"generalManagements",selectedSNo).getSelectedData();
        if(!ww[0].equals(""))  
        {
            selectedGMNo = Integer.parseInt(ww[0]);
            NDIF_GMName_Field.setText(ww[1]);
            NDIF_MName_Field.setText("");
        }
    }//GEN-LAST:event_NDIF_GMName_BtActionPerformed

    private void NDIF_newBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NDIF_newBtActionPerformed

        NDIF_MName_Field.setText("");
        NDIF_DName_Field.setText("");
        NDIF_DAddress_Field.setText("");
        NDIF_SectorName_Field.setText("");
        NDIF_GMName_Field.setText("");
    }//GEN-LAST:event_NDIF_newBtActionPerformed

    private void NDIF_saveBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NDIF_saveBtActionPerformed

        try
        {
            if(NDIF_DName_Field.getText().trim().equals("") || NDIF_DAddress_Field.getText().trim().equals("")
                || NDIF_SectorName_Field.getText().trim().equals("")|| NDIF_GMName_Field.getText().trim().equals("")
                ||NDIF_MName_Field.getText().trim().equals(""))
            {
                new Show_Message_Dialog(this ,"„‰ ›÷·ﬂ √ﬂ„· «·»Ì«‰«  √Ê·«") .setVisible(true);
            }
            else
            {
                Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
                NDIF_save_conn = new VacationsDB_Connection().getConnection();
                //NDIF_save_conn = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
                
                //Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
                //NDIF_save_conn = DriverManager.getConnection("jdbc:odbc:vacationsDB");

                NDIF_save_stm = NDIF_save_conn.createStatement();
                NDIF_save_Rs = NDIF_save_stm.executeQuery(" select departmentNo from departments order by departmentNo");
                NDIF_rowCount = 0;

                while(NDIF_save_Rs.next())
                {
                    NDIF_rowCount = NDIF_save_Rs.getInt(1);
                }
                NDIF_LastRowCount = NDIF_rowCount+1;

                NDIF_save_pstm1 = NDIF_save_conn.prepareStatement("insert into departments values(?,?,?,?,?,?)");

                NDIF_save_pstm1.setInt(1,NDIF_LastRowCount);
                NDIF_save_pstm1.setString(2,NDIF_DName_Field.getText());
                NDIF_save_pstm1.setString(3,NDIF_DAddress_Field.getText());
                NDIF_save_pstm1.setInt(4,selectedSNo);
                NDIF_save_pstm1.setInt(5,selectedGMNo);
                NDIF_save_pstm1.setInt(6,selectedMNo);

                NDIF_save_pstm1.executeUpdate();

                NDIF_save_conn.commit();
                new Show_Message_Dialog(this ," „ Õ›Ÿ «·»Ì«‰« ") .setVisible(true);
                
                NDIF_DName_Field.setText("");
                NDIF_DAddress_Field.setText("");
                NDIF_SectorName_Field.setText("");
                NDIF_GMName_Field.setText("");
                NDIF_MName_Field.setText("");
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
                if (NDIF_save_conn != null) NDIF_save_conn.close();
                if (NDIF_save_pstm1 != null) NDIF_save_pstm1.close();
                if (NDIF_save_stm != null) NDIF_save_stm.close();
                if (NDIF_save_Rs != null) NDIF_save_Rs.close();
            }
            catch(SQLException se)
            {}
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_NDIF_saveBtActionPerformed

    private void NDIF_exitBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NDIF_exitBtActionPerformed
        try 
        {        
            setClosed(true);
        } 
        catch (PropertyVetoException ex) 
        {
            new SQL_ErrorMessag_Dialog(this ,"SQL Error : "+ ex,"/Vacations_Package/delete.png").setVisible(true);
        }
    }//GEN-LAST:event_NDIF_exitBtActionPerformed

    private void NDIF_MName_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NDIF_MName_BtActionPerformed

        ww = new String[3];
        ww = new showTableToSelect(this,"managements",selectedGMNo).getSelectedData();
        {
            selectedMNo = Integer.parseInt(ww[0]);
            NDIF_MName_Field.setText(ww[1]);
        }
    }//GEN-LAST:event_NDIF_MName_BtActionPerformed


    private String [] ww;
    private Connection NDIF_save_conn;
    private Statement NDIF_save_stm;
    private PreparedStatement NDIF_save_pstm1;
    private ResultSet NDIF_save_Rs;
    private int NDIF_rowCount,NDIF_LastRowCount,selectedSNo,selectedGMNo,selectedMNo;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel MDIF_Panel;
    private javax.swing.JTextField NDIF_DAddress_Field;
    private javax.swing.JLabel NDIF_DAddress_Lbl;
    private javax.swing.JTextField NDIF_DName_Field;
    private javax.swing.JLabel NDIF_DName_Lbl;
    private javax.swing.JButton NDIF_GMName_Bt;
    private javax.swing.JTextField NDIF_GMName_Field;
    private javax.swing.JLabel NDIF_GMName_Lbl;
    private javax.swing.JButton NDIF_MName_Bt;
    private javax.swing.JTextField NDIF_MName_Field;
    private javax.swing.JLabel NDIF_MName_Lbl;
    private javax.swing.JButton NDIF_SectorName_Bt;
    private javax.swing.JTextField NDIF_SectorName_Field;
    private javax.swing.JLabel NDIF_SectorName_Lbl;
    private javax.swing.JToolBar NDIF_ToolBar;
    private javax.swing.JButton NDIF_exitBt;
    private javax.swing.JButton NDIF_newBt;
    private javax.swing.JButton NDIF_saveBt;
    // End of variables declaration//GEN-END:variables
}
