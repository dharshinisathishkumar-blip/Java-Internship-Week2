class Vehicle{
    void start(){
        System.out.println("Vehicle is starting");
    }
    void stop(){
        System.out.println("Vehicle is stopping");
    }
}
class car extends Vehicle{
    @Override
    void start(){
        System.out.println("Car starts using a key");
    }
}
class Bike extends Vehicle{
    @Override
    void start(){
        System.out.println("Bike starts using a self-start button");
    }
}
public class VehicleDemo{
    public static void main(String[] args){
        Vehicle v=new Vehicle();
        car c=new car();
        Bike b=new Bike();
        System.out.println("---Vehicle---");
        v.start();
        v.stop();
        System.out.println("\n---Car---");
        c.start();
        c.stop();
        System.out.println("\n---Bike---");
        b.start();
        b.stop();
    }
}

