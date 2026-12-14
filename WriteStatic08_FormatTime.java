package programs;

import java.util.Scanner;

public class WriteStatic08_FormatTime {
  public static String formatTime(int seconds) {
    int h = seconds / 3600, m = seconds / 60 % 60, s = seconds % 60;
    String Ss, Sm, Sh;
    if (s < 10) {
      Ss = "0" + s;
    } else {
      Ss = "" + s;
    }
    if (m < 10) {
      Sm = "0" + m;
    } else {
      Sm = "" + m;
    }
    if (h < 10) {
      Sh = "0" + h;
    } else {
      Sh = "" + h;
    }
    return Sh + ":" + Sm + ":" + Ss;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println(formatTime(sc.nextInt()));
    sc.close();
  }
}
