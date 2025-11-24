/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Vacations_Package;

import java.awt.Component;


/**
 *
 * @author Mos3b
 */
public class Show_Message_Dialog extends javax.swing.JDialog 
{
    public Show_Message_Dialog(Component parent ,String Message) 
    { 
        initComponents();
        MyMessage = "";
        MyMessage = Message;
        Show_Message_Lbl.setText(MyMessage);
        
        
        
        //imageIconLcation = image;
        
        //Show_Image_Label.setIcon(new javax.swing.ImageIcon(getClass().getResource(imageIconLcation)));
        
        //setLocation(200,200);//RelativeTo(parent);
        //setModal(true); 
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Show_Message_Dialoge_Panel = new javax.swing.JPanel();
        Show_Message_Lbl = new javax.swing.JLabel();
        Show_Message_Dialoge_Separator = new javax.swing.JSeparator();
        Show_Message_Dialoge_OkBt = new javax.swing.JButton();
        Show_Image_Label = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Error Messsage Dialog");
        setLocation(new java.awt.Point(200, 200));
        setModal(true);

        Show_Message_Lbl.setFont(new java.awt.Font("SansSerif", 1, 16)); // NOI18N
        Show_Message_Lbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        //String selected_image = "/Vacations_Package/"+imageIconLcation;
        /*
        Show_Message_Lbl.setIcon(new javax.swing.ImageIcon(getClass().getResource()));
        */
        Show_Message_Lbl.setText(" ");

        Show_Message_Dialoge_OkBt.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        Show_Message_Dialoge_OkBt.setText("OK");
        Show_Message_Dialoge_OkBt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Show_Message_Dialoge_OkBtActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout Show_Message_Dialoge_PanelLayout = new javax.swing.GroupLayout(Show_Message_Dialoge_Panel);
        Show_Message_Dialoge_Panel.setLayout(Show_Message_Dialoge_PanelLayout);
        Show_Message_Dialoge_PanelLayout.setHorizontalGroup(
            Show_Message_Dialoge_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Show_Message_Dialoge_PanelLayout.createSequentialGroup()
                .addGroup(Show_Message_Dialoge_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(Show_Message_Dialoge_PanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(Show_Message_Dialoge_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(Show_Message_Dialoge_Separator)
                            .addComponent(Show_Image_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(Show_Message_Lbl, javax.swing.GroupLayout.DEFAULT_SIZE, 535, Short.MAX_VALUE)))
                    .addGroup(Show_Message_Dialoge_PanelLayout.createSequentialGroup()
                        .addGap(224, 224, 224)
                        .addComponent(Show_Message_Dialoge_OkBt, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        Show_Message_Dialoge_PanelLayout.setVerticalGroup(
            Show_Message_Dialoge_PanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(Show_Message_Dialoge_PanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Show_Message_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Show_Image_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Show_Message_Dialoge_Separator, javax.swing.GroupLayout.PREFERRED_SIZE, 2, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Show_Message_Dialoge_OkBt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Show_Message_Dialoge_Panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Show_Message_Dialoge_Panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Show_Message_Dialoge_OkBtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Show_Message_Dialoge_OkBtActionPerformed
        dispose();
    }//GEN-LAST:event_Show_Message_Dialoge_OkBtActionPerformed
    private String imageIconLcation;
    private String MyMessage;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Show_Image_Label;
    private javax.swing.JButton Show_Message_Dialoge_OkBt;
    private javax.swing.JPanel Show_Message_Dialoge_Panel;
    private javax.swing.JSeparator Show_Message_Dialoge_Separator;
    private javax.swing.JLabel Show_Message_Lbl;
    // End of variables declaration//GEN-END:variables
}
