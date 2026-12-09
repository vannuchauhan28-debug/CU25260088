import java.io.*;
import java.util.Scanner;
public class Q09_StudentRecordFile {
  public static void main(String[] args) throws Exception {
    Scanner input = new Scanner(System.in);
    try (FileWriter writer = new FileWriter("students.txt", true)) {
      System.out.print("Enter roll number: "); String roll = input.nextLine();
      System.out.print("Enter name: "); String name = input.nextLine();
      writer.write(roll + "," + name + "\n");
    }
    System.out.println("Student record saved.");
  }
}
