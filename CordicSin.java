public class CordicSin {
  private static final double PI = 3.14159265358979323846;
  private static final double TWO_PI = 2 * PI;
  private static final int ITERATIONS = 32;
  private static final double[] ANGLES = new double[ITERATIONS]; // atan(2^-i), radians
  private static final double K_INV = 0.6072529350088813; // 1 / 1.6467602581...

  static {
    ANGLES[0] = PI / 4; // atan(1)
    double p = 1.0;
    for (int i = 1; i < ITERATIONS; i++) {
      p /= 2;
      // atan(p) = p - p^3/3 + p^5/5 - ... (converges fast since p <= 0.5)
      double p2 = p * p;
      double term = p;
      double sum = p;
      for (int n = 1; n < 40; n++) {
        term *= -p2;
        sum += term / (2 * n + 1);
      }
      ANGLES[i] = sum;
    }
  }

  /** Sine of an angle in radians, using CORDIC (no Math library). */
  public static double sin(double radians) {
    // Range reduction into [-PI, PI]
    double z = radians - TWO_PI * (long) (radians / TWO_PI);
    if (z > PI)
      z -= TWO_PI;
    else if (z < -PI)
      z += TWO_PI;

    // sin(z) = sin(PI - z) -> shrink into [-PI/2, PI/2]
    if (z > PI / 2)
      z = PI - z;
    else if (z < -PI / 2)
      z = -PI - z;

    double x = K_INV; // becomes cos
    double y = 0.0; // becomes sin
    double pow = 1.0; // 2^-i

    for (int i = 0; i < ITERATIONS; i++) {
      double d = (z >= 0) ? 1 : -1;
      double xNew = x - d * y * pow;
      double yNew = y + d * x * pow;
      x = xNew;
      y = yNew;
      z -= d * ANGLES[i];
      pow /= 2;
    }
    return y;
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
