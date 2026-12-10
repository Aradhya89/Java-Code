import java.util.Scanner;
//to find the mid element of the string without using the length function
class Main{
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String st;

        //taking input
        System.out.print("Enter the String :");
        st = sc.nextLine();

        char[] starr = st.toCharArray();

        int x = 0;
        int y = 0;
        char midvalue= starr[x];
        char lastvalue = starr[y];

        while (true){
            try{
                midvalue = starr[x];
                lastvalue = starr[y];
                x++;
                y+= 2;
            }catch(ArrayIndexOutOfBoundsException e){
                System.out.println(e.getMessage());

                break;
            }
        }

        System.out.printf("The middle element = %c\n The last element = %c ",midvalue, lastvalue);

        

    }



}