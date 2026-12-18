import java.io.File;

public class JavaIoFile {
  public static void main(String[] args) {
    // 1. Create directory if not exists.
    File directory = new File("FoodStack");
    if(directory.mkdir()){
      System.out.println("FoodStack directory is created!");
    }else{
      System.out.println("FoodStack file is already exists.");
    }

    // 2. Check directory
    System.out.println("Directory exists: "+ directory.exists());
    System.out.println("Is Directory: "+ directory.isDirectory());
    System.out.println("Directory Name:" + directory.getName());
    System.out.println("Directory path: "+ directory.getAbsolutePath());

    // 3. Create file inside directory
    File file = new File("demo.txt");

    try {
      if(file.createNewFile()){
        System.out.println("demo.txt file created successfully!");
      }else{
        System.out.println("demo.txt file already present!");
      }


      // 4. File operatons
      System.out.println("file exists: "+ file.exists());
      System.out.println("Is File: "+ file.isFile());
      System.out.println("File Name: "+file.getName());
      System.out.println("File path: "+ file.getAbsolutePath());
      System.out.println("File size : "+ file.length() + " bytes");

      // 5. Delete file
      if(file.delete()){
        System.out.println("demo.txt file deleted successfully!");
      }

      // 6. Delete Directory
      if(directory.delete()){
        System.out.println("Directory deleted successfylly!");
      }
      
    } catch (Exception e) {
      System.out.println("Error: "+ e.getMessage());
    }
  }  
}


