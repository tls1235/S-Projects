public class UseObject02_SameEnds {

  // recieves a String and returns true if the String starts and ends with the same character
  public static boolean sameEnds(String word) {
    if (word.charAt(0) == word.charAt(word.length() - 1)) {
      return true;
    } else {
      return false;
    }
  }
}
