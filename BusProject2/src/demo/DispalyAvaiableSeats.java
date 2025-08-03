package demo;

import java.sql.*;

public class DispalyAvaiableSeats {
public static int isBook(String day) throws SQLException {
	String s="select count(*) from booking where day=?";
	  Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/busdatabase","root","root");
	  PreparedStatement pst=con.prepareStatement(s);
	  pst.setString(1, day);
	  ResultSet rs=pst.executeQuery();
	  rs.next();
	  return rs.getInt(1);
}
public static int TotalSeat() throws SQLException {
 String s4="select capacity from busdetails";
 Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/busdatabase","root","root");
 PreparedStatement pst=con.prepareStatement(s4);
 ResultSet rs=pst.executeQuery();
 rs.next();
 return rs.getInt("capacity");
}
}
