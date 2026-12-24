public class UseObject04_FormatDate {
  public static String formatDate(String date) {
    int lastIndexOfSeperator = date.lastIndexOf("-");
    return (date.substring(date.lastIndexOf("-")) + date.substring(date.indexOf("-"), date.lastIndexOf("-")) + date.substring(date.lastIndexOf("-"))).replace('-', '/');
  }
}
