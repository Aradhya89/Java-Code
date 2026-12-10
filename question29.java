// Given an ArrayList of integers, remove all even numbers.

import java.util.ArrayList;
import java.util.Arrays;

class mtlbkuchbhi{
    public static void main(String[] args){
        ArrayList<Integer> arr = new ArrayList<>(
            Arrays.asList(1,2,3,4,5,6,7,8,9)
        );

        int ptr = 0;
        while (ptr < arr.size()){
            if (arr.get(ptr) %2 ==0){
                arr.remove(ptr);
            }else{
                ptr = ptr +1;
            }
        }

        for (int a : arr){
            System.out.printf("%d ,",a);
        }
    }

}