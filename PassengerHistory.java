package Project;
import java.util.Scanner;

class Passenger{

    int id;
    String name;
    String phone;
    double amount;

    Passenger next;
}

public class PassengerHistory {

    static Passenger start=null,ptr;

    public static void start(){

        Scanner s = new Scanner(System.in);

        Passenger newnode = new Passenger();

        System.out.println("Enter Passenger ID");
        newnode.id = s.nextInt();

        s.nextLine();

        System.out.println("Enter Passenger Name");
        newnode.name = s.nextLine();

        System.out.println("Enter Phone Number");
        newnode.phone = s.nextLine();

        System.out.println("Enter Amount Paid");
        newnode.amount = s.nextDouble();

        newnode.next=null;

        if(start==null)
            start=newnode;

        else{

            ptr=start;

            while(ptr.next!=null)
                ptr=ptr.next;

            ptr.next=newnode;
        }

        System.out.println("Passenger Added Successfully");
    }
}