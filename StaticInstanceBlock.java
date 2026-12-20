
class StaticInstanceBlock{
  public static void main(String[] args) throws ClassNotFoundException {
    

    Class.forName("Demo");    // loading the dlass file.

    new Demo();               // creating object.
  }
}



class Demo{

  // 1. static block
  static {
    System.out.println("This is static block, executed when class is loaded.");
  }


  // 2. instance initialization block
  {
    System.out.println("This is instance block, executed when object is created.");
  }
}

