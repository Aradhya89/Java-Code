// Merge two ArrayLists
// Given two lists:
// [1, 3, 5, 7]
// [2, 4, 6, 8]
// Merge them into one sorted ArrayList.

import java.util.*;

class Main{
    public static void main(String[] args){
        ArrayList<Integer> arr1 = new ArrayList<>(
            Arrays.asList(1,3,5,7,45)
        );

        ArrayList<Integer> arr2 = new ArrayList<>(
            Arrays.asList(2,4,6,8,22,33,44,55)
        );

        ArrayList<Integer> arr3 = new ArrayList<>();


        int ptr1 = 0;
        int ptr2 = 0;

        while (ptr1< arr1.size()&& ptr2< arr2.size()){
            if (arr1.get(ptr1)< arr2.get (ptr2)) {
                arr3.add(arr1.get(ptr1));
                ptr1 += 1;
            }
            else {
                arr3.add(arr2.get(ptr2));
                ptr2 += 1;
            }
        }
        
        while( ptr1 != arr1.size() || ptr2 != arr2.size()){
        if(ptr1 == arr1.size()){
            arr3.add(arr2.get(ptr2));
            ptr2++;            
        }else if (ptr2 == arr2.size()){
            arr3.add(arr1.get(ptr1));
            ptr1++;
        }}

        for (int a : arr3){
            System.out.printf("%d, ",a);
        }

    }

}