import java.util.Scanner;

public class WriteStatic13_Quiz {
  public static Scanner sc = new Scanner(System.in);

  // takes two integers as inputs and asks the user to solve the multiplication between them. returns true if the user is correct and false if the user is incorrect
  public static boolean ask(int a, int b) {
    System.out.print(a + " * " + b + " = ");
    if (sc.nextInt() == a * b) {
      System.out.println("Correct");
      return true;
    } else {
      System.out.println("Wrong, the answer is " + a * b);
      return false;
    }
  }

  public static void main(String[] args) {
    int correct=0;
    if (ask(7, 8)){
      correct++;
    }
    if (ask(6, 9)){
      correct++;
    }
    if (ask(12, 12)){
      correct++;
    }
    System.out.println("Score: " +correct+" out of 3");
  }
}
