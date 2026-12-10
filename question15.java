// Create separate methods for addition, subtraction, multiplication, and division.

import java.util.Scanner;

class Main{

    static int add(int x,int y){
        return x + y;
    }

    static int minus(int x,int y){
        return x-y;
    }
    
    static int multi(int x,int y){
        return x*y;
    }

    static int div(int x,int y){
        return x/y;
    } 

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n1, n2;

        System.out.print("Enter the Two Numbers :");
        n1 = sc.nextInt();
        n2 = sc.nextInt();

        char oper;
        System.out.print("Enter the Operator :");
        oper = sc.next().charAt(0);

        switch(oper){
            case '+':
                System.out.printf("The sum is %d",add(n1,n2));
                break;
            case '-';
                System.out.printf("The sub is %d",minus(n1,n2));
                break;
            case '*':
                System.out.printf("The Mul is %d", multi(n1,n2));
                break;
            case '/':
                if (n2 != 0){
                    System.out.printf("The Div is %d", div(n1,n2));}
                else{
                    System.out.print("Number Cant be divided by 0");
                }
                break;
            default:
                System.out.printf("Wrong Operator");

        }
        sc.close();
    }

}