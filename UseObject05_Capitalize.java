public class UseObject05_Capitalize {
  public static String capitalize(String word) {
    return word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
  }
}
