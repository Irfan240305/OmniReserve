package src;



public class VIPSeat extends Seat {
  private double price;

  public VIPSeat(int id, String seatNumber, double price) {
    super(id,seatNumber);
    this.price=price;
  }
  public double getPrice() {
    return price;
  }

  @Override
  public void book() throws SeatNotAvailableException {
    if(getStatus().equals("AVAILABLE")) {
      setStatus("BOOKED");
      System.out.println("VIP Seat booked at price: " + price);
    } else {
      throw new SeatNotAvailableException("VIP Seat " + getSeatNumber() + " is not available for booking.");
    }
  }
  @Override
  public void cancel() {
    if(getStatus().equals("BOOKED")) {
      setStatus("AVAILABLE");
      System.out.println("VIP Seat booking has been cancelled.");
    } else {
      System.out.println("VIP Seat is not booked, cannot cancel.");
    }
  }
}




