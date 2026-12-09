import java.io.IOException;
public class Q07_UsingThrows {
  static void readValue() throws IOException { throw new IOException("Input/output problem"); }
  public static void main(String[] args) {
    try { readValue(); } catch (IOException e) { System.out.println(e.getMessage()); }
  }
}
