// Move all zeros to the end
// Given:
// [0, 1, 0, 3, 12]
// Expected:
// [1, 3, 12, 0, 0]

import java.util.ArrayList;
import java.util.Arrays;

class Main{
    public static void main(String[] args){
        ArrayList<Integer> arr = new ArrayList<>(
            Arrays.asList(0,1,0,3,0 , 0, 22,0,12)
        );
        int temp = arr.size();
        int ptr = 0;
        while(ptr < temp){
            if (arr.get(ptr) == 0){
                arr.remove(ptr);
                arr.add(0);
                temp--;
            }else {
                ptr++;
            }

        }

        for (int a : arr){
            System.out.printf("%d, ",a);
        }
        


    }
}