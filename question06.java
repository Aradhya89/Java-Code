// Print the multiplication table of a number entered by the user
import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num;

        System.out.print("Enter the Table Number :");
        num = sc.nextInt();

        //printing the table

        for(int i = 1; i <= 10; i++){
            System.out.printf("%d x %d = %d\n",num, i, num*i);

        }


        sc.close();
    }
}