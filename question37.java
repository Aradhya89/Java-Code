// Count how many times each element appears
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

class Main{
    public static void main(String[] args){
        ArrayList<Integer> arr = new ArrayList<>(
            Arrays.asList(1, 2, 1, 3, 2, 1)
        );
        HashMap<Integer, Integer> hm = new HashMap<>();

        for(int a : arr){
            if (!hm.containsKey(a)){
                hm.put(a,1);
            }else {
                hm.put(a,hm.get(a)+1);
            }
        }
         
        for (int key :hm.keySet()){
            System.out.printf("%d occured %d times\n",key,hm.get(key));
        }



    }

}
