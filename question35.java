import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

class Main{
    public static void main(String[] args){
        ArrayList<Integer> arr1 =  new ArrayList<>(
            Arrays.asList(4,5,3,1,2)
        );

        ArrayList<Integer> arr2 = new ArrayList<>(
            Arrays.asList(9,7,8,6,5,3,2)
        );

        Collections.sort(arr1);
        Collections.sort(arr2);
        ArrayList<Integer> arr3 = new ArrayList<>();
        int ptr1 =0;
        int ptr2 =0;
        while(arr1.size()> ptr1 && ptr2 < arr2.size()){
            if (arr1.get(ptr1)>arr2.get(ptr2)){
                ptr2++;
            }else if (arr1.get(ptr1) == arr2.get(ptr2)){
                arr3.add(arr1.get(ptr1));
                ptr1++;
                ptr2++;
            }else {
                ptr1++;
            }


        }

        for (int a: arr3){
            System.out.printf("%d, ",a);
        }


    }
}