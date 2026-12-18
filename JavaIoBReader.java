import java.io.BufferedReader;
import java.io.FileReader;
import java.util.stream.Collectors;

public class JavaIoBReader {
  public static void main(String[] args) {
    try(BufferedReader reader = new BufferedReader(new FileReader("order.txt"))) {
      

      String content = reader.lines().collect(Collectors.joining("\n"));

      System.out.println(content);
    } catch (Exception e) {
      System.out.println("Error: "+ e.getMessage());
    }
  }
}
