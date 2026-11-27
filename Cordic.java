public class Cordic {
  private static final double PI = 3.14159265358979323846;
  private static final double TWO_PI = 2 * PI;

  /** Sine of an angle in radians, using a Taylor series (no Math library). */
  public static double sin(double x) {
    // Range reduction: bring x into [-PI, PI]
    x = x - TWO_PI * (long) (x / TWO_PI);
    if (x > PI)
      x -= TWO_PI;
    else if (x < -PI)
      x += TWO_PI;

    // Use sin(x) = sin(PI - x) to shrink into [-PI/2, PI/2]
    if (x > PI / 2)
      x = PI - x;
    else if (x < -PI / 2)
      x = -PI - x;

    // Taylor series: x - x^3/3! + x^5/5! - ...
    double x2 = x * x;
    double term = x;
    double sum = x;
    for (int n = 1; n <= 10; n++) {
      term *= -x2 / ((2 * n) * (2 * n + 1));
      sum += term;
    }
    return sum;
  }

  /** Same, but takes degrees. */
  public static double sinDeg(double degrees) {
    return sin(degrees * PI / 180.0);
  }

  public static void main(String[] args) {
    double[] tests = { 0, 30, 45, 90, 180, 270, -30, 400 };
    for (double deg : tests) {
      System.out.printf("sin(%6.1f°) = %.10f%n", deg, sinDeg(deg));
    }
  }
}
