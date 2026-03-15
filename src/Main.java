import java.util.Scanner;

public class Main{

    public static void main(String[] args) {

        Scanner input=new Scanner(System.in);
        Theatre theatre=new Theatre(10,10);

        while (true){
            System.out.println("\n🎭 THEATRE BOOKING SYSTEM 🎭");
            System.out.println("1. View Seating Layout");
            System.out.println("2. Book a Seat");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice=input.nextInt();

            if (choice==1){
                System.out.println("Viewing seat layout..");
                theatre.viewSeatingLayout();
            }
            else if (choice==2){
                System.out.println("Booking a seat...");
                System.out.println("Enter the seat u want to book (eg: A1): ");
                String seatBooked=input.next().toUpperCase().trim();
                theatre.bookSeat(seatBooked);
            }
            else if (choice==3){
                System.out.println("Cancelling the booking...");
                System.out.print("Enter seat to cancel (e.g. A1): ");
                String cancelSeat = input.next().toUpperCase().trim();
                theatre.cancelBooking(cancelSeat);
            }
            else if (choice==4){
                System.out.println("Exiting the App..Goodbye");
                break;
            }
            else{
                System.out.println("Invalid plz re-check");
            }
        }

    }
}


