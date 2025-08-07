package todofx;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class TaskManager {
    private ObservableList<Task> tasks;

    public TaskManager() {
        tasks = FXCollections.observableArrayList();
    }

    public ObservableList<Task> getTasks() {
        return tasks;
    }

    public void addTask(String description) {
        if (!description.trim().isEmpty()) {
            tasks.add(new Task(description));
        }
    }

    public void removeTask(Task task) {
        tasks.remove(task);
    }
}
