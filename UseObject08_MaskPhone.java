public class UseObject08_MaskPhone {
  // recieves a String representing a phone number (xxxxxxxxxx) and returns a censored version (xxx-***-xxxx)
  public static String maskPhone(String phone) {
    String firstHalf = phone.substring(0, 3);
    String secondHalf = phone.substring(6);
    return firstHalf + "-***-" + secondHalf;
  }
}
