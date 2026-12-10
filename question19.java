// Create a parent class Vehicle and child classes Car and Bike .
// Each child class should have its own method to display its characteristics.:

class Main{

    public static void main(String[] args){

        Car Car1  = new Car();
        Car1.Start();
        Car1.average();
        Car1.Stop();
        System.out.println("==============================");

        Bike Bike1 = new Bike();
        Bike1.Start();
        Bike1.average();
        Bike1.Stop();

    }


}

class Vehicle{
    void Start(){
        System.out.println("Engine Start");
    }
    void Stop(){
        System.out.println("Engine Stoped");
    }
}

class Car extends Vehicle{

    void average(){
        System.out.println("Average = 15km/l");
    }
}

class Bike extends Vehicle{
    void average(){
        System.out.println("Average = 60km/l");
    }
}


