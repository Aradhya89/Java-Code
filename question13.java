// Reverse an array without creating another array.
import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number of Elements :");
        int n = sc.nextInt();

        int[] arr = new int[n];
    //taking the array input
        for (int i = 0; i<n ; i++){
            System.out.printf("Enter The Element %d :",i);
            arr[i] = sc.nextInt();
        }

    //reversing the array
    int starting = 0;
    int last = n-1;
    int temp;
    while (starting <last){
        temp = arr[starting];
        arr[starting] = arr[last];
        arr[last]=temp;

        last -= 1;
        starting += 1;
    }

    for (int i =0; i<n ; i++){
        System.out.printf("%d ",arr[i]);
    }

        sc.close();

    }
}