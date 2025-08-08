

class Parent{
  public void fun(){
    System.out.println("Parent Fun");
  }
}
  class child extends Parent{
    public void fun(){
      System.out.println("child fun");
    }
  }



public class MethOverideExample {
  public static void main(String[] args) {
    child  c = new child();
    c.fun();
    
    
  }
}
