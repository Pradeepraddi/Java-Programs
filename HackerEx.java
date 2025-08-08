class Account{
  public int accNum = 12344;
  public int pin = 1990;
}
class Hacker extends Account{
  void disp(){
    System.out.println(accNum);
    System.out.println(pin);
  }
  void changeData(){
    accNum =15698;
    pin = 1254;
  }
}

public class HackerEx {
  public static void main(String[] args) {
    Hacker h1 = new Hacker();
    
    h1.changeData();
    

  }
  
}
