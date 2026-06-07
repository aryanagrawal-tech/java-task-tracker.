import java.util.ArrayList;
import java.io.*;

public class TaskManager {

    private ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(Task task) {
        tasks.add(task);
    }

    public void listTasks() {

        if(tasks.isEmpty()) {
            System.out.println("No Tasks Found!");
            return;
        }

        for(Task task : tasks) {
            System.out.println(
                    "ID: " + task.getId() +
                    " | Task: " + task.getDescription() +
                    " | Status: " + task.getStatus()
            );
        }
    }

    public void markDone(int id) {

        for(Task task : tasks) {

            if(task.getId() == id) {

                task.setStatus("Done");

                System.out.println("Task Marked Done!");

                return;
            }
        }

        System.out.println("Task Not Found!");
    }

    public void deleteTask(int id) {

        boolean removed =
                tasks.removeIf(task -> task.getId() == id);

        if(removed) {
            System.out.println("Task Deleted!");
        } else {
            System.out.println("Task Not Found!");
        }
    }

    public void saveTasks() {

        try(BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter("tasks.txt"))) {

            for(Task task : tasks) {

                writer.write(task.toString());

                writer.newLine();
            }

        } catch(IOException e) {

            System.out.println(
                    "Error Saving Tasks!"
            );
        }
    }

    public void loadTasks() {

        try(BufferedReader reader =
                    new BufferedReader(
                            new FileReader("tasks.txt"))) {

            String line;

            while((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                int id =
                        Integer.parseInt(parts[0]);

                String description =
                        parts[1];

                String status =
                        parts[2];

                tasks.add(
                        new Task(
                                id,
                                description,
                                status
                        )
                );
            }

        } catch(IOException e) {

            System.out.println(
                    "No Previous Tasks Found."
            );
        }
    }
}