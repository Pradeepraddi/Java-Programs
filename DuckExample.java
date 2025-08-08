import java.util.Scanner;

public class DuckExample {
  public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     System.out.println("Enter a Input");
     String input = sc.nextLine();

     if(input.contains("0")){
      System.out.println("duck number");
     }else{
      System.out.println("not a duck number");
     }
     sc.close();

  }
}
