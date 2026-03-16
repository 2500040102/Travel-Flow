package Project;
import java.util.Scanner;

class Refund {

    String name;
    double refundAmount;
    String refundStatus;
    String cancelDate;
}

public class RefundQueue {

    static Refund queue[] = new Refund[10];

    static int front = -1;
    static int rear = -1;

    public static void start(){

        Scanner s = new Scanner(System.in);
        int ch;

        while(true){

            System.out.println("\n===== Refund Processing System =====");
            System.out.println("1 Request Refund");
            System.out.println("2 Process Refund");
            System.out.println("3 Show Refund Queue");
            System.out.println("4 Exit");

            ch = s.nextInt();
            s.nextLine();

            switch(ch){

                case 1:
                    requestRefund();
                    break;

                case 2:
                    processRefund();
                    break;

                case 3:
                    showRefunds();
                    break;

                case 4:
                    return;
            }
        }
    }

    static void requestRefund(){

        Scanner s = new Scanner(System.in);

        if((rear+1)%10 == front){

            System.out.println("Refund Queue Full");
            return;
        }

        Refund r = new Refund();

        System.out.print("Enter Passenger Name: ");
        r.name = s.nextLine();

        System.out.print("Enter Amount To Refund: ");
        r.refundAmount = s.nextDouble();
        s.nextLine();

        System.out.print("Enter Date of Cancellation: ");
        r.cancelDate = s.nextLine();

        r.refundStatus = "Pending";

        if(front == -1)
            front = 0;

        rear = (rear + 1) % 10;

        queue[rear] = r;

        System.out.println("Refund request added to queue");
    }

    static void processRefund(){

        if(front == -1){

            System.out.println("No refund requests");
            return;
        }

        Refund r = queue[front];

        r.refundStatus = "Refunded";

        System.out.println("\nRefund Processed");
        System.out.println("Name: "+r.name);
        System.out.println("Amount Refunded: "+r.refundAmount);
        System.out.println("Cancellation Date: "+r.cancelDate);
        System.out.println("Status: "+r.refundStatus);

        if(front == rear){

            front = -1;
            rear = -1;
        }
        else{

            front = (front + 1) % 10;
        }
    }

    static void showRefunds(){

        if(front == -1){

            System.out.println("Refund queue empty");
            return;
        }

        int i = front;

        System.out.println("\n===== Refund Requests =====");

        while(true){

            Refund r = queue[i];

            System.out.println(
                    "Name: "+r.name+
                    " | Refund Amount: "+r.refundAmount+
                    " | Cancel Date: "+r.cancelDate+
                    " | Status: "+r.refundStatus
            );

            if(i == rear)
                break;

            i = (i + 1) % 10;
        }
    }
}