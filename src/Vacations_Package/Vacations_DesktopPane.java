/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Vacations_Package;
import java.awt.*;
import java.awt.Image;
import java.awt.Graphics;
import java.beans.PropertyVetoException;
import javax.swing.ImageIcon;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;

/**
 *
 * @author Mos3b
 */
public class Vacations_DesktopPane extends javax.swing.JFrame {

    /**
     * Creates new form Vacations_DesktopPane
     */
    public Vacations_DesktopPane() 
    {
        
        Toolkit kit = Toolkit.getDefaultToolkit();
        screenSize = kit.getScreenSize();
        Login_Dialog login_dialog = new Login_Dialog(this);
        
        loggedinUserName = login_dialog.getUserName();
        if(login_dialog.IsLoginSucceded())
        {
            initComponents();
            
            setSize(screenSize.width,screenSize.height-50);
        }
        else
            System.exit(0);
    }

   @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jdpDesktop = new javax.swing.JDesktopPane(){

            ImageIcon icon = new ImageIcon(getClass().getResource("/Vacations_Package/We-Logo.png"));
            Image image = icon.getImage();
            //Image img1 = image.getScaledInstance(1400, 690, Image.SCALE_SMOOTH);
            public void paintComponent(Graphics g)
            {
                g.drawImage(image,0,0,getWidth(),getHeight(),this);
            }
        };
        menuBar = new javax.swing.JMenuBar();
        usersMenu = new javax.swing.JMenu();
        NewUserItem = new javax.swing.JMenuItem();
        ChangePasswordItem = new javax.swing.JMenuItem();
        dataMenu = new javax.swing.JMenu();
        newDataMenu = new javax.swing.JMenu();
        newEmployeeItem = new javax.swing.JMenuItem();
        newSectorItem = new javax.swing.JMenuItem();
        newGMItem = new javax.swing.JMenuItem();
        newManagmentItem = new javax.swing.JMenuItem();
        newDepetItem = new javax.swing.JMenuItem();
        editDataMenu = new javax.swing.JMenu();
        editEmployeeItem = new javax.swing.JMenuItem();
        editSectorItem = new javax.swing.JMenuItem();
        editGMItem = new javax.swing.JMenuItem();
        editManagmentItem = new javax.swing.JMenuItem();
        editDepetItem = new javax.swing.JMenuItem();
        queryDataItem = new javax.swing.JMenuItem();
        vacationsMenu = new javax.swing.JMenu();
        savingVacationsItem = new javax.swing.JMenuItem();
        saving_Import_VacationsItem = new javax.swing.JMenuItem();
        queryVacationsItem = new javax.swing.JMenuItem();
        queryAllVacationsItem = new javax.swing.JMenuItem();
        queryAllVacationsDetailedItem = new javax.swing.JMenuItem();
        ResetVsReport_Item = new javax.swing.JMenuItem();
        monthlyReportItem = new javax.swing.JMenuItem();
        editVacationsBalanceItem = new javax.swing.JMenuItem();
        exitMenu = new javax.swing.JMenu();
        exitItem = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Vacation Desktop Program");
        setName("MenuFrame"); // NOI18N

        jdpDesktop.setToolTipText("Vacations Desktop");

