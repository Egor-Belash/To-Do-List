import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Task[] tasks = new Task[10];
        int counter = 0;

        while (true) {
            System.out.println("Выберите действие: ");
            System.out.println("1 - Добавить задачу ");
            System.out.println("2 - Выполнить задачу ");
            System.out.println("3 - Показать задачи ");
            System.out.println("4 - Выйти ");
            System.out.println();
            String n = scanner.next();
            scanner.nextLine(); // очистить буфер

            switch (n) {
                case "1":
                    System.out.println("Укажите задачу, которую нужно добавить: ");
                    String task = scanner.nextLine();
                    counter = addTask(tasks, counter, task);
                    System.out.println("Задача \"" + task + "\" успешно добавлена! \n");
                    break;
                case "2":
                    System.out.println("Укажите индекс задачи, которую хотите отметить как выполненная: ");
                    int index = scanner.nextInt();
                    scanner.nextLine();

                    if (index >= 0 && index < counter && tasks[index] != null) {
                        tasks[index].markAsDone();
                        System.out.println("Задача \"" + tasks[index].title + "\" помечена как выполненная");
                    } else {
                        System.out.println("Неверный индекс задачи! \n");
                    }

                    break;
                case "3":
                    System.out.println("Ваш список задач: ");
                    showTasks(tasks);
                    break;
                case "4":
                    System.out.println("Выход...");
                    System.exit(0);
            }
        }
    }

    public static int addTask(Task[] tasks, int counter, String task) {

        if (counter < tasks.length) {
            Task newTask = new Task();
            newTask.title = task;
            newTask.isDone = false;
            tasks[counter] = newTask;
            counter++;
        } else {
            System.out.println("Список заданий переполнен");
        }
        return counter;
    }

    public static void showTasks(Task[] tasks) {
        for (int i = 0; i < tasks.length; i++) {
            if (tasks[i] != null) {
                System.out.println(i + ". [" + (tasks[i].isDone ? "X" : " ") + "] " + tasks[i].title);
            } else {
                continue;
            }
        }
        System.out.println();
    }

}

class Task {
    String title;
    boolean isDone;

    public void markAsDone() {
        isDone = true;
    }

}
