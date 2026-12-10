// Reverse the elements without creating another ArrayList.
import java.util.ArrayList;
import java.util.Arrays;

class Main{
    public static void main(String[] args){
        ArrayList<String> arr =new ArrayList<> (
            Arrays.asList("hello","my","name","is","aradhya")
        );
        int xptr = 0;
        int yptr = arr.size()-1;
        String temp; 

        while (xptr<yptr){
            temp= arr.get(xptr);
            arr.set(xptr, arr.get(yptr));
            arr.set(yptr, temp);
            xptr++;
            yptr--;
        }

        for (String a : arr){
            System.out.printf("%s ," ,a );
        }


    }
}