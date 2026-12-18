import java.io.File;
import java.io.FileWriter;

public class JavaIoFileWriter {
  public static void main(String[] args) {
    File directory = new File("FoodStack");
    directory.mkdir();
    File file = new File(directory,"demo.txt");

    try {
      // Create a FileWriter
      FileWriter writer = new FileWriter(file); // way of passing file ie in directory.
      // FileWriter writer = new FileWriter("order.txt");// using direct file.
      // FileWriter(file) :- overrides the presented content
      // FileWriter(file,true):- just append the content, Don't overridden.

      // 1. Write()
      writer.write("Welcome to FoodStack\n");
      writer.write("Learning file writer\n");

      // 2. append()
      writer.append("This text is appended. \n").append("abc");

      // 3. close()
      writer.close();

      System.out.println("Data written successfully.");
    } catch (Exception e) {
      System.out.println("Error: "+ e.getMessage());
    }
  }
}
