// Create a parent class Payment with a method pay() .
// Create child classes:
// UPIPayment
// CardPayment
// CashPayment
// Override the pay() method in each class and demonstrate runtime polymorphism using a
// parent-class reference.

class Main{
    public static void main(String[] args){
        Payment ptr;
        ptr = new UPIPayment();
        ptr.pay();
        ptr = new CardPayment();
        ptr.pay();
        ptr = new CashPayment();
        ptr.pay();

    }

}

class Payment{
    void pay(){
        System.out.println("Payment not defined ");
    }
}

class UPIPayment extends Payment{
    @Override
    void pay(){
        System.out.println("Payment done using UPI");
    }
}

// CardPayment
class CardPayment extends Payment{
    @Override
    void pay(){
        System.out.println("Payment done using Card");
    }
}

// CashPayment
class CashPayment extends Payment{
    @Override
    void pay(){
        System.out.println("Payment done using Cash");
    }
}
