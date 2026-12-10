//check string is palidrome or not
import java.util.Scanner;
import java.util.Arrays;


class Main{
    public static void main(String[] args){
        String st;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String :");
        st = sc.nextLine();

        int starting = 0;
        int ending = st.length()-1;
        boolean ispalidrome = true;

        while (ending > starting){
            if (st.charAt(starting)!=(st.charAt(ending))){
                ispalidrome = false;
                break;
            }
            starting++;
            ending--;
        }


        System.out.println((ispalidrome)? "Yes It is Palidrome": "No It is not Palidrome");

        sc.close();

    }

}