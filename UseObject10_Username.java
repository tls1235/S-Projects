import java.util.Scanner;

public class UseObject10_Username {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String first = sc.next(), last = sc.next();
    int year = sc.nextInt();
    System.out.println("First name: " + first);
    System.out.println("Last name: " + last);
    System.out.println("Year of birth: " + year);
    System.out.println("Username: " + username(first, last, year));
    sc.close();
  }

  // recieves the first and last name of a user(String) along with the year of birth(int) and returns a username for the user (String)
  public static String username(String first, String last, int year) {
    String yearAsString = "" + year;
    return (first.charAt(0) + last + yearAsString.substring(yearAsString.length() - 2)).toLowerCase();
  }
}
