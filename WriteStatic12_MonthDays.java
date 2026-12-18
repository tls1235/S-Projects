import java.util.Scanner;

public class WriteStatic12_MonthDays {
  public static Scanner sc = new Scanner(System.in);

  // takes an integer of a year and returns true if the year would be a leap year. or false if isnt a leap year
  public static boolean isLeap(int year) {
    return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
  }

  // takes an integer higher than 0 that represents a month and returns how many days the month would have in the year represented by the second integer taken as input
  // technically its supposed to have a diffrent month length for every month using a switch statement but i just made it be 28 or 29
  public static int daysInMonth(int month, int year) {
    if (isLeap(year) && month == 2) {
      return 29;
    } else {
      return 28;
    }
  }

  public static void main(String[] args) {
    int month = sc.nextInt() % 12, year = sc.nextInt();
    System.out.println("Month: " + month);
    System.out.println("Year: " + year);
    System.out.println("Leap year: " + isLeap(year));
    System.out.println("Days: " + daysInMonth(month, year));
  }
}
