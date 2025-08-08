
  import java.util.Scanner;

public class PartyRating {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int tea = scanner.nextInt();
        int candy = scanner.nextInt();
        
        int result;

        if (tea < 5 || candy < 5) {
            result = 0; 
        } else if (tea >= 2 * candy || candy >= 2 * tea) {
            result = 2; 
        } else {
            result = 1; 
        }

        System.out.println(result);
        
        scanner.close();
    }
}

