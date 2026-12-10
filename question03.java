// Take an integer as input and determine whether it is even or odd.

import java.util.Scanner;

class Main{
    public static void main(String[] args){
        int num;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number :");
        num = sc.nextInt();

        if (num %2 == 0){
            System.out.println("The Number is Even");
        }else {
            System.out.println("The Number is Odd");
        }
        sc.close();


    }

}