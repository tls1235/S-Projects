public class UseObject11_TimeDiff {
  private static int toMinutes(String time) {
    int indexOfSeperator = time.indexOf(":");
    int minInHours = Integer.parseInt(time.substring(0, indexOfSeperator)) * 60;
    int minInMin = Integer.parseInt(time.substring(indexOfSeperator + 1));
    return minInHours + minInMin;
  }

  public static int minutesBetween(String start, String end) {
    return toMinutes(end) - toMinutes(start);
  }
}
