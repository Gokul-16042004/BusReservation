package demo;

import java.sql.SQLException;
import java.util.Scanner;

public class test_jdbc {
public static void main(String[] args) throws SQLException {
	Scanner s=new Scanner(System.in);
	Bus_jdbc.BusDetails();
	int val=1;
	while(val==1) {
		System.out.println("Enter 1 To Book");        System.out.println("Enter 2 to Cancel");
        System.out.println("Enter 3 to display Seats");
        System.out.println("enter 4 to Display Seat Type");
		val=s.nextInt();
		if(val==1) {
		System.out.println("Ticket Processing....!");
		Booking_jdbc bj=new Booking_jdbc();
		if(bj.check()) {
			CountSeats.insert(bj);
			System.out.println("Booked SuccessFully.......!");
		}
		else
			System.out.println("Sry Try Another Bus");
		}
		else if(val==2) {
			System.out.println("Enter Bus Number");
			int i1=s.nextInt();
			System.out.println("Enter your Name");
			String i2=s.next();
			System.out.println("Enter the Day");
			String i3=s.next();
			Cancel_jdbc.cancel(i1, i2, i3);
		}
		else if(val==3) {
			System.out.println("Enter the Day To Check Available Seats");
			String i4=s.next();
		  int BookedSeats= DispalyAvaiableSeats.isBook(i4);
		  int total= DispalyAvaiableSeats.TotalSeat();
		  int AvailableSeat=total-BookedSeats;
		  System.out.println(AvailableSeat);
		}
		else if(val==4){
			
		}
		
	}
}
}
