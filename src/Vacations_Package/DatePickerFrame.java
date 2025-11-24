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


public class DatePickerFrame
 {
        String[] months = { "January", "February", "March", "April", "May", "June",
                       "July", "August", "September", "October", "November", "December" };
    int month = java.util.Calendar.getInstance().get(java.util.Calendar.MONTH);
    int year = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);;
    JLabel l = new JLabel("", JLabel.CENTER);
    String day = "";
    JDialog d;
    JButton[] button = new JButton[49];
	JComboBox monthChoice = new JComboBox();
	JComboBox yearChoice = new JComboBox();

        public DatePickerFrame(JInternalFrame parent)
         {
                d = new JDialog();
                d.setModal(true);
                String[] header = { "Sun", "Mon", "Tue", "Wed", "Thur", "Fri", "Sat" };
                JPanel p1 = new JPanel(new GridLayout(7, 7));
                p1.setPreferredSize(new Dimension(430, 200));

                for (int x = 0; x < button.length; x++)
                  {
                        final int selection = x;
                        button[x] = new JButton();
                        button[x].setFocusPainted(false);
                        button[x].setBackground(Color.white);
                        if (x > 6)
                                button[x].addActionListener(new ActionListener()
                                  {
                                      @Override 
                                        public void actionPerformed(ActionEvent ae) {
                                                day = button[selection].getActionCommand();
                                                d.dispose();
                                        }
                                   });
                        if (x < 7) {
                                button[x].setText(header[x]);
                                button[x].setForeground(Color.red);
                        }
                        p1.add(button[x]);
                }
            for (String month1 : months) {
                monthChoice.addItem(month1);
            }
             monthChoice.setSelectedItem(months[month]);
             monthChoice.addActionListener(new ActionListener() 
	         {
                     @Override 
                    public void actionPerformed(ActionEvent ae) 
	            {
                    int i = monthChoice.getSelectedIndex();
                    if (i >= 0) 
		            {
                         month = i;
						 displayDate();
                    }
                }
            });
			yearChoice.setEditable(true);
            for (int i = year - 80; i < year + 5; i++)
            yearChoice.addItem(Integer.toString(i));
            yearChoice.setSelectedItem(Integer.toString(year));
            yearChoice.addActionListener(new ActionListener() 
	        {
                    @Override 
                    public void actionPerformed(ActionEvent ae) 
	            {
                    int i = yearChoice.getSelectedIndex();
                    if (i >= 0) 
		            {
                        year = Integer.parseInt(yearChoice.getSelectedItem().toString());
						displayDate();
                    }
                }
            });
    
                JPanel p2 = new JPanel(new GridLayout(1, 3));
                
                p2.add(monthChoice);
                p2.add(l);
                p2.add(yearChoice);
                d.getContentPane().add(p1, BorderLayout.CENTER);
                d.getContentPane().add(p2, BorderLayout.SOUTH);
                d.pack();
                d.setLocationRelativeTo(parent);
                displayDate();
                d.setVisible(true);
        }

        public final void displayDate() {
                for (int x = 7; x < button.length; x++)
                        button[x].setText("");
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(
                                "MMMM yyyy");
                java.util.Calendar cal = java.util.Calendar.getInstance();
                cal.set(year, month, 1);
                int dayOfWeek = cal.get(java.util.Calendar.DAY_OF_WEEK);
                int daysInMonth = cal.getActualMaximum(java.util.Calendar.DAY_OF_MONTH);
                for (int x = 6 + dayOfWeek, day = 1; day <= daysInMonth; x++, day++)
                        button[x].setText("" + day);
                l.setText(sdf.format(cal.getTime()));
                d.setTitle("Date Picker");
        }

        public String setPickedDate() {
                if (day.equals(""))
                        return day;
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
                java.util.Calendar cal = java.util.Calendar.getInstance();
                cal.set(year, month, Integer.parseInt(day));
                return sdf.format(cal.getTime());
        }
}

