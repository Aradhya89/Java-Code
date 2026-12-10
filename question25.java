// Take 10 integers in an ArrayList and calculate their sum.

import java.util.ArrayList;

class Main{
    public static void main(String[] args){
        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 3; i <= 30; i += 3){
            arr.add(i);
        }
        int sum = 0;
        for (int i = 0 ; i< 10; i++){
            sum += arr.get(i);
        }

        System.out.println("The sum is " + sum);

    }

}