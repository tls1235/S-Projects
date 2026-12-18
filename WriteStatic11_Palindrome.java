public class WriteStatic11_Palindrome {

  // a private function that takes a 3 digit integer and returns its reversed version EX: 637 -> 736
  private static int reverse(int original) {
    return original % 10 * 100 + original / 10 % 10 * 10 + original / 100;
  }

  public static boolean isPalindrome(int num) {
    return num == reverse(num);
  }

  public static void main(String[] args) {
  }
}
