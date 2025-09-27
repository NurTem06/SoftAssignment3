public class Car implements Vehicle {
    @Override
    public void drive() {
        System.out.println("Car is driving on the road!");
    }

    @Override
    public void honk() {
        System.out.println("Car honks: Beep Beep!");
    }
}