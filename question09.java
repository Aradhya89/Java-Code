// Check whether a number is a palindrome.
import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Number :");
        int num = sc.nextInt();
        int temp = num;
        int revnum =0;
        //first we reverse the number 
        while(temp != 0){
            revnum = revnum *10 + temp%10;
            temp = temp/10;
        }

        if (revnum == num){
            System.out.println("The Number is Palidrome");
        }else {
            System.out.println("The Number is not Palidrome/");
        }


        sc.close();
    }

}