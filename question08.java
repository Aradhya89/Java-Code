// Reverse a Number

import java.util.Scanner;

class Kuchbhiih{
    public static void main(String[] arsdf){
        Scanner sc = new Scanner(System.in);
        int num;
        int revnum = 0;
        System.out.print("Enter the number here: ");
        num = sc.nextInt();

        while (num != 0){
            revnum = revnum*10 + num%10;
            num = num/10;
        }

        System.out.printf("The reverse no is :%d", revnum);
        sc.close();
    }

}