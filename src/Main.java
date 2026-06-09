package src;

import java.sql.SQLException;
public class Main {
  public static void main(String[] args) {
    SeatDAO seatDAO = new SeatDAO();
    try {
      seatDAO.getAllSeats();
      seatDAO.bookSeat(1);
      seatDAO.getAllSeats();
      seatDAO.cancelSeat(1);
      seatDAO.getAllSeats();
      seatDAO.bookSeatWithTransaction(2);
      seatDAO.getAllSeats();
    } catch (SQLException e) {
      System.out.println("Database error: " + e.getMessage());
    }
  }
}

