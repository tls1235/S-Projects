import java.util.Random;

public class UseObject09_RandomPin {

  // returns a 4 digit random number where each digit can be 0
  public static String randomPin() {
    Random rnd = new Random();
    return "" + rnd.nextInt(10) + rnd.nextInt(10) + rnd.nextInt(10) + rnd.nextInt(10);
  }
}
