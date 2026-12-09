import java.io.FileWriter;
public class Q04_AppendDataToFile {
  public static void main(String[] args) throws Exception {
    try (FileWriter writer = new FileWriter("lab-data.txt", true)) { writer.write("\nJava Lab Sheet 10"); }
    System.out.println("Data appended successfully.");
  }
}
