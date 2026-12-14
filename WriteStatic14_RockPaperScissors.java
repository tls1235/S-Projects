package programs;

import java.util.Scanner;

public class WriteStatic14_RockPaperScissors {
  public static Scanner sc = new Scanner(System.in);

  public static boolean beats(char a, char b) {
    return a + 2 == b || a - 3 == b || a + 1 == b;
  }

  public static int winner(char p1, char p2) {
    if (beats(p1, p2)) {
      return 1;
    } else if (beats(p2, p1)) {
      return 2;
    } else {
      return 0;
    }
  }

  public static void main(String[] args) {
  }
}
