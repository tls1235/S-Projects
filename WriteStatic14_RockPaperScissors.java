import java.util.Scanner;

public class WriteStatic14_RockPaperScissors {
  public static Scanner sc = new Scanner(System.in);

  // takes two characters representing rock paper or scissors and returns 1 if player 1 wins and returns 2 if player 2 wins. returns 0 if it was a tie and returns -1 if the input was incorrect
  public static boolean beats(char a, char b) {
    return a + 2 == b || a - 3 == b || a + 1 == b;
  }

  public static int winner(char p1, char p2) {
    if (beats(p1, p2)) {
      return 1;
    } else if (beats(p2, p1)) {
      return 2;
    } else if (p1 == p2) {
      return 0;
    } else {
      System.out.println("incorrect input/error");
      return -1;
    }
  }

  public static void main(String[] args) {
  }
}
