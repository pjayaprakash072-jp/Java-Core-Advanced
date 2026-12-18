import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;

public class JavaIoReader {
  public static void main(String[] args) {
    try {
      
      FileReader reader = new FileReader("order.txt");


      // 1. read character by character.
      int character;
      while((character = reader.read()) != -1){
        System.out.println((char) character);
      }

      // 2. read entire file content.

      String content = Files.readString(Path.of("orders.txt"));

      System.out.println(content);
      reader.close();
    } catch (Exception e) {
      System.out.println("Error: "+ e.getMessage());
    }
  }
}
