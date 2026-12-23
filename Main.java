import java.util.Scanner;

public class Main {
  static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    System.out.println("enter a word");
    String word = sc.next();
    String temp = word.substring(word.length() / 2) + word.substring(0, word.length() - word.length() / 2).replace('o', '0').replace('a', '@');
    System.out.println(temp.charAt(temp.length() - 1) + temp.substring(1, temp.length() - 1) + temp.charAt(0));
  }
}
