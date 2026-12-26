public class UseObject07_Extension {
  // recieves a String representing a file name and returns the extension of the file
  public static String extension(String fileName) {
    return fileName.substring(fileName.lastIndexOf("."));
  }
}
