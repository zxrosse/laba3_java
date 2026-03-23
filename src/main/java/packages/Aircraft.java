package packages;
import java.io.Serializable;
import java.util.Scanner;

public abstract class Aircraft implements Serializable, Flyable {
    protected String model;
    protected double range, capacity, price; // Добавлено поле price
    protected int year;

    public Aircraft(String model, double range, double capacity, int year, double price) {
        this.model = model;
        this.range = range;
        this.capacity = capacity;
        this.year = year;
        this.price = price;
    }

    public String getModel() { return model; }
    public double getRange() { return range; }
    public int getYear() { return year; }
    public double getPrice() { return price; }

    public void edit(Scanner sc) {
        System.out.print("Новая дальность: "); this.range = Double.parseDouble(sc.nextLine());
        System.out.print("Новая грузоподъемность: "); this.capacity = Double.parseDouble(sc.nextLine());
        System.out.print("Новая цена: "); this.price = Double.parseDouble(sc.nextLine());
    }

    @Override
    public String toString() {
        return String.format("[%s] %s, Дальность: %.1f, Год: %d, Цена: %.2f",
                getClass().getSimpleName(), model, range, year, price);
    }
}