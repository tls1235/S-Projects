public class UseObject08_MaskPhone {
  public static void main(String[] args) {
    System.out.println(maskPhone("0521234567"));
  }
  public static String maskPhone(String phone) {
    String firstHalf = phone.substring(0, 3);
    String secondHalf = phone.substring(6);
    return firstHalf + "-***-" + secondHalf;
  }
}
