public class UseObject11_TimeDiff {
  // recieves the time in HH:MM format (String) and returns the time that passed from midnight to that point (int)
  private static int toMinutes(String time) {
    int indexOfSeperator = time.indexOf(":");
    int minInHours = Integer.parseInt(time.substring(0, indexOfSeperator)) * 60;
    int minInMin = Integer.parseInt(time.substring(indexOfSeperator + 1));
    return minInHours + minInMin;
  }

  // recieves two timestamps in HH:MM format (String) and returns the time between them in minutes (int)
  public static int minutesBetween(String start, String end) {
    return toMinutes(end) - toMinutes(start);
  }
}
