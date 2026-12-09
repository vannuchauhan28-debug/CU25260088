import java.io.*;
public class Q06_SearchForWordInFile {
  public static void main(String[] args) throws Exception {
    String search = "Vanshika";
    boolean found = false;
    try (BufferedReader reader = new BufferedReader(new FileReader("lab-data.txt"))) {
      String line;
      while ((line = reader.readLine()) != null) if (line.contains(search)) found = true;
    }
    System.out.println(found ? "Word found: " + search : "Word not found");
  }
}
