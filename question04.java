// Take three numbers as input and find the largest using conditional statements
import java.util.Scanner;

class Main{
    public static void main(String[] argsss){
        Scanner sc = new Scanner(System.in);
        int n1 , n2 ,n3;

        //taking input
        System.out.print("Enter Three Numbers :");
        n1 = sc.nextInt();
        n2 = sc.nextInt();
        n3 = sc.nextInt();
        
        //checking the largest
        if (n1 > n2 && n1 > n3){
            System.out.printf("%d is the greatest",n1);
        }else if (n2 > n3){
            System.out.printf("%d is the greatest", n2);
        }else {
            System.out.printf("%d is the greatest", n3);
        }
        sc.close();
    }

}