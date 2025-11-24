/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Vacations_Package;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.ComponentOrientation;
import java.awt.Container;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import java.util.Vector;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellRenderer;

/**
 *
 * @author Mos3b
 */
public class showTableForEmpDataReport extends JDialog
{
    Font font2 = new Font ( "SansSerif", Font.BOLD, 15);	
    private JTable table;
    private int selectedTable;
    private String [] tableData = new String [3];
    
    public showTableForEmpDataReport(JInternalFrame parent,int selected)
    {
        setTitle("show Table To Select Dialog ");
        setModal(true);
        JPanel p1 = new JPanel();
        setSize(400, 400);
            
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        selectedTable = selected;
        if(selectedTable == 0)
        {
            tableData[0] = "sectorNo";
            tableData[1] = "sectorName";
            tableData[2] = "Sectors";
        }
	else if(selectedTable == 1)
	{
            tableData[0] = "generalManagementNo" ;
            tableData[1] = "generalManagementName";
            tableData[2] = "generalManagements";
	}
	else if(selectedTable == 2)
        {
            tableData[0] = "managementNo";
            tableData[1] = "managementName";
            tableData[2] = "managements";
	}
	else if(selectedTable == 3)
	{
            tableData[0] = "departmentNo";
            tableData[1] = "departmentName";
            tableData[2] = "departments";
	}
        Vector data = new Vector();
        Vector cols = new Vector ();
        String sql= null;
        Connection STFEDR_Connection;
        try 
        {     
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            STFEDR_Connection = new VacationsDB_Connection().getConnection();
            //STFEDR_Connection = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
            
            //Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
            //C = DriverManager.getConnection("jdbc:odbc:vacationsDB"); 
            Statement STFEDR_stmt = STFEDR_Connection.createStatement();
            ResultSet STFEDR_rset = STFEDR_stmt.executeQuery("select "+tableData[0] +","+tableData[1] +" from "+ tableData[2]+" order by "+tableData[0]);
            ResultSetMetaData STFEDR_md = STFEDR_rset.getMetaData();
            int columns = STFEDR_md.getColumnCount();

            while (STFEDR_rset.next()) 
            {
                Vector row = new Vector(columns);
                
                for (int i = 1; i <= columns; i++)
                {
                    row.addElement(STFEDR_rset.getObject(i));
                }
                if(row.get(0).toString().equals("0"))
                {}
                else
                {data.addElement(row);}
            }
            STFEDR_rset.close();
            STFEDR_stmt.close();
            STFEDR_Connection.close();
        } 
	catch (Exception e) 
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
