public class UseObject06_SplitWord {
  public static String splitWord(String word) {
    int length = word.length();
    String firstHalf = word.substring(0, length / 2);
    String secondHalf = word.substring(length / 2);
    return firstHalf + "-" + secondHalf;
  }
}
