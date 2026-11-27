import java.util.Scanner;

public class Game {
  static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {

    int secretNumber = 763;
    if (check(secretNumber)) {
      if (check(secretNumber)) {
        if (check(secretNumber)) {
          if (check(secretNumber)) {
            if (check(secretNumber)) {
              System.out.println("out of attempts");
            }
          }
        }
      }
    }
  }

  public static boolean check(int secret) {
    int bulls = 0, cows = 0, input;
    if (System.console() != null) {
      System.out.print("enter an integer with 3 digits: ");
    }
    input = sc.nextInt();
    if (input / 100 == secret / 100) {
      bulls++;
    }
    if (input / 10 % 10 == secret / 10 % 10) {
      bulls++;
    }
    if (input % 10 == secret % 10) {
      bulls++;
    }
    if (input % 10 == secret / 10 % 10 || input % 10 == secret / 100) {
      cows++;
    }
    if (input / 10 % 10 == secret % 10 || input / 10 % 10 == secret / 100) {
      cows++;
    }
    if (input / 100 == secret % 10 || input / 100 == secret / 10 % 10) {
      cows++;
    }
    if (bulls == 3) {
      System.out.println("well done");
      return false;
    } else {
      System.out.println("Bull: " + bulls + " Cows: " + cows);
      return true;
    }
  }
}
