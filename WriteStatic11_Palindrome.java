package programs;

public class WriteStatic11_Palindrome {

  private static int reverse(int original) {
    return original % 10 * 100 + original / 10 % 10 * 10 + original / 100;
  }

  public static boolean isPalindrome(int num) {
    return num == reverse(num);
  }

  public static void main(String[] args) {
  }
}
