// Given:
// [10, 20, 10, 30, 20, 40]
// Expected output:
// [10, 20, 30, 40]


import java.util.LinkedHashSet;
import java.util.Arrays;
class Main{
    public static void main(String[] args){
        LinkedHashSet <Integer> set= new LinkedHashSet<>(
            Arrays.asList(10,20,10,30,20,40)
        );

        for (int a : set){
            System.out.printf("%d ,",a);
        }


    }
}