import java.util.ArrayList;
import java.util.List;

public class Main {
  public static void main(String[] args) {
  }
}

class Mission {
  int[] position;
  int difficulty;
  int points;
  Arm arm;
  String name;

  public Mission(String name, int x, int y, int points, int difficulty, Arm arm) {
    position = new int[] { x, y };
    this.difficulty = difficulty;
    this.name = name;
    this.points = points;
    this.arm = arm;
  }

  // Type 0 arms always work. A type 1 / -1 arm only works if no other
  // arm of that type is already in use.
  private static boolean compatible(Arm arm, Arm armPlus, Arm armMinus) {
    if (arm.type == 1)
      return armPlus == null || armPlus == arm;
    if (arm.type == -1)
      return armMinus == null || armMinus == arm;
    return true;
  }

  // starter may be null. If given, it is done first.
  public static List<Mission> calculate(Mission[] missions, Mission starter) {
    Mission[] remaining = missions.clone();
    List<Mission> order = new ArrayList<>();
    int[] currentPosition = { 0, 0 };
    Arm armLeft = null; // the type -1 arm in use
    Arm armRight = null; // the type 1 arm in use

    for (int i = 0; i < remaining.length; i++) {
      Mission best = null;
      int bestIndex = -1;
      double highestWorth = 0;
      double bestDistance = 0;

      for (int j = 0; j < remaining.length; j++) {
        Mission mission = remaining[j];
        if (mission == null)
          continue;
        if (i == 0 && starter != null && mission != starter)
          continue;
        if (!compatible(mission.arm, armRight, armLeft))
          continue;

        double distance = Math.hypot(mission.position[0] - currentPosition[0], mission.position[1] - currentPosition[1]);
        double worth = mission.points / (distance + mission.difficulty * 10);

        if (best == null || worth > highestWorth) {
          best = mission;
          bestIndex = j;
          highestWorth = worth;
          bestDistance = distance;
        }
      }

      if (best == null) {
        System.out.println("no remaining mission works with the current arms");
        break;
      }

      remaining[bestIndex] = null;
      if (best.arm.type == 1)
        armRight = best.arm;
      if (best.arm.type == -1)
        armLeft = best.arm;

      order.add(best);
      System.out.println("the next mission will be: " + best.name + " which gives " + best.points + " and is " + bestDistance + "mm away, and it is also at (" + best.position[0] + "," + best.position[1] + ")");
      currentPosition = best.position;
    }
    return order;
  }
}

class Arm {
  int type;

  public Arm(int type) {
    this.type = type;
  }
}
