import java.io.*;
public class Q05_CopyOneFileToAnother {
  public static void main(String[] args) throws Exception {
    try (BufferedReader reader = new BufferedReader(new FileReader("lab-data.txt"));
         BufferedWriter writer = new BufferedWriter(new FileWriter("lab-copy.txt"))) {
      String line;
      while ((line = reader.readLine()) != null) { writer.write(line); writer.newLine(); }
    }
    System.out.println("File copied successfully.");
  }
}
