import java.util.Scanner;

public class ToDoMain {

    private static final int CMD_ADD = 1;
    private static final int CMD_SHOW = 2;  //заменил магические цифры на названия поскольку так будет легче контролировать логику,
    private static final int  CMD_SHOW = 2; // читаемость, так код выглядит более
    private static final int CMD_DELETE = 3; // оптимизированным, им проще управлять
    private static final int CMD_DELETE = 3;
    private static final int CMD_MARK = 4;
    private static final int CMD_EXIT = 0;

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        while (true) {
            MainMenu.Menu();
            int command = InputChecker.checkInput(userInput);

            switch (command) {
                case CMD_ADD -> Tasks.addTask(userInput);
                case CMD_SHOW -> Tasks.showTasks();
                case CMD_DELETE -> Tasks.deleteTask(userInput);
                case CMD_MARK -> Tasks.markAsDone(userInput);
                case CMD_EXIT -> {
                    System.out.println("Выход из программы.");
                    return;
                }
                default -> System.out.println("Неизвестная команда!");
            }
        }
    }
}
