package demo;

import java.sql.*;;

public class Cancel_jdbc {
 public static void  cancel(int id,String name,String day) throws SQLException {
	 String s="delete from booking where bus_no=?&&passanger_name=?&&day=?";
	  Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/busdatabase","root","root");
	  PreparedStatement pst=con.prepareStatement(s);
	  pst.setInt(1,id);
	  pst.setString(2, name);
	  pst.setString(3,day);
	 int i=pst.executeUpdate();
	  if(i==1) {
		  System.out.println("Your Booking Has Cancelled......!");
	  }
	  else
		  System.out.println("U did Not Booked Yet");
	  con.close();
 }
}
