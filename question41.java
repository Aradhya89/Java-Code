// Create a simple task manager with these operations:
// Add a task
// Remove a task
// Mark a task as completed
// Display pending tasks

import java.util.ArrayList;
import java.util.Scanner;


class Main{
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args){
        int choice;
        TaskManager TM = new TaskManager();

        outer:
        while (true){
        System.out.print("\n1. Add Task\n2. Remove Task\n3. Mark Completed\n4. Display Task\n5. Exit\nEnter Your Choice :");
        choice = sc.nextInt();

        switch (choice){
            case 1:
                TM.addTask();
                break;
            case 2:
                TM.removeTask();
                break;
            case 3:
                TM.markComplete();
                break;
            case 4:
                TM.taskDisplay();
                break;
            case 5:
                break outer;
            default :
                System.out.println("Wrong choice");


        }


        }
    }

}

class TaskManager{
    static ArrayList<Task> tasks= new ArrayList<>(); 

    void addTask(){
        String task;
        System.out.print("\nEnter the Task :");
        Main.sc.nextLine();
        task = Main.sc.nextLine();
        tasks.add(new Task(task));        
    }

    void taskDisplay(){
        int choice;
        System.out.print("\n1. Show all\n2. Show Pending\n3. Show Completed\nEnter your choice :");
        choice = Main.sc.nextInt();

        switch (choice){
            case 1:
                System.out.println("\nTasks  |  Status");
                for (Task a : tasks){    
                    System.out.printf("%d. %s - %s\n",tasks.indexOf(a),a.name , (a.completed)?"Completed":"Not Completed");
                }
                break;

            case 2:
                System.out.println("\nTasks  |  Status");
                for (Task a: tasks){
                    if (!a.completed){
                        System.out.printf("%s - %s\n",a.name ,"Not Completed");
                    }
                }
                break;
            
            case 3: 
                System.out.println("\nTasks  |  Status");
                for (Task a: tasks){
                    if (a.completed){
                        System.out.printf("%s - %s\n",a.name , "Completed");
                    }
                }
                break;

            default:
                System.out.println("wrong choice");
        }
    }

    void markComplete(){
        int index;
        System.out.println("Enter the Task No.:");
        index = Main.sc.nextInt();
        tasks.get(index).complete();
        System.out.println("Task Completed");
    }

    void removeTask(){
        int index;
        System.out.println("Enter the Task No. :");
        index = Main.sc.nextInt();
        tasks.remove(index);
        System.out.println("Task Removed");

    }
}

class Task{
    String name;
    boolean completed;

    Task(String n){
        this.name = n;
        completed= false;
    }

    void complete(){
        this.completed = true;
    }

}