import java.util.Scanner;

public class Cash {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter amount to pay");
    int amountToPay = sc.nextInt();
    if (amountToPay > 10000) {
      System.out.println("Error - amount to pay exceeds 10000");
    } else if (amountToPay <= 0) {
      System.out.println("Error - amount must be positive");
    } else {
      System.out.println("Enter amount paid");
      int amountPaid = sc.nextInt();
      if (amountPaid <= 0) {
        System.out.println("Error - amount must be positive");
      } else if (amountPaid < amountToPay) {
        System.out.println("Error - missing " + (amountToPay - amountPaid));
      } else if (amountToPay == amountPaid) {
        System.out.println("OK - no change");
      } else {
        int change = amountPaid - amountToPay;
        System.out.println("Change is " + change);
        int s200 = change / 200;
        change = change % 200;
        int s100 = change / 100;
        change = change % 100;
        int s50 = change / 50;
        change = change % 50;
        int s20 = change / 20;
        change = change % 20;
        int s10 = change / 10;
        change = change % 10;
        int s5 = change / 5;
        change = change % 5;
        int s1 = change / 1;
        change = change % 1;
        if (s200 != 0) {
          System.out.println("200 - " + s200);
        }
        if (s100 != 0) {
          System.out.println("100 - " + s100);
        }
        if (s50 != 0) {
          System.out.println("50 - " + s50);
        }
        if (s20 != 0) {
          System.out.println("20 - " + s20);
        }
        if (s10 != 0) {
          System.out.println("10 - " + s10);
        }
        if (s5 != 0) {
          System.out.println("5 - " + s5);
        }
        if (s1 != 0) {
          System.out.println("1 - " + s1);
        }
      }
    }
    sc.close();
  }
}
