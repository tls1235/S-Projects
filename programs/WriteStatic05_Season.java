package programs;

import java.util.Scanner;

public class WriteStatic05_Season {
  public static Scanner sc = new Scanner(System.in);

  public static String season(int month) {
    switch (month) {
    case 12:
    case 1:
    case 2:
      return "Winter";
    case 3:
    case 4:
    case 5:
      return "Spring";
    case 6:
    case 7:
    case 8:
      return "Summer";
    case 9:
    case 10:
    case 11:
      return "Autumn";
    default:
      System.out.println("not a valid month");
      return "";
    }
  }
}
