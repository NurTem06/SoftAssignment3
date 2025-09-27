public class Bike implements Bicycle {
    @Override
    public void pedal() {
        System.out.println("Bike is pedaling on the road!");
    }

    @Override
    public void ringBell() {
        System.out.println("Bike rings bell: Trin-trin!");
    }
}