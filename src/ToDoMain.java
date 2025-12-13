import java.util.Scanner;

public class ToDoMain {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        while (true) {
            MainMenu.printCommands();
            int command = InputChecker.readInt(userInput);

            switch (command) {
                case 1 -> Tasks.addTask(userInput);
                case 2 -> Tasks.showTasks();
                case 3 -> Tasks.deleteTask(userInput);
                case 4 -> Tasks.markAsDone(userInput);
                case 0 -> {
                    System.out.println("Выход из программы.");
                    return;
                }
                default -> System.out.println("Неизвестная команда!");
            }
        }
    }
}