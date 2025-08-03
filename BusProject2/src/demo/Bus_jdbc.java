package demo;
import java.sql.*;

public class Bus_jdbc {
 private static int BusNo;
 private String BusName;
 private int Capacity;
 private int Ac;
 public static void BusDetails() {
	 String q="select BusNo,Ac,BusName,capacity from busdetails";
	 try {
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/busdatabase","root","root");
		Statement st=con.createStatement();
		ResultSet rs=st.executeQuery(q);
		while(rs.next()) {
			System.out.println(rs.getInt(1));
			if(rs.getInt(2)==1) {
				System.out.println("Ac Bus");
			}
			else {
				System.out.println("non Ac");
			}
			System.out.println(rs.getString(3));
			System.out.println(rs.getInt(4));
		}
		con.close();
	}
	 catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
 }

}
