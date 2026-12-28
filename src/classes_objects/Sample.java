package classes_objects;

class Car {
 String color;
 String model;


 void startEngine() {
     System.out.println(model + " engine started");
 }

 void stopEngine() {
     System.out.println(model + " engine stopped");
 }
}

public class Sample {

 public static void main(String[] args) {

     Car myCar = new Car();
     Car anothercar=new Car();
     myCar.color="Red";
     myCar.model="Toyota";
     anothercar.color="black";
     anothercar.model="BMW";

     System.out.println("My car color: " + myCar.color);
     myCar.startEngine();
     myCar.stopEngine();
     System.out.println("Another car color : "+anothercar.color);
     anothercar.startEngine();
 }
}