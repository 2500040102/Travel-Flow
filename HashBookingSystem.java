package Project;
import java.util.HashMap;
import java.util.Scanner;

class SeatBooking {

    String name;
    String phone;
    String transport;
    int seat;
    double amount;

    SeatBooking(String name,String phone,String transport,int seat,double amount){

        this.name=name;
        this.phone=phone;
        this.transport=transport;
        this.seat=seat;
        this.amount=amount;
    }
}

public class HashBookingSystem {

    static HashMap<String,SeatBooking> seatMap = new HashMap<>();

    public static void start(){

        Scanner s = new Scanner(System.in);
        int ch;

        while(true){

            System.out.println("\n===== Hash Seat Booking System =====");
            System.out.println("1 Book Seat");
            System.out.println("2 Search Seat");
            System.out.println("3 Show All Bookings");
            System.out.println("4 Exit");

            ch = s.nextInt();
            s.nextLine();

            switch(ch){

                case 1:
                    bookSeat();
                    break;

                case 2:
                    searchSeat();
                    break;

                case 3:
                    showBookings();
                    break;

                case 4:
                    return;
            }
        }
    }

    static void bookSeat(){

        Scanner s = new Scanner(System.in);

        System.out.print("Enter Passenger Name: ");
        String name = s.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = s.nextLine();

        System.out.print("Enter Transport (Flight/Train/Bus): ");
        String transport = s.nextLine();

        System.out.print("Enter Seat Number: ");
        int seat = s.nextInt();

        System.out.print("Enter Amount Paid: ");
        double amount = s.nextDouble();

        String key = transport + seat;

        if(seatMap.containsKey(key)){

            System.out.println("Collision Detected!");
            System.out.println("Seat already booked in this transport.");
            return;
        }

        seatMap.put(key,new SeatBooking(name,phone,transport,seat,amount));

        System.out.println("Seat booked successfully");
    }

    static void searchSeat(){

        Scanner s = new Scanner(System.in);

        System.out.print("Enter Transport: ");
        String transport = s.nextLine();

        System.out.print("Enter Seat Number: ");
        int seat = s.nextInt();

        String key = transport + seat;

        if(seatMap.containsKey(key)){

            SeatBooking b = seatMap.get(key);

            System.out.println("\nSeat Found");
            System.out.println("Passenger: "+b.name);
            System.out.println("Phone: "+b.phone);
            System.out.println("Transport: "+b.transport);
            System.out.println("Seat: "+b.seat);
            System.out.println("Amount Paid: "+b.amount);
        }
        else
            System.out.println("Seat not booked");
    }

    static void showBookings(){

        if(seatMap.isEmpty()){
            System.out.println("No bookings available");
            return;
        }

        System.out.println("\n===== All Seat Bookings =====");

        for(SeatBooking b : seatMap.values()){

            System.out.println(
                    "Name: "+b.name+
                    " | Phone: "+b.phone+
                    " | Transport: "+b.transport+
                    " | Seat: "+b.seat+
                    " | Amount: "+b.amount
            );
        }
    }
}