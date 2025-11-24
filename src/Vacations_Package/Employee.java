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
public class Employee 
{
    public Employee (int aNo,String aName,String aSDate,String aEDate,double aNoOfDays,double aOrdinaryBalance )
    {
	no = aNo;
	name = aName;
	sDate = aSDate;
	eDate = aEDate;
	noOfDays = aNoOfDays ;
        OrdinaryBalance = aOrdinaryBalance;
    }
    public int getNo()
    {
	return no;
    }

    public String getName()
    {
    	return name;
    }
    public String getSDate()
    {
    	return sDate;
    }
    public String getEDate()
    {
    	return eDate;
    }

    public double getNoOfDays()
    {
    	return noOfDays;
    }
    public double getBalance()
    {
    	return OrdinaryBalance;
    }
    private final int no;
    private final String name,sDate,eDate ;
    private final double noOfDays,OrdinaryBalance;
}
    

