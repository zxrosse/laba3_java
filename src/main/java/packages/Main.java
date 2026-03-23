package packages;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Airport ap = new Airport();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("[1] Добавить Самолет");
            System.out.println("[2] Добавить Вертолет");
            System.out.println("[3] Добавить Дрон");
            System.out.println("[4] Показать весь ангар");
            System.out.println("[5] Удалить (Admin)");
            System.out.println("[6] Редактировать (Admin)");
            System.out.println("[7] Поиск по модели");
            System.out.println("[8] Файлы (Сохранить/Загрузить)");
            System.out.println("[9] Сортировка");
            System.out.println("[10] Тест полетов)");
            System.out.println("[0] Выход");
            System.out.print("Ваш выбор: ");

            String input = sc.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (Exception e) {
                continue;
            }

            if (choice == 0) break;

            switch (choice) {
                case 1:
                case 2:
                case 3:
                    ap.add(choice);
                    break;
                case 4:
                    ap.show();
                    break;
                case 5:
                    ap.remove();
                    break;
                case 6:
                    ap.edit();
                    break;
                case 7:
                    System.out.print("Поиск: ");
                    ap.find(sc.nextLine());
                    break;
                case 8:
                    System.out.print("1-Save, 2-Load: ");
                    String op = sc.nextLine();
                    if (op.equals("1")) ap.save();
                    else if (op.equals("2")) ap.load();
                    break;
                case 9:
                    ap.sortFleet();
                    break;
                case 10:
                    ap.testAllFlights();
                    break;
                default:
                    System.out.println("Неверный пункт.");
                    break;
            }
        }
        sc.close();
    }
}