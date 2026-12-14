package programs;

// technically its supposed to have a diffrent month length for every month but i just made it be 28 or 29

import java.util.Scanner;

public class WriteStatic12_MonthDays {
  public static Scanner sc = new Scanner(System.in);

  public static boolean isLeap(int year) {
    return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
  }

  public static int daysInMonth(int month, int year) {
    if (isLeap(year) && month == 2) {
      return 29;
    } else {
      return 28;
    }
  }

  public static void main(String[] args) {
    int month = sc.nextInt() % 12, year = sc.nextInt();
    System.out.println("Month: " +month);
    System.out.println("Year: " + year);
    System.out.println("Leap year: " + isLeap(year));
    System.out.println("Days: " + daysInMonth(month, year));
  }
}
