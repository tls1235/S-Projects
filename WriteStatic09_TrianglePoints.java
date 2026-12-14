package programs;

import java.util.Scanner;

public class WriteStatic09_TrianglePoints {
  public static Scanner sc = new Scanner(System.in);

  public static double distance(double x1, double y1, double x2, double y2) {
    return Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
  }

  public static void main(String[] args) {
    int Ax = sc.nextInt(), Ay = sc.nextInt(), Bx = sc.nextInt(), By = sc.nextInt(), Cx = sc.nextInt(), Cy = sc.nextInt();
    System.out.println("Point A (x y): " + Ax + " " + Ay);
    System.out.println("Point B (x y): " + Bx + " " + By);
    System.out.println("Point C (x y): " + Cx + " " + Cy);
    System.out.println("Triangle: A(" + Ax + ", " + Ay + "), " + "B(" + Bx + ", " + By + "), " + "C(" + Cx + ", " + Cy + ")");
    System.out.println("AB = " + distance(Ax, Ay, Bx, By));
    System.out.println("BC = " + distance(Bx, By, Cx, Cy));
    System.out.println("CA = " + distance(Cx, Cy, Ax, Ay));
    System.out.println("Perimiter = " + (distance(Ax, Ay, Bx, By) + distance(Bx, By, Cx, Cy) + distance(Cx, Cy, Ax, Ay)));
  }
}
