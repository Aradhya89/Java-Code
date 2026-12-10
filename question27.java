// Take a number from the user and check whether it exists in the ArrayList.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7));

        int element;
        System.out.print("Enter the Element want to check :");
        element = sc.nextInt();

        if (arr.contains(element)){
            System.out.println("Yes it contain");
        }
        else {System.out.println("No it doesn't contain");
        }


    }


}