package programs;

import java.util.Scanner;

public class WriteStatic06_Middle {
  public static int middle(int a, int b, int c) {
    if (a > b && a < c || a < b && a > c) {
      return a;
    } else if (b > a && b < c || b < a && b > c) {
      return b;
    } else {
      return c;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println(middle(sc.nextInt(), sc.nextInt(), sc.nextInt()));
    sc.close();
  }
}
