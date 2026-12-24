public class UseObject02_SameEnds {

  public static boolean sameEnds(String word) {
    if (word.charAt(0) == word.charAt(word.length() - 1)) {
      return true;
    } else {
      return false;
    }
  }
}
