package programs;

public class WriteStatic10_LeapYear {
  public static boolean isLeap(int year) {
    return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
  }

  public static void main(String[] args) {
  }
}