        javax.swing.GroupLayout jdpDesktopLayout = new javax.swing.GroupLayout(jdpDesktop);
        jdpDesktop.setLayout(jdpDesktopLayout);
        jdpDesktopLayout.setHorizontalGroup(
            jdpDesktopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1180, Short.MAX_VALUE)
        );
        jdpDesktopLayout.setVerticalGroup(
            jdpDesktopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 698, Short.MAX_VALUE)
        );

        menuBar.setBackground(new java.awt.Color(204, 204, 204));
        menuBar.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        menuBar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        menuBar.setPreferredSize(new java.awt.Dimension(125, 30));

        usersMenu.setText("«·„” Œœ„Ì‰ ");
        usersMenu.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        usersMenu.setMargin(new java.awt.Insets(0, 5, 0, 5));
        usersMenu.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        NewUserItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        NewUserItem.setText("„” Œœ„ ÃœÌœ");
        NewUserItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        NewUserItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NewUserItemActionPerformed(evt);
            }
        });
        usersMenu.add(NewUserItem);

        ChangePasswordItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        ChangePasswordItem.setText(" €ÌÌ— ﬂ·„… «·„—Ê—");
        ChangePasswordItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        ChangePasswordItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChangePasswordItemActionPerformed(evt);
            }
        });
        usersMenu.add(ChangePasswordItem);

        menuBar.add(usersMenu);

        dataMenu.setText("«·»Ì«‰« ");
        dataMenu.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        dataMenu.setMargin(new java.awt.Insets(0, 5, 0, 5));
        dataMenu.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        newDataMenu.setText(" ”ÃÌ· ÃœÌœ");
        newDataMenu.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N

        newEmployeeItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        newEmployeeItem.setText("⁄«„· ÃœÌœ");
        newEmployeeItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        newEmployeeItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newEmployeeItemActionPerformed(evt);
            }
        });
        newDataMenu.add(newEmployeeItem);

        newSectorItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        newSectorItem.setText("ﬁÿ«⁄ ÃœÌœ");
        newSectorItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        newSectorItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newSectorItemActionPerformed(evt);
            }
        });
        newDataMenu.add(newSectorItem);

        newGMItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        newGMItem.setText("≈œ«—… ⁄«„… ÃœÌœ…");
        newGMItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        newGMItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newGMItemActionPerformed(evt);
            }
        });
        newDataMenu.add(newGMItem);

        newManagmentItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        newManagmentItem.setText("≈œ«—… ÃœÌœ…");
        newManagmentItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        newManagmentItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newManagmentItemActionPerformed(evt);
            }
        });
        newDataMenu.add(newManagmentItem);

        newDepetItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        newDepetItem.setText("ﬁ”„ ÃœÌœ");
        newDepetItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        newDepetItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                newDepetItemActionPerformed(evt);
            }
        });
        newDataMenu.add(newDepetItem);

        newDataMenu.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        dataMenu.add(newDataMenu);

        editDataMenu.setText(" ⁄œÌ· »Ì«‰« ");
        editDataMenu.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N

        editEmployeeItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        editEmployeeItem.setText("»Ì«‰«  ⁄«„·");
        newEmployeeItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        editEmployeeItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editEmployeeItemActionPerformed(evt);
            }
        });
        editDataMenu.add(editEmployeeItem);

        editSectorItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        editSectorItem.setText("»Ì«‰«  ﬁÿ«⁄");
        newSectorItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        editSectorItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editSectorItemActionPerformed(evt);
            }
        });
        editDataMenu.add(editSectorItem);

        editGMItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        editGMItem.setText("»Ì«‰«  ≈œ«—… ⁄«„…");
        newGMItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        editGMItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editGMItemActionPerformed(evt);
            }
        });
        editDataMenu.add(editGMItem);

        editManagmentItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        editManagmentItem.setText("»Ì«‰«  ≈œ«—…");
        newManagmentItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        editManagmentItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editManagmentItemActionPerformed(evt);
            }
        });
        editDataMenu.add(editManagmentItem);

        editDepetItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        editDepetItem.setText("»Ì«‰«  ﬁ”„");
        newDepetItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        editDepetItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editDepetItemActionPerformed(evt);
            }
        });
        editDataMenu.add(editDepetItem);

        editDataMenu.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        dataMenu.add(editDataMenu);

        queryDataItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        queryDataItem.setLabel("≈” ⁄·«„ ⁄‰ »Ì«‰« ");
        queryDataItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        queryDataItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                queryDataItemActionPerformed(evt);
            }
        });
        dataMenu.add(queryDataItem);

        menuBar.add(dataMenu);

        vacationsMenu.setText("«·√Ã«“« ");
        vacationsMenu.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        vacationsMenu.setMargin(new java.awt.Insets(0, 5, 0, 5));
        vacationsMenu.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        savingVacationsItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        savingVacationsItem.setText(" ”ÃÌ· √Ã«“« ");
        savingVacationsItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        savingVacationsItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                savingVacationsItemActionPerformed(evt);
            }
        });
        vacationsMenu.add(savingVacationsItem);

        saving_Import_VacationsItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        saving_Import_VacationsItem.setText(" ”ÃÌ· √Ã«“«  „Ã„⁄");
        saving_Import_VacationsItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        saving_Import_VacationsItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saving_Import_VacationsItemActionPerformed(evt);
            }
        });
        vacationsMenu.add(saving_Import_VacationsItem);

        queryVacationsItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        queryVacationsItem.setText("≈” ⁄·«„ ⁄‰ √Ã«“« ");
        queryVacationsItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        queryVacationsItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                queryVacationsItemActionPerformed(evt);
            }
        });
        vacationsMenu.add(queryVacationsItem);

        queryAllVacationsItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        queryAllVacationsItem.setText("√Ã«“«  „Ã„⁄");
        queryAllVacationsItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        queryAllVacationsItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                queryAllVacationsItemActionPerformed(evt);
            }
        });
        vacationsMenu.add(queryAllVacationsItem);

        queryAllVacationsDetailedItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        queryAllVacationsDetailedItem.setText("√Ã«“«  „›’·");
        queryAllVacationsDetailedItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        queryAllVacationsDetailedItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                queryAllVacationsDetailedItemActionPerformed(evt);
            }
        });
        vacationsMenu.add(queryAllVacationsDetailedItem);

        ResetVsReport_Item.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        ResetVsReport_Item.setText(" ﬁ—Ì— «·„ »ﬁÌ");
        ResetVsReport_Item.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        ResetVsReport_Item.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ResetVsReport_ItemActionPerformed(evt);
            }
        });
        vacationsMenu.add(ResetVsReport_Item);

        monthlyReportItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        monthlyReportItem.setText("«· ﬁ—Ì— «·‘Â—Ì");
        monthlyReportItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        monthlyReportItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                monthlyReportItemActionPerformed(evt);
            }
        });
        vacationsMenu.add(monthlyReportItem);

        editVacationsBalanceItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        editVacationsBalanceItem.setText(" ⁄œÌ· √—’œ… «·√Ã«“« ");
        editVacationsBalanceItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        vacationsMenu.add(editVacationsBalanceItem);

        menuBar.add(vacationsMenu);

        exitMenu.setText("≈€‹·«ﬁ");
        exitMenu.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        exitMenu.setMargin(new java.awt.Insets(0, 5, 0, 5));
        exitMenu.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        exitItem.setFont(new java.awt.Font("SansSerif", 0, 24)); // NOI18N
        exitItem.setText("≈€‹·«ﬁ");
        exitItem.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        exitItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitItemActionPerformed(evt);
            }
        });
        exitMenu.add(exitItem);

        menuBar.add(exitMenu);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jdpDesktop)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jdpDesktop)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void exitItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitItemActionPerformed

        System.exit(0);// TODO add your handling code here:
    }//GEN-LAST:event_exitItemActionPerformed

    private void newEmployeeItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newEmployeeItemActionPerformed

        if(!NEmpD_IsOpened)
	{
            NEmpD_frame = new NEmpD_Frame_Internal();
            jdpDesktop.add(NEmpD_frame);
            NEmpD_frame.setVisible(true);
            NEmpD_IsOpened = true;
            
            NEmpD_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    NEmpD_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                NEmpD_frame.setSelected(true);
                if (NEmpD_frame.isIcon()) 
                {
                    NEmpD_frame.setIcon(false);
                }
                NEmpD_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            NEmpD_frame.requestFocus();
            NEmpD_frame.toFront(); 
	}
    }//GEN-LAST:event_newEmployeeItemActionPerformed

    private void newSectorItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newSectorItemActionPerformed

        if(!NSIF_IsOpened)
	{
            NSIF_frame = new NewSectorInternalFrame();
            jdpDesktop.add(NSIF_frame);
            NSIF_frame.setVisible(true);
            NSIF_IsOpened = true;
            
            NSIF_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    NSIF_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                NSIF_frame.setSelected(true);
                if (NSIF_frame.isIcon()) 
                {
                    NSIF_frame.setIcon(false);
                }
                NSIF_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            NSIF_frame.requestFocus();
            NSIF_frame.toFront(); 
	}
    }//GEN-LAST:event_newSectorItemActionPerformed

    private void newGMItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newGMItemActionPerformed

        if(!NGMIF_IsOpened)
	{
            NGMIF_frame = new NewGMInternalFrame();
            jdpDesktop.add(NGMIF_frame);
            NGMIF_frame.setVisible(true);
            NGMIF_IsOpened = true;
            
            NGMIF_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    NGMIF_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                NGMIF_frame.setSelected(true);
                if (NGMIF_frame.isIcon()) 
                {
                    NGMIF_frame.setIcon(false);
                }
                NGMIF_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            NGMIF_frame.requestFocus();
            NGMIF_frame.toFront(); 
	}
    }//GEN-LAST:event_newGMItemActionPerformed

    private void newManagmentItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newManagmentItemActionPerformed
        
        if(!NMIF_IsOpened)
	{
            NMIF_frame = new NewMInternalFrame();
            jdpDesktop.add(NMIF_frame);
            NMIF_frame.setVisible(true);
            NMIF_IsOpened = true;
            
            NMIF_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    NMIF_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                NMIF_frame.setSelected(true);
                if (NMIF_frame.isIcon()) 
                {
                    NMIF_frame.setIcon(false);
                }
                NMIF_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            NMIF_frame.requestFocus();
            NMIF_frame.toFront(); 
	}
    }//GEN-LAST:event_newManagmentItemActionPerformed

    private void newDepetItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_newDepetItemActionPerformed

        if(!NDeptIF_IsOpened)
	{
            NDeptIF_frame = new NewDeptInternalFrame();
            jdpDesktop.add(NDeptIF_frame);
            NDeptIF_frame.setVisible(true);
            NDeptIF_IsOpened = true;
            
            NDeptIF_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    NDeptIF_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                NDeptIF_frame.setSelected(true);
                if (NDeptIF_frame.isIcon()) 
                {
                    NDeptIF_frame.setIcon(false);
                }
                NDeptIF_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            NDeptIF_frame.requestFocus();
            NDeptIF_frame.toFront(); 
	}
    }//GEN-LAST:event_newDepetItemActionPerformed

    private void editEmployeeItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editEmployeeItemActionPerformed

        if(!EEmpDIF_IsOpened)
	{
            EEmpDIF_frame = new EEmpD_Frame_Internal();
            jdpDesktop.add(EEmpDIF_frame);
            EEmpDIF_frame.setVisible(true);
            EEmpDIF_IsOpened = true;
            
            EEmpDIF_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    EEmpDIF_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                EEmpDIF_frame.setSelected(true);
                if (EEmpDIF_frame.isIcon()) 
                {
                    EEmpDIF_frame.setIcon(false);
                }
                EEmpDIF_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            EEmpDIF_frame.requestFocus();
            EEmpDIF_frame.toFront(); 
	}
    }//GEN-LAST:event_editEmployeeItemActionPerformed

    private void editSectorItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editSectorItemActionPerformed

        if(!ESIF_IsOpened)
	{
            ESIF_frame = new EditSectorInternalFrame();
            jdpDesktop.add(ESIF_frame);
            ESIF_frame.setVisible(true);
            ESIF_IsOpened = true;
            
            ESIF_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    ESIF_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                ESIF_frame.setSelected(true);
                if (ESIF_frame.isIcon()) 
                {
                    ESIF_frame.setIcon(false);
                }
                ESIF_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            ESIF_frame.requestFocus();
            ESIF_frame.toFront(); 
	}
    }//GEN-LAST:event_editSectorItemActionPerformed

    private void editGMItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editGMItemActionPerformed

        if(!EGMIF_IsOpened)
	{
            EGMIF_frame = new EditGMInternalFrame();
            jdpDesktop.add(EGMIF_frame);
            EGMIF_frame.setVisible(true);
            EGMIF_IsOpened = true;
            
            EGMIF_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    EGMIF_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                EGMIF_frame.setSelected(true);
                if (EGMIF_frame.isIcon()) 
                {
                    EGMIF_frame.setIcon(false);
                }
                EGMIF_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            EGMIF_frame.requestFocus();
            EGMIF_frame.toFront(); 
	}
    }//GEN-LAST:event_editGMItemActionPerformed

    private void editManagmentItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editManagmentItemActionPerformed

        if(!EMIF_IsOpened)
	{
            EMIF_frame = new EditMInternalFrame();
            jdpDesktop.add(EMIF_frame);
            EMIF_frame.setVisible(true);
            EMIF_IsOpened = true;
            
            EMIF_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    EMIF_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                EMIF_frame.setSelected(true);
                if (EMIF_frame.isIcon()) 
                {
                    EMIF_frame.setIcon(false);
                }
                EMIF_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            EMIF_frame.requestFocus();
            EMIF_frame.toFront(); 
	}
    }//GEN-LAST:event_editManagmentItemActionPerformed

    private void editDepetItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editDepetItemActionPerformed

        
        if(!EDIF_IsOpened)
	{
            EDIF_frame = new EditDeptInternalFrame();
            jdpDesktop.add(EDIF_frame);
            EDIF_frame.setVisible(true);
            EDIF_IsOpened = true;
            
            EDIF_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    EDIF_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                EDIF_frame.setSelected(true);
                if (EDIF_frame.isIcon()) 
                {
                    EDIF_frame.setIcon(false);
                }
                EDIF_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            EDIF_frame.requestFocus();
            EDIF_frame.toFront(); 
	}
    }//GEN-LAST:event_editDepetItemActionPerformed

    private void queryDataItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_queryDataItemActionPerformed

        if(!QEmpD_IsOpened)
	{
            QEmpD_frame = new QEmpD_InternalFrame();
            jdpDesktop.add(QEmpD_frame);
            QEmpD_frame.setVisible(true);
            QEmpD_IsOpened = true;
            
            QEmpD_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    QEmpD_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                QEmpD_frame.setSelected(true);
                if (QEmpD_frame.isIcon()) 
                {
                    QEmpD_frame.setIcon(false);
                }
                QEmpD_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            QEmpD_frame.requestFocus();
            QEmpD_frame.toFront(); 
	}
    }//GEN-LAST:event_queryDataItemActionPerformed

    private void savingVacationsItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_savingVacationsItemActionPerformed

        if(!SV_IsOpened)
	{
            SV_frame = new SV_InternalFrame();
            jdpDesktop.add(SV_frame);
            SV_frame.setVisible(true);
            SV_IsOpened = true;
            
            SV_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    SV_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                SV_frame.setSelected(true);
                if (SV_frame.isIcon()) 
                {
                    SV_frame.setIcon(false);
                }
                SV_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            SV_frame.requestFocus();
            SV_frame.toFront(); 
	}
    }//GEN-LAST:event_savingVacationsItemActionPerformed

    private void queryVacationsItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_queryVacationsItemActionPerformed

        
        
        
        if(!QV_IsOpened)
	{
            QV_frame = new QV_InternalFrame();
            jdpDesktop.add(QV_frame);
            QV_frame.setVisible(true);
            QV_IsOpened = true;
            
            QV_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    QV_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                QV_frame.setSelected(true);
                if (QV_frame.isIcon()) 
                {
                    QV_frame.setIcon(false);
                }
                QV_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            QV_frame.requestFocus();
            QV_frame.toFront(); 
	}
    }//GEN-LAST:event_queryVacationsItemActionPerformed

    private void queryAllVacationsItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_queryAllVacationsItemActionPerformed

        if(!QAV_IsOpened)
	{
            QAV_frame = new QAllVs_InternalFrame();
            jdpDesktop.add(QAV_frame);
            QAV_frame.setVisible(true);
            QAV_IsOpened = true;
            
            QAV_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    QAV_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                QAV_frame.setSelected(true);
                if (QAV_frame.isIcon()) 
                {
                    QAV_frame.setIcon(false);
                }
                QAV_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            QAV_frame.requestFocus();
            QAV_frame.toFront(); 
	}
    }//GEN-LAST:event_queryAllVacationsItemActionPerformed

    private void queryAllVacationsDetailedItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_queryAllVacationsDetailedItemActionPerformed
    
        if(!QAVsWDet_IsOpened)
	{
            QAVsWDet_frame = new QAVsWDet_InternalFrame();
            jdpDesktop.add(QAVsWDet_frame);
            QAVsWDet_frame.setVisible(true);
            QAVsWDet_IsOpened = true;
            
            QAVsWDet_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    QAVsWDet_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                QAVsWDet_frame.setSelected(true);
                if (QAVsWDet_frame.isIcon()) 
                {
                    QAVsWDet_frame.setIcon(false);
                }
                QAVsWDet_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            QAVsWDet_frame.requestFocus();
            QAVsWDet_frame.toFront(); 
	}
    }//GEN-LAST:event_queryAllVacationsDetailedItemActionPerformed

    private void monthlyReportItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_monthlyReportItemActionPerformed

        if(!MonthRep_IsOpened)
	{
            MonthRep_frame = new MonthlyReport_InternalFrame();
            jdpDesktop.add(MonthRep_frame);
            MonthRep_frame.setVisible(true);
            MonthRep_IsOpened = true;
            
            MonthRep_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    MonthRep_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                MonthRep_frame.setSelected(true);
                if (MonthRep_frame.isIcon()) 
                {
                    MonthRep_frame.setIcon(false);
                }
                MonthRep_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            MonthRep_frame.requestFocus();
            MonthRep_frame.toFront(); 
	}
    }//GEN-LAST:event_monthlyReportItemActionPerformed

    private void ResetVsReport_ItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ResetVsReport_ItemActionPerformed
 
        if(!ResetVsReport_IsOpened)
	{
            ResetVsReport_frame = new ResetVsReport_InternalFrame();
            jdpDesktop.add(ResetVsReport_frame);
            ResetVsReport_frame.setVisible(true);
            ResetVsReport_IsOpened = true;
            
            ResetVsReport_frame.addInternalFrameListener(new InternalFrameAdapter()
            {
                @Override
                public void internalFrameClosing(InternalFrameEvent e) 
                {
                    ResetVsReport_IsOpened = false;
                }
            });
        }
	else
	{
            try 
            {
                ResetVsReport_frame.setSelected(true);
                if (ResetVsReport_frame.isIcon()) 
                {
                    ResetVsReport_frame.setIcon(false);
                }
                ResetVsReport_frame.setSelected(true);
            }
            catch (PropertyVetoException ex) 
            {
            }
            ResetVsReport_frame.requestFocus();
            ResetVsReport_frame.toFront(); 
	}
    }//GEN-LAST:event_ResetVsReport_ItemActionPerformed

    private void NewUserItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NewUserItemActionPerformed

        NewUser_Dialog newUser_dialog = new NewUser_Dialog(this);
    }//GEN-LAST:event_NewUserItemActionPerformed

    private void ChangePasswordItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChangePasswordItemActionPerformed

        ChangePassword_Dialog  CPD_changePassword = new ChangePassword_Dialog(this,loggedinUserName);
    }//GEN-LAST:event_ChangePasswordItemActionPerformed

    private void saving_Import_VacationsItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saving_Import_VacationsItemActionPerformed
        S_Import_Vs_Frame S_Import_Vs_frame = new S_Import_Vs_Frame();
        S_Import_Vs_frame.setVisible(true);

    }//GEN-LAST:event_saving_Import_VacationsItemActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Vacations_DesktopPane.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Vacations_DesktopPane().setVisible(true);
            }
        });
    }
	
    private boolean NEmpD_IsOpened = false , EEmpDIF_IsOpened = false ,NDeptIF_IsOpened = false, NSIF_IsOpened = false ,
                    NGMIF_IsOpened = false ,NMIF_IsOpened = false,QEmpD_IsOpened = false,EDIF_IsOpened = false,
                    ESIF_IsOpened = false ,EGMIF_IsOpened = false,EMIF_IsOpened = false,QAVsWDet_IsOpened = false,
                    QAV_IsOpened = false ,QV_IsOpened = false,SV_IsOpened = false,MonthRep_IsOpened = false,
                    ResetVsReport_IsOpened = false, SO_IsOpened=false,Oper_Rep_IsOpened=false,Emp_Oper_Rep_IsOpened=false,
                    NCIF_IsOpened = false,Cables_Rep_IsOpened,NewODF_IsOpened;
    
    
    
    private NEmpD_Frame_Internal NEmpD_frame;
    private EEmpD_Frame_Internal EEmpDIF_frame;
    private NewDeptInternalFrame NDeptIF_frame;
    private NewSectorInternalFrame NSIF_frame;
    private NewGMInternalFrame NGMIF_frame;
    private NewMInternalFrame NMIF_frame;
    private final Dimension screenSize;
    private final String loggedinUserName;
    private QEmpD_InternalFrame QEmpD_frame;
    private EditDeptInternalFrame EDIF_frame;
    private EditSectorInternalFrame ESIF_frame;
    private EditGMInternalFrame EGMIF_frame;
    private EditMInternalFrame EMIF_frame;
    private QAVsWDet_InternalFrame QAVsWDet_frame;
    private QAllVs_InternalFrame QAV_frame;
    private QV_InternalFrame QV_frame;
    private SV_InternalFrame SV_frame; 
    private MonthlyReport_InternalFrame MonthRep_frame;
    private ResetVsReport_InternalFrame ResetVsReport_frame;
    //private Oper_Rep_InternalFrame Oper_Rep_frame;
    //private Emp_Oper_Rep_InternalFrame Emp_Oper_Rep_frame;
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem ChangePasswordItem;
    private javax.swing.JMenuItem NewUserItem;
    private javax.swing.JMenuItem ResetVsReport_Item;
    private javax.swing.JMenu dataMenu;
    private javax.swing.JMenu editDataMenu;
    private javax.swing.JMenuItem editDepetItem;
    private javax.swing.JMenuItem editEmployeeItem;
    private javax.swing.JMenuItem editGMItem;
    private javax.swing.JMenuItem editManagmentItem;
    private javax.swing.JMenuItem editSectorItem;
    private javax.swing.JMenuItem editVacationsBalanceItem;
    private javax.swing.JMenuItem exitItem;
    private javax.swing.JMenu exitMenu;
    private javax.swing.JDesktopPane jdpDesktop;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenuItem monthlyReportItem;
    private javax.swing.JMenu newDataMenu;
    private javax.swing.JMenuItem newDepetItem;
    private javax.swing.JMenuItem newEmployeeItem;
    private javax.swing.JMenuItem newGMItem;
    private javax.swing.JMenuItem newManagmentItem;
    private javax.swing.JMenuItem newSectorItem;
    private javax.swing.JMenuItem queryAllVacationsDetailedItem;
    private javax.swing.JMenuItem queryAllVacationsItem;
    private javax.swing.JMenuItem queryDataItem;
    private javax.swing.JMenuItem queryVacationsItem;
    private javax.swing.JMenuItem savingVacationsItem;
    private javax.swing.JMenuItem saving_Import_VacationsItem;
    private javax.swing.JMenu usersMenu;
    private javax.swing.JMenu vacationsMenu;
    // End of variables declaration//GEN-END:variables
}
