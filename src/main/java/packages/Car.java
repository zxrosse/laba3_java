package packageaFile;

// Если интерфейсы Maintainable и Valuatable находятся в этом же пакете,
// дополнительные импорты не нужны.

public class Car extends Transport implements Maintainable, Valuatable {

    public Car(String model, double price, int year) {
        // Вызов конструктора родительского класса Transport
        super(model, price, year);
    }

    @Override
    public void move() {
        // logger и model доступны напрямую, так как они protected в Transport
        logger.info("Автомобиль " + model + " начал движение");
        System.out.println(model + " едет по дороге.");
    }

    @Override
    public void performMaintenance() {
        // Логируем выполнение обслуживания
        logger.info("Техническое обслуживание для " + model + " выполнено.");
        System.out.println("Обслуживание автомобиля " + model + " завершено.");
    }

    @Override
    public double calculateOperatingCost(double distance) {
        // Расчет стоимости эксплуатации
        double cost = distance * 0.15;
        logger.info("Рассчитана стоимость эксплуатации для " + model + ": " + cost);
        return cost;
    }
}