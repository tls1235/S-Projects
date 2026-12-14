package programs;

public class WriteStatic07_Parking {
  public static int parkingFee(int minutes) {
    int fee = 0;
    if (minutes % 60 != 0) {
      minutes -= 60;
      fee += 10;
      if (minutes < 0) {
        minutes = 0;
      }
    }
    if (minutes % 30 != 0) {
      fee += 6;
    }
    fee += minutes / 30 * 6;
    return Math.min(fee, 50);
  }
}
