public class Main {
    public static void main(String[] args) {
        TaxiTicket ticket = new TaxiTicket("John Doe", "Downtown", "Airport", 50.0, 30.0, 60.0);

        ticket.detailInfo();

        ticket.cS();

        ticket.dR();
        ticket.dED();

        ticket.slowDown(20);
        ticket.speedUp(15);
    }
}