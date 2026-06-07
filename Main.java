import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TaskManager manager = new TaskManager();

        // Load saved tasks when program starts
        manager.loadTasks();

        int choice;

        do {

            System.out.println("\n===== TASK TRACKER =====");

            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Done");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {

                case 1:

                    System.out.print("Enter Task: ");

                    String taskName = sc.nextLine();

                    int id = (int)(Math.random() * 1000);

                    manager.addTask(
                            new Task(
                                    id,
                                    taskName,
                                    "Todo"
                            )
                    );

                    manager.saveTasks();

                    System.out.println("Task Added!");

                    break;

                case 2:

                    manager.listTasks();

                    break;

                case 3:

                    System.out.print("Enter Task ID: ");

                    int doneId = sc.nextInt();

                    manager.markDone(doneId);

                    manager.saveTasks();

                    break;

                case 4:

                    System.out.print("Enter Task ID: ");

                    int deleteId = sc.nextInt();

                    manager.deleteTask(deleteId);

                    manager.saveTasks();

                    break;

                case 5:

                    System.out.println("Goodbye!");

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while(choice != 5);

        sc.close();
    }
}