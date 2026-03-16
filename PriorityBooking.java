package Project;
import java.util.PriorityQueue;
import java.util.Scanner;

class PriorityCustomer {

    String name;
    String phone;
    String type;
    String time;
    double amount;
    int priority;

    PriorityCustomer(String n,String p,String t,String ti,double a){

        name=n;
        phone=p;
        type=t;
        time=ti;
        amount=a;

        if(t.equalsIgnoreCase("priority"))
            priority = 1;
        else
            priority = 2;
    }
}

public class PriorityBooking {

    static PriorityQueue<PriorityCustomer> pq =
            new PriorityQueue<>((a,b)->a.priority - b.priority);

    public static void start(){

        Scanner s = new Scanner(System.in);
        int ch;

        while(true){

            System.out.println("\n===== Priority Booking System =====");
            System.out.println("1 Add Booking");
            System.out.println("2 Process Booking");
            System.out.println("3 Show Queue");
            System.out.println("4 Exit");

            ch = s.nextInt();
            s.nextLine();

            switch(ch){

                case 1:
                    addBooking();
                    break;

                case 2:
                    processBooking();
                    break;

                case 3:
                    showQueue();
                    break;

                case 4:
                    return;
            }
        }
    }

    static void addBooking(){

        Scanner s = new Scanner(System.in);

        System.out.print("Enter Passenger Name: ");
        String name = s.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = s.nextLine();

        System.out.print("Enter Booking Type (priority/normal): ");
        String type = s.nextLine();

        System.out.print("Enter Booking Time: ");
        String time = s.nextLine();

        System.out.print("Enter Amount Paid: ");
        double amount = s.nextDouble();

        pq.add(new PriorityCustomer(name,phone,type,time,amount));

        System.out.println("Booking Added Successfully");
    }

    static void processBooking(){

        if(pq.isEmpty()){
            System.out.println("No bookings available");
            return;
        }

        PriorityCustomer p = pq.poll();

        System.out.println("\nProcessing Booking");
        System.out.println("Name: "+p.name);
        System.out.println("Phone: "+p.phone);
        System.out.println("Type: "+p.type);
        System.out.println("Booking Time: "+p.time);
        System.out.println("Amount Paid: "+p.amount);
    }

    static void showQueue(){

        if(pq.isEmpty()){
            System.out.println("Queue is empty");
            return;
        }

        System.out.println("\n===== Current Queue (Priority First) =====");

        PriorityQueue<PriorityCustomer> temp =
                new PriorityQueue<>(pq);

        while(!temp.isEmpty()){

            PriorityCustomer p = temp.poll();

            System.out.println(
                    "Name: "+p.name+
                    " | Phone: "+p.phone+
                    " | Type: "+p.type+
                    " | Time: "+p.time+
                    " | Amount: "+p.amount
            );
        }
    }
}