//Take two numbers and an operator ( + , - , * , / , % ) as input. Perform the operation using a switch statement
import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num1 , num2 , result;
        String oper;

        //taking input
        System.out.print("Enter the number 1 :");
        num1 = sc.nextInt();
        System.out.print("Enter the number 2 :");
        num2 = sc.nextInt();

        System.out.print("Enter Operation (+,-,*,/) :");
        oper = sc.next();

        switch(oper){
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 == 0){
                    System.out.println("Can't divide by 0");
                    return;
                }else{
                    result = num1/num2;
                    break;}
            default : 
                System.out.println("wrong operator");
                return;
        }

        System.out.printf("The result is :%d", result);

        sc.close();
    }

}
