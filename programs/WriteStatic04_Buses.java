import java.util.Scanner;

public class WriteStatic04_Buses {
  public static Scanner sc = new Scanner(System.in);
  public static int buses(int students, int capacity){
    int buses = students/capacity;
    if (students- students/capacity*capacity!=0){
      buses++;
    }
    return buses;
  }
  public static void main(String[] args) {
    int students1=sc.nextInt(), students2 = sc.nextInt(), capacity = sc.nextInt();
    System.out.println("students in grade 10: " + students1);
    System.out.println("students in grade 11: " + students2);
    System.out.println("seats in bus: " + capacity);
    System.out.println("buses for grade 10: " + buses(students1, capacity));
    System.out.println("buses for grade 11: " + buses(students2, capacity));
    System.out.println("total buses: " + (buses(students1, capacity)+ buses(students2, capacity)));
  }
}
