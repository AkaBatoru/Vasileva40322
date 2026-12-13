import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Один герой на всё время выполнения программы.
        Hero hero = new Hero(new WalkStrategy());

        System.out.println("Практическая работа № 1");
        System.out.println("Паттерн проектирования Strategy");
        System.out.println("================================");

        while (true) {
            System.out.println("\nВыберите способ перемещения:");
            System.out.println("1. Пешком");
            System.out.println("2. На лошади");
            System.out.println("3. Полётом");
            System.out.println("0. Выход");
            System.out.print("Ваш выбор: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    hero.setStrategy(new WalkStrategy());
                    break;
                case "2":
                    hero.setStrategy(new HorseStrategy());
                    break;
                case "3":
                    hero.setStrategy(new FlyStrategy());
                    break;
                case "0":
                    System.out.println("Программа завершена.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Ошибка: неизвестный пункт меню.");
                    continue;
            }

            System.out.print("Введите начальную точку: ");
            String from = scanner.nextLine().trim();
            System.out.print("Введите конечную точку: ");
            String to = scanner.nextLine().trim();

            if (from.isEmpty() || to.isEmpty()) {
                System.out.println("Ошибка: название точки не может быть пустым.");
                continue;
            }
            System.out.println("\n" + hero.move(from, to));
        }
    }
}
