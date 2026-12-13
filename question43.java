// Create a contact application that stores:
// Name
// Phone number
// Email
// Implement adding, searching by name, updating phone number, and deleting contacts.
import java.util.Scanner;
import java.util.ArrayList;

class Main{
    static ArrayList<contact> book = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);


    static contact finding(String name){
        for (contact a : book){
            if (a.name.equalsIgnoreCase(name)){
                return a;
            }
        }
        return null;
    }

    static void addContact(String name, String no, String email){
        if (finding(name) == null){
            book.add(new contact(name, no, email));}
        else {
            System.out.println("Contact already exist");
        }
    }

    static void deleteContact(String name){
        contact a = finding(name);
        if (a == null){
            System.out.println("Contact Not found");
            return;
        }else {
            System.out.printf("Contact Removed : %s | %s | %s",a.name,a.phoneno,a.email);
            book.remove(a);
        }
    }

    static void updateContact(String name){
        contact a = finding(name);
        if (a == null){
            System.out.println("Contact Not found");
            return;
        }

        System.out.print("\n1. Update Phoneno\n2. Update Email\nEnter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();
        
        switch( choice){
            case 1:
                System.out.print("Enter new Phoneno :");
                String newphone = sc.nextLine();
                a.phoneno = newphone;
                break;

            case 2:
                System.out.print("Enter new Email :");
                a.email = sc.nextLine();
                break;

            default :
                System.out.print("Wrong Choice");
        }
        }
    
    static void displayContact(){
        for (contact a : book){
            System.out.printf("%s | %s | %s\n",a.name,a.phoneno,a.email);
        }
    }

    static void searchContact(String name){
        contact a = finding(name);
        if (a == null){
            System.out.println("Contact Not found");
        }else {
            System.out.printf("Contact Founded : %s | %s | %s",a.name,a.phoneno,a.email);

        }
    }


    public static void main(String[] args){
        outer :
        while(true){
            int choice;
            System.out.println("1. Search Contact\n2. Display Contact\n3. Add Contact\n4. Remove Contact\n5. Modify Contact \n6. Exit\nEnter your choice :");
            choice = sc.nextInt();
            sc.nextLine();

            String name, email, phoneno;

            switch(choice){
                case 1:
                    System.out.print("Enter Name to search :");
                    name = sc.nextLine();
                    searchContact(name);
                    break;

                case 2: 
                    displayContact();
                    break;
                case 3:
                    System.out.print("Enter the Name :");
                    name = sc.nextLine();
                    System.out.print("Enter the Phoneno :");
                    phoneno = sc.nextLine();
                    System.out.print("Enter the Email :");
                    email = sc.nextLine();
                    addContact(name, phoneno,email);
                    break;
                case 4:
                    System.out.print("Enter the Name to Remove :");
                    name = sc.nextLine();
                    deleteContact(name);
                    break;
                case 5:
                    System.out.print("Enter the Name to Edit :");
                    name = sc.nextLine();
                    updateContact(name);
                    break;
                case 6:
                    break outer;
                default :
                    System.out.println("Wrong Choice");
                    
            }
            

        }

    }

}

class contact{
    String name;
    String phoneno;
    String email;

    contact(String x, String y, String z){
        this.name = x;
        this.phoneno = y;
        this.email = z;
    }
}