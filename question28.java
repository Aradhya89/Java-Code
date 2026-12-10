// Create an ArrayList of names. Replace the name at index 2 with a new name.


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
class Main{
    public static void main(String[] args){
        Scanner scankaro = new Scanner(System.in);

        ArrayList<String> arr = new ArrayList<>(
            Arrays.asList("ram","shyam","kabir","ravi","priya","palak")
        );
        
        for (String a: arr){
            System.out.printf("%s , ",a);
        }
        String name;
        System.out.println("\nEnter the name want to replace with name 2 :");
        name = scankaro.nextLine();

        arr.set(2,name);

        for (String a: arr){
            System.out.printf("%s , ",a);
        }

        scankaro.close();

    }

}