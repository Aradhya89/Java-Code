import java.util.Scanner;


class Main{
    public static void main(String[] args){
    node head, temp, newnode;
    newnode = new node();
    newnode.item = 10;
    newnode.next = null;
    head = newnode;
    temp= head;
    for (int i =0; i<5; i++){
        newnode = new node();
        newnode.item = i;
        newnode.next = null;
        temp.next = newnode;
        temp = newnode;    
    }
    
    //display
    temp = head;
    while(temp != null){
        System.out.printf("%d ->",temp.item);
        temp= temp.next;
    }
    
    }
};

class node{
    int item;
    node next;
}






