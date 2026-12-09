import java.io.BufferedReader;
import java.io.FileReader;
public class Q02_ReadDataFromFile {
  public static void main(String[] args) throws Exception {
    try (BufferedReader reader = new BufferedReader(new FileReader("lab-data.txt"))) {
      String line;
      while ((line = reader.readLine()) != null) System.out.println(line);
    }
  }
}
