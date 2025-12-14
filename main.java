import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a 3-digit number: ");
        int num = sc.nextInt();
        int originalNum = num;
        int reversed = 0;
        
        while(num > 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num = num / 10;
        }
        
        System.out.println("Original Number: " + originalNum);
        System.out.println("Reversed Number: " + reversed);
        
        sc.close();
    }
}
