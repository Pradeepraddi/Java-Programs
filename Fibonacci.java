import java.util.Scanner;
public class Fibonacci {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("terms");
    int number = 8;
    int a  = 0, b = 1, c;
    System.out.println("series is");
    for(int i = 0;i<=number;i++){
      System.out.println(a + " ");
      c = b+a;
      a = b;
      b = c;
    }
    sc.close();

  }
}