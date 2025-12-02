import java.util.*;
public class IRCTCAPP {
    private final Scanner a = new Scanner(System.in);//data input or lene keliye
    private final UserService userService = new UserService();
    private final BookingService bookingService = new BookingService();

    public static void main(String[] args) {
        new IRCTCAPP().start();
    }

    public void start() {
        while (true) {
            System.out.print("\n--------Welcome to IRCTC APP--------\n");
            if (!userService.isLoggedIn()) {
                System.out.println("1. Register: ");
                System.out.println("2. Login: ");
                System.out.println("3. Exit: ");
                System.out.print("Enter your choice: ");
                int choice = a.nextInt();
                switch (choice) {
                    case 1 -> register();//java 11 or 12
                    case 2 -> login();
                    case 3 -> exitApp();
                    default -> System.out.println("Invalid choice");
                }
            }
            else{
                showUserMenu();
            }
        }
    }

    public void register() {
        System.out.print("Enter your name: ");
        String name = a.next();
        System.out.print("Enter your password: ");
        String pass = a.next();
        System.out.print("Enter Full Name: ");
        a.nextLine();
        String fullName = a.nextLine();
        System.out.println("Enter contact: ");
        String contact = a.next();

        userService.registerUser(name, pass, fullName, contact);
    }

    public void login() {
        System.out.println("Enter your username: ");
        String username = a.next();
        System.out.println("Enter your password: ");
        String pass = a.next();
        userService.loginUser(username, pass);

    }

    private void showUserMenu() {
        while(userService.isLoggedIn()) {
            System.out.println("\n---------User Menu---------\n");
            System.out.println("1. Search Train: ");
            System.out.println("2. Book Ticket: ");
            System.out.println("3. View My Tickets:");
            System.out.println("4. Cancel Tickets: ");
            System.out.println("5. View All Trains: ");
            System.out.println("6. Logout: ");
            System.out.println("Enter your choice: ");
            int choice = a.nextInt();
            switch (choice) {
                case 1 ->SearchTrain();
                case 2 ->BookTicket();
                case 3 ->viewMyTrain();
                case 4 ->cancelTrain();
                case 5 ->bookingService.llistOfAllTrains();
                case 6 ->userService.logoutUser();
                default -> System.out.println("Invalid choice");
            }

        }
    }
    private void SearchTrain() {
        System.out.print("Enter source station: ");
        String source = a.next();
        System.out.print("Enter destination station: ");
        String destination = a.next();
        List<Train> tr = bookingService.getTrainList(source, destination);
        if(tr.isEmpty()) {
            System.out.println("No train found between " + source + " and " + destination);
            return;
        }
        System.out.println("Train found:");
        for(Train t : tr) {
            System.out.println(t);
        }
        System.out.println("Do you want to continue? (y/n)");
        String answer = a.next();
        if(answer.equalsIgnoreCase("y")) {
            System.out.println("Enter Train Id");
            int trid = a.nextInt();
            System.out.println("Enter number of seats to book: ");
            int seats = a.nextInt();
            Ticket ticket=bookingService.bookTicket(userService.getCurrentUser(), trid, seats);
            if(ticket != null) {
                System.out.println("Ticket Booked successfully");
                System.out.println(ticket);
            }

        }
        else{
            System.out.println("Returning to main menu");
        }

    }

    private void BookTicket() {
        System.out.print("Enter source station: ");
        String source = a.next();
        System.out.print("Enter destination station: ");
        String destination = a.next();
        List<Train> tr = bookingService.getTrainList(source, destination);
        if(tr.isEmpty()) {
            System.out.println("No train available for booking.");
            return;
        }
        System.out.println("Available trains: ");
        for(Train t : tr) {
            System.out.println(t);
        }
        System.out.println("Enter Train Id");
        int trid = a.nextInt();
        System.out.println("Enter number of seats to book: ");
        int seats = a.nextInt();
        Ticket ticket=bookingService.bookTicket(userService.getCurrentUser(), trid, seats);
        if(ticket != null) {
            System.out.println("Ticket Booked successfully");
            System.out.println(ticket);
        }


    }

    private void viewMyTrain() {
        List<Ticket> tt=bookingService.getTicketByUser(userService.getCurrentUser());
        if(tt.isEmpty()) {
            System.out.println("No ticket found");
        }
        else{
            System.out.println("Your Tickets:");
            for(Ticket t : tt) {
                System.out.println(t);
            }
        }

    }
    private void cancelTrain() {
        System.out.print("Enter Train Id: ");
        int trid = a.nextInt();
        bookingService.CancelTicket(trid, userService.getCurrentUser());
    }

    private void exitApp() {
        System.out.println("Thank you for using IRCTC APP");
        System.exit(0);
    }
}
