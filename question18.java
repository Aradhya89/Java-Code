// Create a Rectangle class with length and width. Use a constructor to initialize them and create methods to calculate area and perimeter.

public class Main{
    public static void main(String[] args){
        Rectangle rect1 = new Rectangle(150,250);
        rect1.Area();
        rect1.Perimeter();

        System.out.println("==========================================================");

        Rectangle rect2 = new Rectangle(100,100);
        rect2.Area();
        rect2.Perimeter();
    }

}

class Rectangle{
    private int length;
    private int width;

    Rectangle(int x, int y){
        this.length = x;
        this.width = y;
    }

    void Area(){
        int area = this.length * this.width;
        System.out.println("The Area of Rectangle is "+ area);
    }

    void Perimeter(){
        int perimeter = 2 * (this.length + this.width);
        System.out.println("The Perimeter of Rectangle is " + perimeter);
    }
}

