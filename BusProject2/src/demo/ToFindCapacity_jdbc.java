package demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ToFindCapacity_jdbc {
public static int Cap(int val) throws SQLException {
	 String q="select capacity from busdetails where BusNo=?";
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/busdatabase","root","root");
	    PreparedStatement pst=con.prepareStatement(q);
	     pst.setInt(1, val);
	    ResultSet rs=pst.executeQuery();
	    rs.next();
	    return rs.getInt("capacity"); 

}
}
