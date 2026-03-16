package Project;
import java.util.Scanner;

class CancelBooking {

    int id;
    String name;
    String phone;
    double amount;
}

public class BookingUndo {

    static CancelBooking stack[] = new CancelBooking[20];
    static int top = -1;

    public static void start(){

        Scanner s = new Scanner(System.in);
        int ch;

        while(true){

            System.out.println("\n===== Undo Booking System =====");
            System.out.println("1 Cancel Booking");
            System.out.println("2 Restore Last Cancelled Booking");
            System.out.println("3 Show Cancelled Bookings");
            System.out.println("4 Count Cancelled Bookings");
            System.out.println("5 Exit");

            System.out.print("Enter choice: ");
            ch = s.nextInt();

            switch(ch){

                case 1:
                    cancelBooking();
                    break;

                case 2:
                    restoreBooking();
                    break;

                case 3:
                    displayCancelled();
                    break;

                case 4:
                    countCancelled();
                    break;

                case 5:
                    return;
            }
        }
    }

    static void cancelBooking(){

        Scanner s = new Scanner(System.in);

        CancelBooking b = new CancelBooking();

        System.out.print("Enter Booking ID: ");
        b.id = s.nextInt();

        s.nextLine();

        System.out.print("Enter Passenger Name: ");
        b.name = s.nextLine();

        System.out.print("Enter Phone Number: ");
        b.phone = s.nextLine();

        System.out.print("Enter Amount Paid: ");
        b.amount = s.nextDouble();

        stack[++top] = b;

        System.out.println("Booking Cancelled Successfully");
    }

    static void restoreBooking(){

        if(top == -1){

            System.out.println("No cancelled bookings to restore");
            return;
        }

        System.out.println("Restored Booking ID: " + stack[top].id);
        top--;
    }

    static void displayCancelled(){

        if(top == -1){

            System.out.println("No cancelled bookings");
            return;
        }

        System.out.println("\n===== Cancelled Bookings =====");

        for(int i = top; i >= 0; i--){

            System.out.println(
                    "ID: " + stack[i].id +
                    " | Name: " + stack[i].name +
                    " | Phone: " + stack[i].phone +
                    " | Amount: " + stack[i].amount
            );
        }
    }

    static void countCancelled(){

        System.out.println("Total Cancelled Bookings: " + (top + 1));
    }
}