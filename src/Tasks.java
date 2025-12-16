import java.util.Scanner;

public class Tasks {
    private static final int MAX = 100;

    private static final String[] tasks = new String[MAX];
    private static final boolean[] done = new boolean[MAX];
    private static int taskCount = 0;

    //----------------Добавление задач---------------------
    public static void addTask(Scanner userInput) {
        if (taskCount >= MAX) {
            System.out.println("Список задач переполнен!");
            return;
        }


        System.out.print("Введите описание задачи: ");
        String text = userInput.nextLine();

        tasks[taskCount] = text;
        done[taskCount] = false;
        taskCount++;

        System.out.println("Задача добавлена!");
    }

    //-------------- Просмотр задач --------------------
    public static void showTasks() {
        if (taskCount == 0) {
            System.out.println("Список задач пуст!");
            return;
        }

        System.out.println("Список задач:");
        for (int i = 0; i < taskCount; i++) {
            String status = done[i] ? "[X]" : "[ ]";
            System.out.println((i + 1) + ". " + status + " " + tasks[i]);
        }
    }

    //-------------------- Удаление задач -----------------------
    public static void deleteTask(Scanner userInput) {

        if (taskCount == 0) {
            System.out.println("Нечего удалять!");
            return;
        }

        // ---------- Проверка: если номер задачи совпадает с тем что в массиве - удаляет ---------------
        System.out.print("Введите номер задачи для удаления: ");
        int number = InputChecker.checkInput(userInput);
        userInput.nextLine(); // добавляет Enter

        int index = number - 1;

        if (index < 0 || index >= taskCount) {
            System.out.println("Неверный номер задачи!");
            return;
        }

        // Удаление из массива
        for (int i = index; i < taskCount - 1; i++) {
            tasks[i] = tasks[i + 1];
            done[i] = done[i + 1];
        }

        taskCount--;

        System.out.println("Задача удалена!");
    }

    //------------- Пометить как "Выполнено" -----------------------
    public static void markAsDone(Scanner userInput) {
        if (taskCount == 0) {
            System.out.println("Нет задач!");
            return;
        }

        System.out.print("Какой номер у задачи, которую вы выполнили?: ");
        int number = InputChecker.checkInput(userInput);
        if (number == -1) return;

        int index = number - 1;

        if (index < 0 || index >= taskCount) {
            System.out.println("Задача не существует!");
            return;
        }

        if (done[index]) {
            System.out.println("Задача УЖЕ помечена!");
            return;
        }

        done[index] = true;
        System.out.println("Успех - задача обновлена!");

    }
}
