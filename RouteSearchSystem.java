package Project;
import java.util.Scanner;

public class RouteSearchSystem {

    public static void start(){

        Scanner s = new Scanner(System.in);

        int routeChoice, vehicleChoice, seatChoice;
        String route = "", vehicle = "", seatType = "";
        double price = 0;

        System.out.println("\n===== Route Selection =====");

        System.out.println("1 Hyderabad → Chennai");
        System.out.println("2 Hyderabad → Bangalore");
        System.out.println("3 Hyderabad → Delhi");

        System.out.print("Choose Route: ");
        routeChoice = s.nextInt();

        switch(routeChoice){

            case 1:
                route = "Hyderabad → Chennai";
                break;

            case 2:
                route = "Hyderabad → Bangalore";
                break;

            case 3:
                route = "Hyderabad → Delhi";
                break;

            default:
                System.out.println("Invalid Route");
                return;
        }

        System.out.println("Selected Route: "+route);

        // Vehicle Selection

        System.out.println("\nChoose Vehicle");

        System.out.println("1 Flight");
        System.out.println("2 Train");
        System.out.println("3 Bus");

        System.out.print("Enter Choice: ");
        vehicleChoice = s.nextInt();

        switch(vehicleChoice){

            case 1:
                vehicle = "Flight";
                break;

            case 2:
                vehicle = "Train";
                break;

            case 3:
                vehicle = "Bus";
                break;

            default:
                System.out.println("Invalid Vehicle");
                return;
        }

        System.out.println("Vehicle Selected: "+vehicle);

        // Seat Type Selection

        System.out.println("\nChoose Seat Type");

        if(vehicleChoice==1){

            System.out.println("1 Economy  - ₹5000");
            System.out.println("2 Business - ₹8000");
            System.out.println("3 First Class - ₹12000");

            seatChoice = s.nextInt();

            if(seatChoice==1){
                seatType="Economy";
                price=5000;
            }

            else if(seatChoice==2){
                seatType="Business";
                price=8000;
            }

            else if(seatChoice==3){
                seatType="First Class";
                price=12000;
            }
        }

        else if(vehicleChoice==2){

            System.out.println("1 Sleeper - ₹800");
            System.out.println("2 AC 3-Tier - ₹1500");
            System.out.println("3 AC 2-Tier - ₹2200");

            seatChoice = s.nextInt();

            if(seatChoice==1){
                seatType="Sleeper";
                price=800;
            }

            else if(seatChoice==2){
                seatType="AC 3-Tier";
                price=1500;
            }

            else if(seatChoice==3){
                seatType="AC 2-Tier";
                price=2200;
            }
        }

        else{

            System.out.println("1 Window Seat - ₹600");
            System.out.println("2 Middle Seat - ₹500");
            System.out.println("3 Sleeper Seat - ₹900");

            seatChoice = s.nextInt();

            if(seatChoice==1){
                seatType="Window Seat";
                price=600;
            }

            else if(seatChoice==2){
                seatType="Middle Seat";
                price=500;
            }

            else if(seatChoice==3){
                seatType="Sleeper Seat";
                price=900;
            }
        }

        // Booking Summary

        System.out.println("\n===== Booking Summary =====");

        System.out.println("Route: "+route);
        System.out.println("Vehicle: "+vehicle);
        System.out.println("Seat Type: "+seatType);
        System.out.println("Ticket Price: ₹"+price);

        System.out.println("\nBooking Completed Successfully");
    }
}