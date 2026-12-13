// Create a Book class with:
// Title,Author,ISBN
// Implement adding, searching, borrowing, and returning books.
// Hint: Use ArrayList<Book> and a boolean field isAvailable .

import java.util.Scanner;
import java.util.ArrayList;

class Main{
    static ArrayList<Book> shelf = new ArrayList<>();

    static void addBook(String title, String Author, int ISBN){
        for (Book a : shelf){
            if (a.ISBN == ISBN){
                System.out.println("Book Already Exist");
                return;
            }
        }
        shelf.add(new Book(title, Author,ISBN));
    }

    static void searchBook(int ISBN){
        for (Book a: shelf){
            if (a.ISBN == ISBN){
                System.out.printf("\nFound Book: %s by %s\nISBN : %d\n%s\n",a.Title, a.Author, a.ISBN, (a.borrowable)?"Avaliable":"Not Available");
                return;
            }
        }
        System.out.println("\nSearch :Book Not Found");
    }

    static void borrowBook(int ISBN){
        //searching the book
        for (Book a: shelf){
            if (a.ISBN == ISBN){
                if (a.borrowable){
                    a.borrowable = false;
                    System.out.printf("Book Borrowed: %s by %s\n",a.Title, a.Author);
                    return;
                } else {
                    System.out.println("Book Already Borrowed");
                    return;
                }
            }
        }
        System.out.println("Book not found");
    }

    static void returnBook(int ISBN){
        for (Book a : shelf){
            if (a.ISBN == ISBN){
                if (!a.borrowable){
                    a.borrowable = true;
                    System.out.printf("Book Returned: %s by %s\n",a.Title, a.Author);
                    return;
                }else {
                    System.out.println("Book not Borrowed ");
                    return;
                }
            }
        }
        System.out.println("Book not found");
    }

    static void displayBook(){
        for (Book a: shelf){
            System.out.printf("%s by %s | ISBN = %d | status : %s\n",a.Title, a.Author,a.ISBN,(a.borrowable)? "Available":"Borrowed");
        }
    }
    

    public static void main(String[] args){
        addBook("Data Structure","Aradhya Sharma",123);
        addBook("Python","Guido Van Rusan", 432);
        addBook("C++","SomeLegend",390);
        addBook("C++","SomeLegend",390);

        displayBook();

        searchBook(432);
        searchBook(234);

        borrowBook(432);

        returnBook(432);
        returnBook(432);

        displayBook();



    }

}


class Book{
    String Title;
    String Author;
    int ISBN;
    boolean borrowable; 

    Book(String x, String y, int z){
        this.Title = x;
        this.Author = y;
        this.ISBN = z;
        this.borrowable = true;
    }
}