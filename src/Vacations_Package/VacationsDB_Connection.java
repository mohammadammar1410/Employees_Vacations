/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Vacations_Package;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


/**
 *
 * @author Mohammad Ammar
 */
public class VacationsDB_Connection 
{
    public VacationsDB_Connection()
    {}
    SQLException SQL_excep;
    ClassNotFoundException CNF_excep;
    public static Connection conn;
    
    public Connection getConnection()
    {
        try
        {
            
            conn = DriverManager.getConnection("jdbc:ucanaccess://./vacationsDB.mdb");
            
        }
        
        catch(SQLException sqlexcep)
        {
            SQL_excep = sqlexcep;
        }
        
        return conn;
    }
    public String get_SQLException()
    {
        return ""+SQL_excep;
    }
    public String get_ClassNotFoundException()
    {
        return ""+CNF_excep;
    }
}
