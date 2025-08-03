package demo;

import java.sql.*;
import java.util.Scanner;


public class CountSeats {

	public static int Countt(int b_No, String day) throws SQLException {
	    String p="select count(passanger_name) from booking where bus_no=? && day=?";
	    Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/busdatabase","root","root");
	    PreparedStatement pst=con.prepareStatement(p);
	    pst.setInt(1, b_No);
	    pst.setString(2,day);
	    ResultSet rs=pst.executeQuery();
	    rs.next();
	    return rs.getInt(1);              
	    
	}
public static void insert(Booking_jdbc bj){
	try{           
		Scanner sc=new Scanner(System.in);
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/busdatabase","root","root");
		PreparedStatement st=con.prepareStatement("insert into booking values(?,?,?)");
		st.setString(1, bj.P_name);
		st.setInt(2, bj.B_No);
		st.setString(3,bj.Day);
		st.executeUpdate();
		con.close();	
	} catch (Exception e) {
		e.printStackTrace();
	}
	}

}
