public class TaxiTicket {
    public String passengerName;
    public String sLocation;
    public String destination;
    public double price;
    private double duration;
    private double speed;

    private static final double MIN_SPEED = 5;
    private static final double MAX_SPEED = 100;

    public TaxiTicket(String passengerName, String sLocation, String destination, double price, double duration, double speed) {
        this.passengerName = passengerName;
        this.sLocation = sLocation;
        this.destination = destination;
        this.duration = duration;
        this.speed = speed;
        this.price = price;
    }
    //cek status
    public void cS(){
        System.out.println("Your taxi is head to " + destination);
        System.out.println();
    }
    //display estimasi durasi
    public void dED(){
        System.out.println("Estimated duration: " + duration + " minutes");
        System.out.println();
    }
    //display Rute
    public void dR(){
        System.out.println("Route: " + sLocation + " to " + destination);
        System.out.println();
    }
    //pelan pelan pak supiiirrr
    public void slowDown(double speedReduce){
        speed -= speedReduce;
        if (speed < MIN_SPEED)
            speed = MIN_SPEED;
        duration += speedReduce *0.5;
        System.out.println("Pelan - pelan pak supir, kecepatan sekarang: " + speed + " km/h");
        System.out.println();
    }

    public void speedUp(double speedIncrease){
        speed += speedIncrease;
        if (speed > MAX_SPEED)
            speed = MAX_SPEED;
        duration -= speedIncrease *0.5;
        System.out.println("Gas pol pak supir, kecepatan sekarang: " + speed + " km/h");
        System.out.println();
    }

    public void displayInfo(){
        System.out.println("Passenger Name      : " + passengerName);
        System.out.println("Starting Location   : " + sLocation);
        System.out.println("Destination         : " + destination);
        System.out.println("Price               : $" + price);
        System.out.println("final price         : $" + (price + (price * 0.1)));
        System.out.println("-------------------------------\n");
    }
    public void detailInfo(){
        displayInfo();
        System.out.println("Duration    : " + duration + " minutes");
        System.out.println("Speed       : " + speed + " km/h");
        System.out.println("-------------------------------\n");
    }
}
