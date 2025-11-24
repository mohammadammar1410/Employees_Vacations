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
import java.awt.EventQueue; 
import java.awt.event.KeyAdapter; 
import java.awt.event.KeyEvent; 
import java.util.ArrayList; 
import java.util.List; 
import javax.swing.JTextField; 
import java.sql.*; 
 
 
 public class keyTextFieldAutoComplete extends KeyAdapter 
 { 
 	private final JTextField txtField; 
 	@SuppressWarnings("rawtypes") 
 	private final List daftar; 
 	 
 	@SuppressWarnings("rawtypes") 
 	public keyTextFieldAutoComplete(JTextField txtFieldParam) 
 	{ 
 		txtField = txtFieldParam; 
 		daftar = new ArrayList(); 
 		databaseNama(); 
 	} 
 	 
         @Override
 	public void keyPressed(KeyEvent key) 
 	{ 
		switch(key.getKeyCode()) 
 		{ 
                    case KeyEvent.VK_BACK_SPACE :  
                    break; 
                    case KeyEvent.VK_ENTER :  
                    txtField.setText(txtField.getText()); 
                    break; 
                    default :  
                    EventQueue.invokeLater(new Runnable()  
                    { 
                        @Override 
                        public void run()  
                        { 
                            // TODO Auto-generated method stub 
                            String kt = txtField.getText(); 
                            autoComplete(kt); 
 							 
                        } 
                    }); 
 		} 
 										 
 	} 
 	 
 	public void autoComplete(String kt) 
 	{ 
 		String complete = ""; 
 		int start = kt.length(); 
 		int last = kt.length(); 
 		int a; 
 		 
 		for(a=0;a<daftar.size();a++) 
 		{ 
                	if(daftar.get(a).toString().startsWith(kt)) 
 			{ 
 				complete = daftar.get(a).toString(); 
 				last = complete.length(); 
 				break; 
 			} 
 		} 
 		if(last>start) 
 		{ 
 			txtField.setText(complete); 
 			txtField.setCaretPosition(last); 
 			txtField.moveCaretPosition(start); 
 		} 
 	} 
 	 
 	 
 	@SuppressWarnings("unchecked") 
 	public final void databaseNama() 
 	{ 
 		try 
 		{ 
                    Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
                    Connection konek = new VacationsDB_Connection().getConnection();
                    //Connection konek = DriverManager.getConnection("jdbc:ucanaccess://E:\\Databases\\vacationsDB.mdb");
            
                    //Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
                    //Connection konek = DriverManager.getConnection("jdbc:odbc:vacationsDB");
                    try (Statement state = konek.createStatement()) 
                    {
                        String query = "SELECT empNo FROM empTable2";
                        try (ResultSet rs = state.executeQuery(query)) 
                        {
                            while(rs.next())
                            {
                                daftar.add(rs.getString(1));
                            }  
                        }
                     } 
 		} 
 		 
 		catch(ClassNotFoundException | SQLException ex) 
 		{ 
 			System.out.println(ex); 
 		} 
 	} 
 } 
