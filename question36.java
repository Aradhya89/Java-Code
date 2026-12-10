// Rotate the elements to the right by k positions

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;

class Main{

    public static void main(String[] args){    
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> arr = new ArrayList<>(
            Arrays.asList(1,2,3,4,5));
        System.out.print("Enter the value of the K :");
        int k = sc.nextInt();
        int element;
        for (int i = 0; i<k; i++){
            element = arr.get(arr.size() -1);
            arr.remove(arr.size() -1);
            arr.add(0,element);
        }

    for (int a : arr){
        System.out.printf("%d, ",a);
    }
    }
}