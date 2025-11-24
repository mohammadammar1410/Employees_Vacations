/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Vacations_Package;

import java.awt.Color;
import java.awt.Component;
import java.awt.ComponentOrientation;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/**
 *
 * @author Mos3b
 */
public final class Edit_Import_Vs_Dialog extends javax.swing.JDialog {

    /**
     * Creates new form AddQualificationDialog
     * @param parent
     * @param aDataToEdit
     */
    public Edit_Import_Vs_Dialog(Component parent,String [] aDataToEdit) 
    {     
        initComponents();
        E_I_Vs_D_empNo_Field.setEditable(false); E_I_Vs_D_empNo_Field.setBackground(Color.WHITE);
        E_I_Vs_D_empName_Field.setEditable(false); E_I_Vs_D_empName_Field.setBackground(Color.WHITE);
        E_I_Vs_D_VStartDate_Field.setEditable(false); E_I_Vs_D_VStartDate_Field.setBackground(Color.WHITE);
        E_I_Vs_D_VEndDate_Field.setEditable(false); E_I_Vs_D_VEndDate_Field.setBackground(Color.WHITE);
        E_I_Vs_D_NoOfDays_Field.setEditable(false); E_I_Vs_D_NoOfDays_Field.setBackground(Color.WHITE);
        E_I_Vs_D_CheckBox.setEnabled(false);
        E_Q_D_DataToEdit = new String[5];
        E_Q_D_DataToEdit = aDataToEdit;
        setLocationRelativeTo(parent);
        setTitle("  ⁄œÌ· «·√Ã«“«  ");
        setModal(true);
        
        E_I_Vs_D_empNo_Field.setText(E_Q_D_DataToEdit[0]);
        E_I_Vs_D_empName_Field.setText(E_Q_D_DataToEdit[1]);
        E_I_Vs_D_VStartDate_Field.setText(E_Q_D_DataToEdit[2]);
        E_I_Vs_D_VEndDate_Field.setText(E_Q_D_DataToEdit[3]) ;
        E_I_Vs_D_VType_Box.setSelectedIndex(Integer.parseInt(E_Q_D_DataToEdit[4]));
        E_I_Vs_D_NoOfDays_Field.setText(""+daysBetween(E_I_Vs_D_VStartDate_Field.getText() , E_I_Vs_D_VEndDate_Field.getText()));
        
        setVisible(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        E_I_Vs_D_Panel = new javax.swing.JPanel();
        E_I_Vs_D_Separator = new javax.swing.JSeparator();
        E_I_Vs_D_OkBt = new javax.swing.JButton();
        E_I_Vs_D_CancelBt = new javax.swing.JButton();
        E_I_Vs_D_VStartDate_Lbl = new javax.swing.JLabel();
        E_I_Vs_D_VStartDate_Field = new javax.swing.JTextField();
        E_I_Vs_D_VStartDate_Bt = new javax.swing.JButton();
        E_I_Vs_D_VEndDate_Lbl = new javax.swing.JLabel();
        E_I_Vs_D_VEndDate_Field = new javax.swing.JTextField();
        E_I_Vs_D_VEndDate_Bt = new javax.swing.JButton();
        E_I_Vs_D_VType_Lbl = new javax.swing.JLabel();
        E_I_Vs_D_VType_Box = new javax.swing.JComboBox();
        E_I_Vs_D_empNo_Lbl = new javax.swing.JLabel();
        E_I_Vs_D_empNo_Field = new javax.swing.JTextField();
        E_I_Vs_D_empName_Lbl = new javax.swing.JLabel();
        E_I_Vs_D_empName_Field = new javax.swing.JTextField();
        E_I_Vs_D_NoOfDays_Lbl = new javax.swing.JLabel();
        E_I_Vs_D_NoOfDays_Field = new javax.swing.JTextField();
        E_I_Vs_D_CheckBox = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Edit Vacation Dialog");

        E_I_Vs_D_OkBt.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        E_I_Vs_D_OkBt.setText("OK");
        E_I_Vs_D_OkBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                E_I_Vs_D_OkBtActionPerformed(evt);
            }
        });

        E_I_Vs_D_CancelBt.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        E_I_Vs_D_CancelBt.setText("Cancel");
        E_I_Vs_D_CancelBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                E_I_Vs_D_CancelBtActionPerformed(evt);
            }
        });

        E_I_Vs_D_VStartDate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        E_I_Vs_D_VStartDate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        E_I_Vs_D_VStartDate_Lbl.setText("»œ«Ì… «·√Ã«“…");

        E_I_Vs_D_VStartDate_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        E_I_Vs_D_VStartDate_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        E_I_Vs_D_empNo_Field.requestFocus();

        E_I_Vs_D_VStartDate_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
        E_I_Vs_D_VStartDate_Bt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                E_I_Vs_D_VStartDate_BtActionPerformed(evt);
            }
        });

        E_I_Vs_D_VEndDate_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        E_I_Vs_D_VEndDate_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        E_I_Vs_D_VEndDate_Lbl.setText("‰Â«Ì… «·√Ã«“…");

        E_I_Vs_D_VEndDate_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        E_I_Vs_D_VEndDate_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        E_I_Vs_D_empNo_Field.requestFocus();

        E_I_Vs_D_VEndDate_Bt.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Vacations_Package/search.png"))); // NOI18N
        E_I_Vs_D_VEndDate_Bt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                E_I_Vs_D_VEndDate_BtActionPerformed(evt);
            }
        });

        E_I_Vs_D_VType_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        E_I_Vs_D_VType_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        E_I_Vs_D_VType_Lbl.setText("‰Ê⁄ «·√Ã«“…");

        E_I_Vs_D_VType_Box.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        E_I_Vs_D_VType_Box.setModel(new javax.swing.DefaultComboBoxModel(new String[]
            { "≈⁄ Ì«œÌ","⁄«—÷…","„—÷Ì" }));
    E_I_Vs_D_VType_Box.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            E_I_Vs_D_VType_BoxActionPerformed(evt);
        }
    });

    E_I_Vs_D_empNo_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    E_I_Vs_D_empNo_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    E_I_Vs_D_empNo_Lbl.setText("—ﬁ„ «·⁄«„·");

    E_I_Vs_D_empNo_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    E_I_Vs_D_empNo_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    E_I_Vs_D_empNo_Field.requestFocus();

    E_I_Vs_D_empName_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    E_I_Vs_D_empName_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    E_I_Vs_D_empName_Lbl.setText("≈”„ «·⁄«„·");

    E_I_Vs_D_empName_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    E_I_Vs_D_empName_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);

    E_I_Vs_D_NoOfDays_Lbl.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    E_I_Vs_D_NoOfDays_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
    E_I_Vs_D_NoOfDays_Lbl.setText("⁄œœ «·√Ì«„ ");

    E_I_Vs_D_NoOfDays_Field.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
    E_I_Vs_D_NoOfDays_Field.setHorizontalAlignment(javax.swing.JTextField.CENTER);
    E_I_Vs_D_empNo_Field.requestFocus();

    E_I_Vs_D_CheckBox.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
    E_I_Vs_D_CheckBox.setText("‰’› ÌÊ„ ");
    E_I_Vs_D_CheckBox.addActionListener(new java.awt.event.ActionListener() {
        public void actionPerformed(java.awt.event.ActionEvent evt) {
            E_I_Vs_D_CheckBoxActionPerformed(evt);
        }
    });

    javax.swing.GroupLayout E_I_Vs_D_PanelLayout = new javax.swing.GroupLayout(E_I_Vs_D_Panel);
    E_I_Vs_D_Panel.setLayout(E_I_Vs_D_PanelLayout);
    E_I_Vs_D_PanelLayout.setHorizontalGroup(
        E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(E_I_Vs_D_PanelLayout.createSequentialGroup()
            .addComponent(E_I_Vs_D_Separator)
            .addContainerGap())
        .addGroup(E_I_Vs_D_PanelLayout.createSequentialGroup()
            .addGap(275, 275, 275)
            .addComponent(E_I_Vs_D_OkBt, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(80, 80, 80)
            .addComponent(E_I_Vs_D_CancelBt, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, E_I_Vs_D_PanelLayout.createSequentialGroup()
            .addContainerGap(156, Short.MAX_VALUE)
            .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, E_I_Vs_D_PanelLayout.createSequentialGroup()
                    .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(E_I_Vs_D_PanelLayout.createSequentialGroup()
                            .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(E_I_Vs_D_VStartDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(E_I_Vs_D_VEndDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(25, 25, 25))
                        .addGroup(E_I_Vs_D_PanelLayout.createSequentialGroup()
                            .addComponent(E_I_Vs_D_CheckBox, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(84, 84, 84)))
                    .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, E_I_Vs_D_PanelLayout.createSequentialGroup()
                            .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(E_I_Vs_D_NoOfDays_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(E_I_Vs_D_VType_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(15, 15, 15)
                            .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(E_I_Vs_D_NoOfDays_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(E_I_Vs_D_VType_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, 87, Short.MAX_VALUE)))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, E_I_Vs_D_PanelLayout.createSequentialGroup()
                            .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(E_I_Vs_D_VEndDate_Field)
                                .addComponent(E_I_Vs_D_VStartDate_Field))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(E_I_Vs_D_VEndDate_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, 92, Short.MAX_VALUE)
                                .addComponent(E_I_Vs_D_VStartDate_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, E_I_Vs_D_PanelLayout.createSequentialGroup()
                    .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(E_I_Vs_D_empName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(E_I_Vs_D_empNo_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(22, 22, 22)
                    .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(E_I_Vs_D_empName_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, 80, Short.MAX_VALUE)
                        .addComponent(E_I_Vs_D_empNo_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGap(190, 190, 190))
    );
    E_I_Vs_D_PanelLayout.setVerticalGroup(
        E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(E_I_Vs_D_PanelLayout.createSequentialGroup()
            .addContainerGap(38, Short.MAX_VALUE)
            .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(E_I_Vs_D_empNo_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(E_I_Vs_D_empNo_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(30, 30, 30)
            .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(E_I_Vs_D_empName_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(E_I_Vs_D_empName_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(30, 30, 30)
            .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(E_I_Vs_D_VStartDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(E_I_Vs_D_VStartDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(E_I_Vs_D_VStartDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGap(30, 30, 30)
            .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                .addComponent(E_I_Vs_D_VEndDate_Bt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(E_I_Vs_D_VEndDate_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(E_I_Vs_D_VEndDate_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGap(30, 30, 30)
            .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(E_I_Vs_D_VType_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(E_I_Vs_D_VType_Box, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
            .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(E_I_Vs_D_NoOfDays_Field, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(E_I_Vs_D_NoOfDays_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(E_I_Vs_D_CheckBox))
            .addGap(40, 40, 40)
            .addComponent(E_I_Vs_D_Separator, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGap(18, 18, 18)
            .addGroup(E_I_Vs_D_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(E_I_Vs_D_OkBt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(E_I_Vs_D_CancelBt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGap(21, 21, 21))
    );

    E_I_Vs_D_VType_Box.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
    E_I_Vs_D_CheckBox.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

    javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
    getContentPane().setLayout(layout);
    layout.setHorizontalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(E_I_Vs_D_Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
    );
    layout.setVerticalGroup(
        layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
        .addGroup(layout.createSequentialGroup()
            .addContainerGap()
            .addComponent(E_I_Vs_D_Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addContainerGap())
    );

    pack();
    }// </editor-fold>//GEN-END:initComponents

    private void E_I_Vs_D_OkBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_E_I_Vs_D_OkBtActionPerformed
        if(E_I_Vs_D_VEndDate_Field.getText().equals(""))
        {
            new Show_Message_Dialog(this," ÌÃ»  ÕœÌœ  «—ÌŒ ‰Â«Ì… «·√Ã«“… ").setVisible(true);
        }
        else
        {
            E_I_Vs_D_Ok = true;
            dispose();
        }
        
    }//GEN-LAST:event_E_I_Vs_D_OkBtActionPerformed

    private void E_I_Vs_D_CancelBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_E_I_Vs_D_CancelBtActionPerformed
        // TODO add your handling code here:
        dispose();
    }//GEN-LAST:event_E_I_Vs_D_CancelBtActionPerformed

    private void E_I_Vs_D_VStartDate_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_E_I_Vs_D_VStartDate_BtActionPerformed
        E_I_Vs_D_CheckBox.setSelected(false);
        E_I_Vs_D_VStartDate_Field.setText(new DatePickerDialog(this).setPickedDate());
        if(!E_I_Vs_D_VEndDate_Field.getText().equals(""))
        {
            if (daysBetween(E_I_Vs_D_VStartDate_Field.getText() , E_I_Vs_D_VEndDate_Field.getText()) >= 1)
            {
                E_I_Vs_D_NoOfDays_Field.setText(daysBetween(E_I_Vs_D_VStartDate_Field.getText() , E_I_Vs_D_VEndDate_Field.getText())+"");
            }
            else
            {
                new Show_Message_Dialog(this," «—ÌŒ »œ«Ì… «·√Ã«“… ÌÃ» √‰ ÌﬂÊ‰ √ﬂ»— „‰ √Ê Ì”«ÊÌ  «—ÌŒ ‰Â«Ì… «·√Ã«“…").setVisible(true);
                E_I_Vs_D_VStartDate_Field.setText("");
                E_I_Vs_D_NoOfDays_Field.setText("");
            }
        }
    }//GEN-LAST:event_E_I_Vs_D_VStartDate_BtActionPerformed

    private void E_I_Vs_D_VEndDate_BtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_E_I_Vs_D_VEndDate_BtActionPerformed
        E_I_Vs_D_CheckBox.setSelected(false);
        E_I_Vs_D_VEndDate_Field.setText(new DatePickerDialog(this).setPickedDate());
        if(!E_I_Vs_D_VStartDate_Field.getText().equals(""))
        {
            if (daysBetween(E_I_Vs_D_VStartDate_Field.getText() , E_I_Vs_D_VEndDate_Field.getText()) < 1)
            {
                new Show_Message_Dialog(this," «—ÌŒ »œ«Ì… «·√Ã«“… ÌÃ» √‰ ÌﬂÊ‰ √ﬂ»— „‰ √Ê Ì”«ÊÌ  «—ÌŒ ‰Â«Ì… «·√Ã«“…").setVisible(true);
                E_I_Vs_D_VEndDate_Field.setText("");
                E_I_Vs_D_NoOfDays_Field.setText("");
            }
            else 
            {
                E_I_Vs_D_NoOfDays_Field.setText(daysBetween(E_I_Vs_D_VStartDate_Field.getText() , E_I_Vs_D_VEndDate_Field.getText())+"");
                
            }
        }
    }//GEN-LAST:event_E_I_Vs_D_VEndDate_BtActionPerformed

    private void E_I_Vs_D_VType_BoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_E_I_Vs_D_VType_BoxActionPerformed
        
        
            if(E_I_Vs_D_VType_Box.getSelectedIndex()==0)
            {
                E_I_Vs_D_CheckBox.setEnabled(true);
                E_I_Vs_D_CheckBox.setSelected(false);
                if(!E_I_Vs_D_VStartDate_Field.getText().equals("")&!E_I_Vs_D_VEndDate_Field.getText().equals(""))
                E_I_Vs_D_NoOfDays_Field.setText(daysBetween(E_I_Vs_D_VStartDate_Field.getText() , E_I_Vs_D_VEndDate_Field.getText())+"");
                else E_I_Vs_D_NoOfDays_Field.setText("");
            }
            else
            {
                E_I_Vs_D_CheckBox.setEnabled(false);
                E_I_Vs_D_CheckBox.setSelected(false);
                if(!E_I_Vs_D_VStartDate_Field.getText().equals("")&!E_I_Vs_D_VEndDate_Field.getText().equals(""))
                E_I_Vs_D_NoOfDays_Field.setText(daysBetween(E_I_Vs_D_VStartDate_Field.getText() , E_I_Vs_D_VEndDate_Field.getText())+"");
                else E_I_Vs_D_NoOfDays_Field.setText("");
                
            }
    }//GEN-LAST:event_E_I_Vs_D_VType_BoxActionPerformed

    private void E_I_Vs_D_CheckBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_E_I_Vs_D_CheckBoxActionPerformed
        if(!E_I_Vs_D_VStartDate_Field.getText().equals("")&!E_I_Vs_D_VEndDate_Field.getText().equals(""))
        {       
            if (E_I_Vs_D_CheckBox.isSelected()) 
            {
                if(!E_I_Vs_D_VStartDate_Field.getText().equals(E_I_Vs_D_VEndDate_Field.getText()))
                {
                    new Show_Message_Dialog(this," ”Ì „  ⁄œÌ·  «—ÌŒ «·‰Â«Ì… Õ Ì ÌﬂÊ‰ ‰›”  «—ÌŒ «·»œ«Ì… ").setVisible(true);
                    E_I_Vs_D_VEndDate_Field.setText(E_I_Vs_D_VStartDate_Field.getText());
                }
                E_I_Vs_D_NoOfDays_Field.setText("0.5");
            } 
            else
            {
                E_I_Vs_D_NoOfDays_Field.setText(daysBetween(E_I_Vs_D_VStartDate_Field.getText() , E_I_Vs_D_VEndDate_Field.getText())+"");
            }
        }
        else if(E_I_Vs_D_VStartDate_Field.getText().equals("")||E_I_Vs_D_VEndDate_Field.getText().equals(""))
        {
            if(!E_I_Vs_D_VStartDate_Field.getText().equals(""))
                E_I_Vs_D_VEndDate_Field.setText(E_I_Vs_D_VStartDate_Field.getText());
            else if(!E_I_Vs_D_VEndDate_Field.getText().equals(""))
                E_I_Vs_D_VStartDate_Field.setText(E_I_Vs_D_VEndDate_Field.getText());
            E_I_Vs_D_NoOfDays_Field.setText("0.5");
        }
        else
        {}
    }//GEN-LAST:event_E_I_Vs_D_CheckBoxActionPerformed

    public String[] getEditing_Vs_Data()
    {
        String [] returned_Editing_Vs_Data = new String [6];
        if(E_I_Vs_D_Ok)
        {
            returned_Editing_Vs_Data[0] = E_I_Vs_D_empNo_Field.getText();
            returned_Editing_Vs_Data[1] = E_I_Vs_D_empName_Field.getText();
            returned_Editing_Vs_Data[2] = E_I_Vs_D_VStartDate_Field.getText();
            returned_Editing_Vs_Data[3] = E_I_Vs_D_VEndDate_Field.getText();
            returned_Editing_Vs_Data[4] = E_I_Vs_D_VType_Box.getSelectedItem().toString();
            returned_Editing_Vs_Data[5] = Double.parseDouble(E_I_Vs_D_NoOfDays_Field.getText())+"";
        }
        
        return returned_Editing_Vs_Data;
    }
    public double daysBetween(String d1, String d2)
    {
	Calendar SV_cal1 = new GregorianCalendar();
	Calendar SV_cal2 = new GregorianCalendar(); 
        Date SV_date1 = new Date();
        Date SV_date2 = new Date();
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
    
    private boolean E_I_Vs_D_Ok = false;
    private String [] E_Q_D_DataToEdit;
    private Show_Message_Dialog show_Message_Dialog;
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton E_I_Vs_D_CancelBt;
    private javax.swing.JCheckBox E_I_Vs_D_CheckBox;
    private javax.swing.JTextField E_I_Vs_D_NoOfDays_Field;
    private javax.swing.JLabel E_I_Vs_D_NoOfDays_Lbl;
    private javax.swing.JButton E_I_Vs_D_OkBt;
    private javax.swing.JPanel E_I_Vs_D_Panel;
    private javax.swing.JSeparator E_I_Vs_D_Separator;
    private javax.swing.JButton E_I_Vs_D_VEndDate_Bt;
    private javax.swing.JTextField E_I_Vs_D_VEndDate_Field;
    private javax.swing.JLabel E_I_Vs_D_VEndDate_Lbl;
    private javax.swing.JButton E_I_Vs_D_VStartDate_Bt;
    private javax.swing.JTextField E_I_Vs_D_VStartDate_Field;
    private javax.swing.JLabel E_I_Vs_D_VStartDate_Lbl;
    private javax.swing.JComboBox E_I_Vs_D_VType_Box;
    private javax.swing.JLabel E_I_Vs_D_VType_Lbl;
    private javax.swing.JTextField E_I_Vs_D_empName_Field;
    private javax.swing.JLabel E_I_Vs_D_empName_Lbl;
    private javax.swing.JTextField E_I_Vs_D_empNo_Field;
    private javax.swing.JLabel E_I_Vs_D_empNo_Lbl;
    // End of variables declaration//GEN-END:variables
}
