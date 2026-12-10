// Take n numbers in an array and calculate their sum and average.
import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n;

        System.out.print("Enter The No. of Elements :");
        n = sc.nextInt();

        int[] arr = new int[n];
   

        for (int i = 0; i<n; i++){
            System.out.printf("Enter Element %d :",i);
            arr[i]= sc.nextInt();
        }

        int sum = 0;
        for (int i = 0; i<n; i++){
            sum += arr[i];
        }
        
        System.out.printf("The Sum of Number is : %d\nThe Average is :%d",sum, sum/n );
        sc.close();

    }

}