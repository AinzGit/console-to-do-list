import java.util.Scanner;

public class ToDoMain {
    private static final int CMD_ADD = 1; // Добавил каждому кейсу название, поскольку так будет легче контролировать
    private static final int  CMD_SHOW = 2; // Поскольку хочу избавиться от магических цифр, так код выглядит более
    private static final int CMD_DELETE = 3;// оптимизированным, им проще управлять
    private static final int CMD_MARK = 4;
    private static final int CMD_EXIT = 0;

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        while (true) {
            MainMenu.printCommands();
            int command = InputChecker.readInt(userInput);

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