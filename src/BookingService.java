import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookingService {
    private List<Train> trainList = new ArrayList<Train>();
    private List<Ticket> ticketList = new ArrayList<>();

    public BookingService() {
        trainList.add(new Train(101,"Vishaka Express","Secundrabad","Vijayawada",100));
        trainList.add(new Train(102,"Rajadhani Express","Secundrabad","Bihar",60));
        trainList.add(new Train(103,"Shatabdi Express","Delhi","Nagpur",80));
        trainList.add(new Train(104,"Tejas Express","Agra","Delhi",80));
        trainList.add(new Train(105,"Vande Bharat Express","Vishakapatnam","Secundrabad",90));
        trainList.add(new Train(106,"Intercity","Secundrabad","TamilNadu",70));
        trainList.add(new Train(107,"Vishaka Express","Secundrabad","Vijayawada",90));

    }
    //add date later
    public List<Train> getTrainList(String source, String destination) {
        List<Train> res = new ArrayList<>();
        for (Train train : trainList) {
            if (train.getSource().equalsIgnoreCase(source) && train.getDestination().equalsIgnoreCase(destination)) {
                res.add(train);
            }
        }
        return res;
    }

    public Ticket bookTicket(User user,int trainId,int seatCount ) {
        for(Train train : trainList) {
            if(train.getTrainId() == trainId) {
                if(train.bookSeats(seatCount)) {
                    Ticket ticket = new Ticket(user,train,seatCount);
                    ticketList.add(ticket);
                    return ticket;
                }
                else{
                    System.out.println("No enough seats");
                    return null;
                }
            }
        }
        System.out.println("Train id not found");
        return null;
    }

    public List<Ticket> getTicketByUser(User user) {
        List<Ticket> res = new ArrayList<>();
        for (Ticket ticket : ticketList) {
            if(ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername()))  res.add(ticket);
    }
        return res;
    }

    public boolean CancelTicket(int ticketId,User user) {
        Iterator<Ticket> iterator = ticketList.iterator();
        while(iterator.hasNext()) {
            Ticket ticket = iterator.next();
            if(ticket.getTicketId() == ticketId && ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername())) {
                Train train = ticket.getTrain();
                train.cancelSeats(ticket.getSeatBooked());
                iterator.remove();
                System.out.println("Ticket "+ticketId+"cancelled");
                return true;
            }
        }
        System.out.println("Ticket not found");
        return false;
    }

    public void llistOfAllTrains() {
        System.out.println("List of all trains");
        for (Train train : trainList) {
            System.out.println(train);
        }
    }
}
