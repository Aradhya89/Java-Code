// Create a Student class containing name, roll number, and marks. Create multiple objects and display their information.

import java.util.Scanner;


public class question16{
    public static void main(String[] args){
        Student s1 = new Student("aradhya", 25, 01);
        s1.display();

        System.out.println("------------------------------------");
        Student s2 = new Student("ayush",40, 10);
        s2.display();

        System.out.println("------------------------------------");

        Student s3 = new Student("Ravi",54, 32);
        s3.display();
    }
}

class Student{
        private String name;
        private int rollno;
        private int marks;
    
        Student(String x, int y , int z){
            this.name = x;
            this.rollno = y;
            this.marks = z;
        }

        void display(){
            System.out.printf("Name : %s\nRollNo : %d\nMarks : %d\n",name, rollno, marks);
        }
}