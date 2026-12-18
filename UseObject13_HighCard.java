import java.util.Random;

public class UseObject13_HighCard {

  // returns a random integer between 1 and 13
  public static int drawCard() {
    Random rnd = new Random();
    return rnd.nextInt(13) + 1;
  }

  // recieves an integer between 1 and 13 and returns the name of the card as a String
  public static String cardName(int value) {
    switch (value) {
    case 1:
      return "A";
    case 11:
      return "J";
    case 12:
      return "Q";
    case 13:
      return "K";
    default:
      return "" + value;
    }
  }

  public static void main(String[] args) {
    int playerCard = drawCard();
    int computerCard = drawCard();
    System.out.println("Your card: " + cardName(playerCard));
    System.out.println("Computer card: " + cardName(computerCard));
    if (playerCard > computerCard) {
      System.out.println("You win");
    } else if (playerCard < computerCard) {
      System.out.println("Computer wins");
    } else {
      System.out.println("Tie");
    }
  }
}
