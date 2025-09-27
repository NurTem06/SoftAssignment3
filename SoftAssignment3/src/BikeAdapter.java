public class BikeAdapter implements Vehicle {
    private Bicycle bike;

    public BikeAdapter(Bicycle bike) {
        this.bike = bike;
    }

    @Override
    public void drive() {
        bike.pedal();
    }

    @Override
    public void honk() {
        bike.ringBell();
    }
}
