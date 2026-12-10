//Take the user's name, age, and college name as input and print them in a formatted sentence
import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name , college_name;
        int age;

        //taking user input:
        System.out.print("Enter your Name :");
        name = sc.nextLine();
        
        System.out.print("Enter your Age :");
        age = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter your College Name :");
        college_name = sc.nextLine();


        //printing output:
        System.out.printf("Your Name is :%s\nYour Age is : %d\nYour College Name :%s",name,age,college_name);
        sc.close();
    }

}