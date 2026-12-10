// Find the second-largest distinct number

import java.util.ArrayList;
import java.util.Arrays;
class Main{
    public static void main(String[] args){
        ArrayList<Integer> arr = new ArrayList<>(
            Arrays.asList(-10,-20,-5)
        );

        int lowest = arr.get(0);
        Integer secondlowest= null;

        for (int a: arr){
            if (a < lowest){
                secondlowest = lowest;
                lowest = a;
            }else if (a != lowest && (secondlowest == null ||a < secondlowest  )  ){
                secondlowest = a;
            }
        }

        System.out.printf("Lowest Number : %d\nSecond Lowest No. :%d",lowest, secondlowest);

    }

}