public class UseObject01_Longer {

  // takes 2 Strings and returns the longer out of the two. in the case of equal lengths, the first takes priority
  public static String longer(String first, String second) {
    if (second.length() > first.length()) {
      return second;
    } else {
      return first;
    }
  }
}
