import java.io.File;
public class Q07_DisplayFileInformation {
  public static void main(String[] args) {
    File file = new File("lab-data.txt");
    System.out.println("Name: " + file.getName());
    System.out.println("Size: " + file.length() + " bytes");
    System.out.println("Readable: " + file.canRead());
    System.out.println("Writable: " + file.canWrite());
  }
}
