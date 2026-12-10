// Check whether a given number is prime or not.
import java.util.Scanner;

class Main{
    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter The number: ");
        int num = sc.nextInt();
        boolean isprime = true;
        
        for (int i = 2; i<= num-1; i++){
            if (num %i == 0){
                isprime = false;
            }
        }

        if (isprime){
            System.out.println("No. is Prime");
        }else {
            System.out.println("No. is Not Prime");
        }

        sc.close();
        
    }

}