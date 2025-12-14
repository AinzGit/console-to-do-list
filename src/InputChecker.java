import java.util.Scanner;

public class InputChecker {
    public static int readInt(Scanner sc) {
        if (!sc.hasNextInt()) {
            System.out.println("Ошибка: нужно ввести число!");
            sc.nextLine(); // выбросить мусор
            return -1;
        }
        int value = sc.nextInt();
        sc.nextLine(); // нажатие Enter
        return value;
    }
}