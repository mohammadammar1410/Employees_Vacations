/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Vacations_Package;

/**
 *
 * @author Mos3b
 */
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.util.*;
import java.sql.*;
import javax.swing.table.*;

public class showTableToSelect extends JDialog
{
    Font font2 = new Font ( "SansSerif", Font.BOLD, 15);	
    private JTable table;
    private String TableType;
    private int SelectedData;
    private String [] tableData = new String [3];
    String sql= null;
    public showTableToSelect(JInternalFrame parent,String  aTableType ,int aSelectedData )
    {
	setTitle("show Table To Select Dialog ");
        setModal(true);
        setSize(400, 400);
		
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
       TableType = aTableType;
       SelectedData = aSelectedData;
	if(TableType.equals("Sectors") && SelectedData ==0 )
	{
            tableData[0] = "sectorNo";
            tableData[1] = "sectorName";
            tableData[2] = "Sectors";
            sql = "select "+tableData[0] +","+tableData[1] +" from "+ tableData[2]+" order by "+tableData[0];
       	}
	else if(TableType.equals("generalManagements"))
	{
            tableData[0] = "generalManagementNo" ;
            tableData[1] = "generalManagementName";
            tableData[2] = "generalManagements";
            sql = "select "+tableData[0] +","+tableData[1] +" from "+ tableData[2]
                  +" where "+tableData[2]+".sectorNo = "+SelectedData+" order by "+tableData[0];
	}
	else if(TableType.equals("managements"))
	{
            tableData[0] = "managementNo";
            tableData[1] = "managementName";
            tableData[2] = "managements";
            sql = "select "+tableData[0] +","+tableData[1] +" from "+ tableData[2]
                  +" where "+tableData[2]+".generalManagementNo = "+SelectedData+" order by "+tableData[0];
	}
	else if(TableType.equals("departments"))
	{
            tableData[0] = "departmentNo";
            tableData[1] = "departmentName";
            tableData[2] = "departments";
            sql = "select "+tableData[0] +","+tableData[1] +" from "+ tableData[2]
                  +" where "+tableData[2]+".managementNo = "+SelectedData+" order by "+tableData[0];
	}
        
        else if(TableType.equals("TransmissionHalls"))
	{
            tableData[0] = "Hall_Code";
            tableData[1] = "Hall_Name";
            tableData[2] = "Transmission_Halls";
            sql = "select Hall_Code ,Hall_Name from Transmission_Halls order by Hall_Code";
	}
        Vector data = new Vector();
        Vector cols = new Vector ();
        //String sql= null;
        Connection STTS_Connection;
        try 
        {     
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            STTS_Connection = new VacationsDB_Connection().getConnection();
            //STTS_Connection = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
            
            //Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
            //C = DriverManager.getConnection("jdbc:odbc:vacationsDB"); 
            
                 
            
            Statement STTS_stmt = STTS_Connection.createStatement();
            ResultSet STTS_rset = STTS_stmt.executeQuery(sql);
            ResultSetMetaData STTS_md = STTS_rset.getMetaData();
            int columns = STTS_md.getColumnCount();

            while (STTS_rset.next()) 
            {
                Vector row = new Vector(columns);
                
                for (int i = 1; i <= columns; i++)
                {
                    row.addElement(STTS_rset.getObject(i));
                }
                if(row.get(0).toString().equals("0"))
                {}
                else
                data.addElement(row);
            }
            STTS_rset.close();
            STTS_stmt.close();
            STTS_Connection.close();
        } 
	catch (ClassNotFoundException | SQLException e) 
        {
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
    
        ///////////////////////////////////////////////////////////////////////////////////
        cols.addElement("No");
        cols.addElement(tableData[1]);
        JScrollPane scrollPane = new JScrollPane();
        
        table = new JTable (data, cols)
        {
            public boolean isCellEditable(int row,int column)  
            { 
                return false;  
            }
        }; 
	table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
	table.getColumnModel().getColumn(0).setPreferredWidth(90);
	table.getColumnModel().getColumn(1).setPreferredWidth(360);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setShowGrid(true);
		
        table.addMouseListener(new MouseAdapter() 
	{
            public void mouseClicked(MouseEvent e) 
            {
		if (e.getClickCount() == 2) 
		{
                    ok = true;
                    dispose();
		}
            }
	});
	table.setDefaultRenderer(Object.class, new TableCellRenderer()
	{
            private DefaultTableCellRenderer DEFAULT_RENDERER =  new DefaultTableCellRenderer();
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus,int row, int column) 
            {	
		DEFAULT_RENDERER.setHorizontalAlignment(JLabel.CENTER);
		Component c = DEFAULT_RENDERER.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
		if (!isSelected)
		{
                    if (row % 2 == 0)
                    {
                        c.setBackground(Color.decode("#fffff0"));
                    }
                    else
                    {
                        c.setBackground(Color.decode("#e6e6fa"));
                    }
		}
		else c.setBackground(new Color(65,105,225));
		return c;
            }
	});
			
        JTableHeader header = table.getTableHeader();
        header.setFont(font2);
        table.setFont(font2);
        table.setRowHeight(25); 
	table.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
	scrollPane.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);
        scrollPane.setViewportView(table);
		
        JPanel p2 = new JPanel();
        JButton OkBt = new JButton("Ok");
        OkBt.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent ae) 
            {
		ok = true;
                dispose();
            }
        });
	p2.add(OkBt);
	JButton CancelBt = new JButton("Cancel");
	CancelBt.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent ae) 
            {
                dispose();
            }
        });
	p2.add(CancelBt);
	changeFont(p2 , font2);
	changeFont(scrollPane , font2);
	getContentPane().add(scrollPane, BorderLayout.CENTER);
	getContentPane().add(p2, BorderLayout.SOUTH);
	validate();
	pack();
	setLocationRelativeTo(parent);
	setVisible(true);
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

    public String [] getSelectedData() 
    {
        String [] ss = new String [3];
	ss[0] = "";ss[1]="";ss[2]="";
	if(ok)
	{
            ss[0] = table.getValueAt( table.getSelectedRow(),0).toString();
            ss[1] = table.getValueAt( table.getSelectedRow(),1).toString();
            ss[2] = tableData[0];
	}
	return ss;
    }
    private boolean ok=false;              
}