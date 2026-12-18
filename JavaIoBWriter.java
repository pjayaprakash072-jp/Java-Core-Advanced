import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class JavaIoBWriter {
  public static void main(String[] args) {
    try {
      BufferedWriter writer = new BufferedWriter(new FileWriter("orders.txt"));

      // 1. writing into buffer.
      writer.write("Order Id: 101");
      writer.newLine();

      read();  // just checking. 


      // 2. writing into buffer
      writer.write("Food: Biriyani");
      
      
      read();  // just checking. 
      
      
      // 3. flushing the buffer -> sending to rile
      writer.flush();
      

      read();  // just checking.
      
      
      // 3. writing into buffer
      writer.write("Food: Biriyani");
      
      
      read();  // just checking.
      
      writer.close();
      
      read();  // just checking.
      
      System.out.println("Data written successfully!");
    } catch (Exception e) {
      System.out.println("Error: "+e.getMessage());
    }
  }
  
  static  void read() throws IOException{
    String s = Files.readString(Path.of("orders.txt"));
    System.out.println("Final data in file: "+ (!s.isEmpty() ? s: " No data in file."));
    
  }
}
