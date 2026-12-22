
class Animal{

  // parent class method.
  void sound(){
    System.out.println("Animal sound!");
  }
}


class Cat extends Animal{
  @Override // tells the compiler that we are overriding the parent method, if this method is not there itn parent, we will get compile time error.
  void sound(){
    System.out.println("Cat Meow....");
  }
}
public class OverrideAnnotaion {
  public static void main(String[] args) {
    Animal a = new Cat();
    a.sound();
  }
}
