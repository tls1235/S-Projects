public class UseObject05_Capitalize {
  // recieves a String and returns the String with its first character capitalized and the rest turn lowercase
  public static String capitalize(String word) {
    return word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
  }
}
