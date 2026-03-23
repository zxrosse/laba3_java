package packages;

public interface Flyable {
    void startEngine();

    default void checkSystems() { // Метод по умолчанию
        System.out.println(" Системы навигации исправны.");
    }
}