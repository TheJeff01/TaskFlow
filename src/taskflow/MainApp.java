package taskflow;

import taskflow.model.Task;
import taskflow.repository.FileTaskRepository;
import taskflow.service.TaskManager;

import java.time.LocalDate;

public class MainApp {

    public static void main(String[] args) {

        TaskManager manager = new TaskManager();
        FileTaskRepository repository = new FileTaskRepository();

        // Load saved tasks
        manager.getTasks().addAll(repository.loadTasks());

        // Add new tasks
        manager.addTask(new Task("Study Java", "Basics", LocalDate.now().plusDays(3)));
        manager.addTask(new Task("Build Todo App", "JavaFX project", LocalDate.now().plusDays(10)));

        // Save tasks
        repository.saveTasks(manager.getTasks());

        // Display tasks
        for (Task task : manager.getTasks()) {
            System.out.println(task);
        }
    }
}
