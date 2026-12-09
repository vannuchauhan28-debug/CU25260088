import java.io.*;
public class Q10_FileBasedEmployeeManagement {
  public static void main(String[] args) throws Exception {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter("employees.txt", true))) {
      writer.write("E101,Vanshika,Developer\n");
    }
    try (BufferedReader reader = new BufferedReader(new FileReader("employees.txt"))) {
      String line;
      while ((line = reader.readLine()) != null) System.out.println(line);
    }
  }
}
