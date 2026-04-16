public class Vehichle {
    void display() {
        System.out.println("This is a vehicle.");
    }

    public static void main(String[] arg){
        Car c = new Car();
        c.display();
    }
}

class Car extends Vehichle {
    void display() {
        System.out.println("This is a car.");
    }
}

class fuel extends Vehichle {
    void display() {
        System.out.println("This is a fuel.");
    }
}

class battery extends Vehichle {
    void display() {
        System.out.println("This is a battery.");
    }
}

class petrol extends Vehichle {
    void display() {
        System.out.println("This is a petrol.");
    }
}