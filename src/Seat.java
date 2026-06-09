package src;
public class Seat implements Bookable, Cancellable {
  private int id;
  private String seatNumber;
  private String status;
  public Seat(int id, String seatNumber) {
    this.id = id;
    this.seatNumber = seatNumber;
    this.status = "AVAILABLE";
  }
  public int getId() {
    return id;
  }
  public String getSeatNumber() {
    return seatNumber;
  }
  public String getStatus() {
    return status;
  }
  protected void setStatus(String status) {
    this.status = status;
  }
  public void book() throws SeatNotAvailableException {
    if(status.equals("AVAILABLE")) {
      status = "BOOKED";
      System.out.println("Seat " + seatNumber + " has been booked.");
    } else {
      throw new SeatNotAvailableException ("Seat " + seatNumber + " is not available for booking.");
    }
  }
  public void cancel() {
    if(status.equals("BOOKED")) {
      status = "AVAILABLE";
      System.out.println("Seat " + seatNumber + " booking has been cancelled.");
    } else {
      System.out.println("Seat is not booked, cannot cancel.");
    }
  }
}
