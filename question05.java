// Take a year as input and determine whether it is a leap year.

import java.util.Scanner;

class guukhalo{
    public static void main(String[] args){
        int year;
        boolean isleap = false;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Year :");
        year = sc.nextInt();

        if (year % 400 ==0 ){
            isleap = true;
        }else if (year % 100 ==0){
            isleap = false;
        }else if(year %4 == 0){
            isleap = true;
        }

        if (isleap){System.out.print("Yes leap year");}else
        {System.out.print("No, Not Leap Year");}

        sc.close();
    }


}