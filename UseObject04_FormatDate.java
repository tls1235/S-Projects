public class UseObject04_FormatDate {
  // recieves a date(String) in YYYY-MM-DD format and returns the date in DD/MM/YYYY format
  public static String formatDate(String date) {
    int firstSeperator = date.indexOf("-");
    int secondSeperator = date.lastIndexOf("-");
    String yyyy = date.substring(0, firstSeperator);
    String mm = date.substring(firstSeperator + 1, secondSeperator);
    String dd = date.substring(secondSeperator + 1);
    return dd + "/" + mm + "/" + yyyy;
  }
}
