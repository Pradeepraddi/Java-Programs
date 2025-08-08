import java.util.Scanner;

public class Greatest3Num {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in); // read input 

    System.out.println("Enter a first number"); // enter 1st num
    int a = sc.nextInt();                         //it will initilize the num to a
    System.out.println("Enter a second number");
    int b = sc.nextInt();
    System.out.println("Enter a third number");
    int c = sc.nextInt();

    int bigNum;           //for compared result stored in bigNum.

    if(a>b && a>c){       //comparison of a to b and c
      bigNum = a;         // if a greater than b and c bignum = a;
    }else if(b>a && b>c){ // comparison of b between a and c;
      bigNum = b;         // if b greater than a and c , big num = b;
    }else{                // if both conditions wrong 
      bigNum = c;         // else bignum = c;
    }
    System.out.println("Greatest number is:" +bigNum); //print gratest among all
    sc.close();      // close the input reader
  }
}
