// Find the maximum and minimum elements in an ArrayList.
import java.util.ArrayList;
import java.util.Arrays;

class Main{
    public static void main(String[] args){
        ArrayList<Integer> arr = new ArrayList<>(
            Arrays.asList(0, 5, 2, 8, 1)
        );
        int min = arr.get(0);
        int max = arr.get(0);
        for (int i =0; i < arr.size(); i++){
            if (arr.get(i) > max){
                max = arr.get(i);
            }
            if (arr.get(i) < min){
                min = arr.get(i);
            }

        }
        System.out.printf("The Maximum No is : %d\nThe Minimum No is : %d", max, min);
    }
}