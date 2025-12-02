public class Ticket {
    private int ticketId;//as each ticket has id
    private User user;//this is an object
    private Train train;//this is an object
    private int seatBooked;
    private static int counter=1000;
    public Ticket( User user, Train train, int seatBooked) {

        this.ticketId = counter++;
        this.user = user;
        this.train = train;
        this.seatBooked = seatBooked;
    }

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public int getSeatBooked() {
        return seatBooked;
    }

    public void setSeatBooked(int seatBooked) {
        this.seatBooked = seatBooked;
    }

    public static int getCounter() {
        return counter;
    }

    public static void setCounter(int counter) {
        Ticket.counter = counter;
    }
    @Override
    public String toString(){
        return "Ticket Id:  "+ ticketId +
                "| Train:  "+train.getTrainName()+
                "| Route:  "+train.getSource()+
                "->" +train.getDestination()+
                "| Seats: "+seatBooked+
                "| Booked by: "+user.getFullname();
    }

}
