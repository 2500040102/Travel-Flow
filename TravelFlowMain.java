package Project;
import java.util.Scanner;

public class TravelFlowMain {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        int ch;

        while(true){

            System.out.println("\n===== TravelFlow Transportation System =====");
            System.out.println("1 Route Search System");
            System.out.println("2 Passenger Booking (Linked List)");
            System.out.println("3 Booking Request Queue");
            System.out.println("4 Booking Undo (Stack)");
            System.out.println("5 Priority Booking");
            System.out.println("6 Hash Booking System");
            System.out.println("7 Refund Queue");
            System.out.println("8 Exit");

            ch = s.nextInt();

            switch(ch){

                case 1:
                    RouteSearchSystem.start();
                    break;


                case 2:
                    PassengerHistory.start();
                    break;

                case 3:
                    BookingRequest.start();
                    break;

                case 4:
                    BookingUndo.start();
                    break;

                case 5:
                    PriorityBooking.start();
                    break;

                case 6:
                    HashBookingSystem.start();
                    break;

                case 7:
                    RefundQueue.start();
                    break;

                case 9:
                    System.out.println("Exiting TravelFlow...");
                    System.exit(0);
            }
        }
    }
}