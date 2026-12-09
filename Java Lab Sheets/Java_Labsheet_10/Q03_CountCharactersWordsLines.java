import java.io.*;
public class Q03_CountCharactersWordsLines {
  public static void main(String[] args) throws Exception {
    int characters = 0, words = 0, lines = 0;
    try (BufferedReader reader = new BufferedReader(new FileReader("lab-data.txt"))) {
      String line;
      while ((line = reader.readLine()) != null) {
        lines++;
        characters += line.length();
        if (!line.trim().isEmpty()) words += line.trim().split("\\s+").length;
      }
    }
    System.out.println("Characters: " + characters);
    System.out.println("Words: " + words);
    System.out.println("Lines: " + lines);
  }
}
