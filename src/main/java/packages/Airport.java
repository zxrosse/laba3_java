package packages;
import java.io.*;
import java.util.*;

public class Airport {
    private List<Aircraft> fleet = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    private final int PWD = 61206;

    public void add(int type) {
        try {
            System.out.print("Модель: "); String m = sc.nextLine();
            System.out.print("Дальность: "); double r = Double.parseDouble(sc.nextLine());
            System.out.print("Грузопод: "); double c = Double.parseDouble(sc.nextLine());
            System.out.print("Год выпуска: "); int y = Integer.parseInt(sc.nextLine());
            System.out.print("Цена: "); double p = Double.parseDouble(sc.nextLine());

            if (type == 1) fleet.add(new Plane(m, r, c, y, p));
            else if (type == 2) fleet.add(new Helicopter(m, r, c, y, p));
            else fleet.add(new Drone(m, r, c, y, p));
        } catch (Exception e) { System.out.println("Ошибка ввода данных."); }
    }

    public void show() {
        if (fleet.isEmpty()) System.out.println("Ангар пуст.");
        for (int i = 0; i < fleet.size(); i++) System.out.println(i + ": " + fleet.get(i));
    }

    public void sortFleet() {
        System.out.println("Сортировать по: [1] Году [2] Цене [3] Модели");
        int field = Integer.parseInt(sc.nextLine());
        System.out.println("Направление: [1] ASC (возр.) [2] DESC (убыв.)");
        int dir = Integer.parseInt(sc.nextLine());

        Comparator<Aircraft> comp;

        switch (field) {
            case 1:
                comp = Comparator.comparingInt(Aircraft::getYear);
                break;
            case 2:
                comp = Comparator.comparingDouble(Aircraft::getPrice);
                break;
            default:
                comp = Comparator.comparing(Aircraft::getModel);
                break;
        }

        if (dir == 2) {
            comp = comp.reversed();
        }

        fleet.sort(comp);
        System.out.println("Флот отсортирован.");
        show();
    }

    public void testAllFlights() {
        for (Aircraft a : fleet) {
            a.checkSystems();
            a.startEngine();
            System.out.println("---");
        }
    }

    public void remove() {
        if (check()) { show(); System.out.print("Индекс для удаления: "); fleet.remove(Integer.parseInt(sc.nextLine())); }
    }

    public void edit() {
        if (check()) { show(); System.out.print("Индекс для правки: "); fleet.get(Integer.parseInt(sc.nextLine())).edit(sc); }
    }

    public void find(String m) {
        fleet.stream().filter(a -> a.getModel().toLowerCase().contains(m.toLowerCase())).forEach(System.out::println);
    }

    public void save() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("data.bin"))) {
            out.writeObject(fleet);
            System.out.println("Данные сохранены.");
        } catch (Exception e) { e.printStackTrace(); }
    }

    public void load() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("data.bin"))) {
            fleet = (List<Aircraft>) in.readObject();
            System.out.println("Данные загружены.");
        } catch (Exception e) { System.out.println("Файл не найден."); }
    }

    private boolean check() {
        System.out.print("Введите пароль администратора: ");
        try { return Integer.parseInt(sc.nextLine()) == PWD; } catch (Exception e) { return false; }
    }
}