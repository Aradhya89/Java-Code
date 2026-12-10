// Sort an ArrayList in ascending and descending order.
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
class Main{
    public static void main(String[] args){
        
        ArrayList<Integer> arr = new ArrayList<>(
            Arrays.asList(12,4,23,25,63,412,43)
        );

        Collections.sort(arr);

        for (int a : arr){
            System.out.printf("%d, ",a);
        }

        System.out.println();

    }
}