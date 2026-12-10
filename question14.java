// Find the second-largest distinct element without sorting the array.

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Number of Element :");
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i<n ; i++){
            System.out.printf("Enter the Element %d :",i);
            arr[i] = sc.nextInt();
        }

        //it will give the minimum value int can be, so all other int datatype will be equal or greater then it
        int largest = Integer.MIN_VALUE;
        int secondlargest = Integer.MIN_VALUE;
        
        for(int a : arr){
            if (largest < a){
                secondlargest = largest;
                largest = a;
            }
            else if (a > secondlargest && a < largest){
                secondlargest = a;
            }
        }

        System.out.printf("Largest Element is : %d\nSecond Largest Element : %d", largest,secondlargest);
        sc.close();
    }

}