//reverse the string

import java.util.Scanner;

class Main{
    public static void main(String[] args){
        String st;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String :");
        st = sc.nextLine();
        int starting = 0;
        int ending= st.length()-1;

        char[] starr= st.toCharArray();

        while(starting<ending){
            char Temp = starr[starting];
            starr[starting] = starr[ending] ;
            starr[ending] = Temp;
            starting++;
            ending--;
        }

        String revst = new String(starr);
        System.out.printf("reverse string is %s",revst);


    }

}