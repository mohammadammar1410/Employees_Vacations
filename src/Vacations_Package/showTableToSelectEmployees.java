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
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.*;

public class showTableToSelectEmployees extends JDialog
{
    
    
    public showTableToSelectEmployees(JInternalFrame parent)
    {
	setTitle("show Table To Select Dialog ");
        setModal(true);
        setSize(400, 400);
		
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
      
        Vector data = new Vector();
        Vector cols = new Vector ();
        
        Connection STTSE_Connection;
        try 
        {     
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            STTSE_Connection = new VacationsDB_Connection().getConnection();
            //STTSE_Connection = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
            
            //Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
            //C = DriverManager.getConnection("jdbc:odbc:vacationsDB"); 
          
            Statement STTSE_stmt = STTSE_Connection.createStatement();
            ResultSet STTSE_rset = STTSE_stmt.executeQuery("select empNo,empName from empTable2 ");
            ResultSetMetaData STTSE_md = STTSE_rset.getMetaData();
            int columns = STTSE_md.getColumnCount();

            while (STTSE_rset.next()) 
            {
                Vector row = new Vector(columns);
                for (int i = 1; i <= columns; i++)
                 {
                    row.addElement(STTSE_rset.getObject(i));
                }
                data.addElement(row);
            }
            STTSE_rset.close();
            STTSE_stmt.close();
            STTSE_Connection.close();
        } 
	catch (ClassNotFoundException | SQLException e) 
        {
            System.out.println(e.getMessage());
            System.out.println(e.getStackTrace());
        }
    
        cols.addElement("ÑÞã ÇáÚÇãá");
        cols.addElement("ÅÓã ÇáÚÇãá");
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
        JLabel FilterLable = new JLabel(" Filter : ");
        FilterField = new JTextField(30);
        FilterField.setFont(font2);
        rowSorter = new TableRowSorter<>(table.getModel());
        table.setRowSorter(rowSorter);
        
        FilterField.getDocument().addDocumentListener(new DocumentListener()
        {
            @Override
            public void insertUpdate(DocumentEvent e) 
            {
                String text = FilterField.getText();

                if (text.trim().length() == 0) 
                {
                    rowSorter.setRowFilter(null);
                } 
                else 
                {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }

            @Override
            public void removeUpdate(DocumentEvent e) 
            {
                String text = FilterField.getText();

                if (text.trim().length() == 0) 
                {
                    rowSorter.setRowFilter(null);
                } 
                else 
                {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }

            @Override
            public void changedUpdate(DocumentEvent e) 
            {
                throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
            }

        });
        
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
	
        JPanel p3 = new JPanel();
        
        p3.add(FilterLable);
        p3.add(FilterField);
        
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
        JPanel SouthPanel = new JPanel();
        SouthPanel.setLayout(new GridLayout(2,1));
        SouthPanel.add(p3);
        SouthPanel.add(p2);
	getContentPane().add(scrollPane, BorderLayout.CENTER);
	getContentPane().add(SouthPanel, BorderLayout.SOUTH);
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
        String [] ss = new String [2];
	ss[0] = "";ss[1]="";
	if(ok)
	{
            ss[0] = table.getValueAt( table.getSelectedRow(),0).toString();
            ss[1] = table.getValueAt( table.getSelectedRow(),1).toString();
	}
	return ss;
    }
    private boolean ok=false; 
    Font font2 = new Font ( "SansSerif", Font.BOLD, 15);	
    private JTable table;
    private TableRowSorter<TableModel> rowSorter;
    private JTextField FilterField;
    String sql= null;
}