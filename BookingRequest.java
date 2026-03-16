package Project;
import java.util.Scanner;

class Request{

    int id;
    String name;
    String phone;
    String route;
    String vehicle;
    double advancePayment;

    Request next;
}

public class BookingRequest {

    static Request front=null,rear=null,ptr;

    public static void start(){

        Scanner s = new Scanner(System.in);

        int ch;

        while(true){

            System.out.println("\n===== Reservation Request System =====");
            System.out.println("1 Request Reservation");
            System.out.println("2 Approve Next Reservation");
            System.out.println("3 Show Pending Requests");
            System.out.println("4 Count Requests");
            System.out.println("5 Exit");

            System.out.print("Enter choice: ");
            ch = s.nextInt();

            switch(ch){

                case 1:
                    reserveTicket();
                    break;

                case 2:
                    approveRequest();
                    break;

                case 3:
                    showRequests();
                    break;

                case 4:
                    countRequests();
                    break;

                case 5:
                    return;
            }
        }
    }

    static void reserveTicket(){

        Scanner s = new Scanner(System.in);

        Request newnode = new Request();

        System.out.println("\n===== Reservation Form =====");

        System.out.print("Enter Request ID: ");
        newnode.id = s.nextInt();

        s.nextLine();

        System.out.print("Enter Passenger Name: ");
        newnode.name = s.nextLine();

        System.out.print("Enter Phone Number: ");
        newnode.phone = s.nextLine();

        System.out.print("Enter Route: ");
        newnode.route = s.nextLine();

        System.out.print("Enter Vehicle Type (Flight/Train/Bus): ");
        newnode.vehicle = s.nextLine();

        System.out.print("Enter Advance Payment Amount: ");
        newnode.advancePayment = s.nextDouble();

        newnode.next = null;

        if(front==null){

            front=rear=newnode;
        }

        else{

            rear.next=newnode;
            rear=newnode;
        }

        System.out.println("Reservation Request Added to Queue");
        System.out.println("Waiting for Approval...");
    }

    static void approveRequest(){

        if(front==null){

            System.out.println("No reservation requests");
            return;
        }

        System.out.println("\n===== Reservation Approved =====");

        System.out.println("Request ID: "+front.id);
        System.out.println("Passenger: "+front.name);
        System.out.println("Phone: "+front.phone);
        System.out.println("Route: "+front.route);
        System.out.println("Vehicle: "+front.vehicle);
        System.out.println("Advance Paid: ₹"+front.advancePayment);

        System.out.println("Seat booking can now proceed");

        front = front.next;

        if(front==null)
            rear=null;
    }

    static void showRequests(){

        if(front==null){

            System.out.println("No pending reservation requests");
            return;
        }

        ptr=front;

        System.out.println("\n===== Pending Reservation Queue =====");

        while(ptr!=null){

            System.out.println(
                    "ID:"+ptr.id+
                    " Name:"+ptr.name+
                    " Route:"+ptr.route+
                    " Vehicle:"+ptr.vehicle+
                    " Advance:"+ptr.advancePayment
            );

            ptr=ptr.next;
        }
    }

    static void countRequests(){

        int count=0;

        ptr=front;

        while(ptr!=null){

            count++;
            ptr=ptr.next;
        }

        System.out.println("Total Pending Reservations: "+count);
    }
}