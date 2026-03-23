package packageaFile;

public class Truck extends Transport implements Maintainable {
    private double capacity;

    public Truck(String model, double price, int year, double capacity) {
        super(model, price, year);
        this.capacity = capacity;
    }

    public double getCapacity() { return capacity; }

    @Override
    public void move() {
        System.out.println(getModel() + " перевозит " + capacity + " тонн груза.");
    }

    @Override
    public void performMaintenance() {

        logger.info("Техническое обслуживание для " + model + " выполнено.");
    }
}