package packageaFile;

import org.apache.log4j.Logger;

public abstract class Transport {
    // Поля должны быть protected, чтобы Car и Truck их видели
    protected static final Logger logger = Logger.getLogger(Transport.class);
    protected String model;
    protected double price;
    protected int year;

    public Transport(String model, double price, int year) {
        this.model = model;
        this.price = price;
        this.year = year;
    }

    public String getModel() { return model; }
    public double getPrice() { return price; }
    public int getYear() { return year; }

    public abstract void move();

    @Override
    public String toString() {
        return "Транспорт: " + model + ", Цена: " + price + ", Год: " + year;
    }
}