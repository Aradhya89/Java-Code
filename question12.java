// Find the largest and smallest elements without using sorting.
import java.util.Scanner;

class Main{

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter The Number of Element :");
        int n = sc.nextInt();

        int[] arr = new int[n];

        //taking the array here 

        for (int i = 0 ; i<n ; i++){
            System.out.printf("Enter the Element %d :",i);
            arr[i] = sc.nextInt();
        }
        int min = arr[0];
        int max = arr[0];
        //searching the minimum and maximum
        for (int i =0; i<n ; i++){
            if (min>arr[i]){
                min = arr[i];
            }
            if (max < arr[i]){
                max = arr[i];
            }
        }

        System.out.printf("The Minimum Number is :%d\nThe Maximum Number is :%d",min, max);

        sc.close();


    }

}

