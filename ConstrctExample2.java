class Consumer{
  private String name;
  private int phNo;
  private int bal;

  public Consumer(){
    name = "Pradeep";
    phNo = 91234567;
    bal = 10000;
  }
  public Consumer(String name, int phNo, int bal){
    this();
    this.name=name;
    this.phNo=phNo;
    this.bal=bal;
  }
  public String getname(){
    return name;
  }
  public int getphNo(){
    return phNo;
  }
  public int getbal(){
    return bal;
  }
}



public class ConstrctExample2 {
  public static void main(String[] args) {
    Consumer c1 = new Consumer("Raddi", 98745612,15000);
    System.out.println(c1.getname());
    System.out.println(c1.getphNo());
    System.out.println(c1.getbal());
  }
}
