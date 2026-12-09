import java.io.FileWriter;
public class Q01_CreateAndWriteFile {
  public static void main(String[] args) throws Exception {
    try (FileWriter writer = new FileWriter("lab-data.txt")) { writer.write("Vanshika - CU25260088"); }
    System.out.println("File created and data written.");
  }
}
