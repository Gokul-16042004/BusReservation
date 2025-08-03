package demo;

import java.sql.SQLException;
import java.util.Scanner;

public class Booking_jdbc {
String P_name;
static int B_No;
static String Day;
int Seat_No;
Booking_jdbc(){
	Scanner s=new Scanner(System.in);
	System.out.println("Enter Your Name");
	String name=s.next();
	this.P_name=name;
	System.out.println("Enter the BusNo");
	int b_no=s.nextInt();
	this.B_No=b_no;
	System.out.println("Enter the Day");
	String day=s.next();
	this.Day=day;
	System.out.println("enter Seat No");
	int s_no=s.nextInt();
	this.Seat_No=s_no;
}
public static boolean check() throws SQLException {
	 int capacity=ToFindCapacity_jdbc.Cap(B_No);
	 int added=CountSeats.Countt(B_No,Day);
	 return added<capacity?true:false;
}
}
