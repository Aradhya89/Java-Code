// Calculate the factorial of a number using a loop.
import java.util.Scanner;
class Kuchbhi{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num;

        System.out.print("Enter the Number for Factorial :");
        num = sc.nextInt();

        long factorial = 1;
        for (int i = 1 ; i<=num ; i++){
            factorial *= i;
        }

        System.out.printf("The factorial is : %d", factorial);
        sc.close();
    }

}