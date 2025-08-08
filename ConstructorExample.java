class Customer{
  private int cID;
  private String cName;
  private int cNum;
  
  public Customer(){
    cID= 1;
    cName = "Arun";
    cNum = 99181810;
  }
  public Customer(int cID, String cName, int cNum){
    this();
  }
  public int getcID(){
    return cID;
  }
  public String getcName(){
    return cName;
  }
  public int getcNum(){
    return cNum;
  }
}

public class ConstructorExample {
  public static void main(String[] args) {
    Customer c1 = new Customer(2,"Alex",99659871);
    System.out.println(c1.getcID());
    System.out.println(c1.getcName());
    System.out.println(c1.getcNum());

  }
}
