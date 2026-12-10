// Create a Student class with:
// Name
// Roll number
// Marks
// Store Student objects in an ArrayList and implement:
// Add student
// Display all students
// Search by roll number
// Remove a student
// Find the student with highest marks
import java.util.ArrayList;


public class Main{
    static ArrayList<Student> stuarr = new ArrayList<>();
    public static void main(String[] args){
        add_student("Ram",023,32);
        add_student("Shyam",52,43);
        add_student("Kabir",234,432);
        add_student("Mohan",23,432);
        add_student("ravi",32,23);
        display();
        search(52);
        System.out.println();
        remove(52);
        display();
        System.out.println();
        topper();
    }

    static void add_student(String name,int rollno,int marks){

        Student s1 = new Student(name,rollno,marks);
        stuarr.add(s1);
    }

    static void display(){
        for (Student a: stuarr){
            a.display();
        }
    }

    static void search(int roll){
        for (Student a: stuarr){
            if (a.rollno == roll){
                a.display();
                break;
            }
        }
    }

    static void remove(int roll){
        for (Student a : stuarr){
            if (a.rollno == roll){
                stuarr.remove(stuarr.indexOf(a));
                break;
            }
        }
    }

    static void topper(){
        int highestmark = Integer.MIN_VALUE;
        for (Student a : stuarr){
            if (a.marks > highestmark){
                highestmark = a.marks;
            }
        }
        for (Student a : stuarr){
            if (a.marks == highestmark ){
                a.display();
            }
        }
    }
    
}

class Student{
    String name;
    int rollno, marks;

    Student(String name, int roll, int mark){
        this.name = name;
        this.rollno = roll;
        this.marks = mark;
    }

    void display(){
        System.out.printf("Name: %s  RollNo.: %d  Marks: %d\n",this.name, this.rollno, this.marks);
    }
}