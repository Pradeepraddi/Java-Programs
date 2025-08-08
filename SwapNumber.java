public class SwapNumber {
  public static void main(String[] args) {
    int a = 5;
    int b = 10;
    System.out.println("before :" +a+ " "+b+ "");
    a = a+b;
    b = a-b;
    a = a-b;
    System.out.println("after : " +a+ " "+b+ " ");

  }
}
