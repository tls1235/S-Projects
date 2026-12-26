public class UseObject06_SplitWord {
  // recieves a String and puts a "-" in the middle of it
  public static String splitWord(String word) {
    int length = word.length();
    String firstHalf = word.substring(0, length / 2);
    String secondHalf = word.substring(length / 2);
    return firstHalf + "-" + secondHalf;
  }
}
