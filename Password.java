import java.util.Scanner;

public class Password {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter a word");
    String str = sc.next();
    String password = encryptPassword(str);
    System.out.println("the password is: " + password);
    System.out.println("the original word was: " + decryptPassword(password));
    sc.close();
  }

  /**
   * creates a password based on a string
   * 
   * @param word is the word to be turned into a string
   * @return an encrypted password based on the word
   */
  public static String encryptPassword(String word) {
    int length = word.length();
    String password = switchHalves(word, length);
    password = switchFirstAndLastChars(password, length);
    password = replaceChars(password);
    return password;
  }

  /**
   * recovers a password to the original word
   * 
   * @param password is the password to be turned bach into a word
   * @return the word that was used for the password
   */
  public static String decryptPassword(String password) {
    int length = password.length();
    String word = replaceCharsBack(password);
    word = switchFirstAndLastChars(word, length);
    if (length%2!=0){
      length++;
    }
    return switchHalves(word, length);
  }

  /**
   * 
   * @param word   is a String
   * @param length is the length of the String (int)
   * @return the String with is halves switched
   */
  public static String switchHalves(String word, int length) {
    return word.substring(length / 2) + word.substring(0, length / 2);
  }

  /**
   * 
   * @param word   is a String
   * @param length is the length of the String (int)
   * @return
   */
  public static String switchFirstAndLastChars(String word, int length) {
    return word.charAt(length - 1) + word.substring(1, length - 1) + word.charAt(0);
  }

  /**
   * 
   * @param word is a string
   * @return the String with o and a switched with 0 and @ respectively
   */
  public static String replaceChars(String word) {
    return word.replace('o', '0').replace('a', '@');
  }

  /**
   * 
   * @param word is a string
   * @return the String with 0 and @ switched with o and a respectively
   */
  public static String replaceCharsBack(String word) {
    return word.replace('0', 'o').replace('@', 'a');
  }
}
