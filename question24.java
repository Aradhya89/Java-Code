import java.util.ArrayList;
// Create an ArrayList of integers. Insert 5 numbers and display all elements.

class Main{
    public static void main(String[] args){
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(10);
        arr.add(20);
        arr.add(30);
        arr.add(40);
        arr.add(50);

        for (int i = 0; i < 5; i++){
            System.out.println("The Element" + i + " is " + arr.get(i));
        }

    }
    
}