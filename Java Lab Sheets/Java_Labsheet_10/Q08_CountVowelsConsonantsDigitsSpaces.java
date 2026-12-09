import java.io.*;
public class Q08_CountVowelsConsonantsDigitsSpaces {
  public static void main(String[] args) throws Exception {
    int vowels = 0, consonants = 0, digits = 0, spaces = 0;
    try (BufferedReader reader = new BufferedReader(new FileReader("lab-data.txt"))) {
      int ch;
      while ((ch = reader.read()) != -1) {
        char c = Character.toLowerCase((char) ch);
        if (c >= 'a' && c <= 'z') { if ("aeiou".indexOf(c) >= 0) vowels++; else consonants++; }
        else if (Character.isDigit(c)) digits++;
        else if (Character.isWhitespace(c)) spaces++;
      }
    }
    System.out.println("Vowels: " + vowels + ", Consonants: " + consonants + ", Digits: " + digits + ", Spaces: " + spaces);
  }
}
