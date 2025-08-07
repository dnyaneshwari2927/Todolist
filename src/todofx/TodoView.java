package todofx;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.input.MouseEvent;

import todofx.Task;
public class TodoView {
    private VBox root;
    private TextField inputField;
    private Button addButton;
    private ListView<Task> taskListView;
    private TaskManager taskManager;

    public TodoView() {
        root = new VBox(10);
        root.setPadding(new Insets(20));

        inputField = new TextField();
        inputField.setPromptText("Enter a task...");

        addButton = new Button("Add Task");
        taskListView = new ListView<>();

        taskManager = new TaskManager();
        taskListView.setItems(taskManager.getTasks());

        addButton.setOnAction(e -> {
            taskManager.addTask(inputField.getText());
            inputField.clear();
        });

        taskListView.setOnMouseClicked((MouseEvent event) -> {
            if (event.getClickCount() == 2) {
                Task selected = taskListView.getSelectionModel().getSelectedItem();
                if (selected != null) {
                    selected.toggleCompleted();
                    taskListView.refresh();
                }
            }
        });

        ContextMenu contextMenu = new ContextMenu();
        MenuItem deleteItem = new MenuItem("Delete Task");
        deleteItem.setOnAction(e -> {
            Task selected = taskListView.getSelectionModel().getSelectedItem();
            if (selected != null) {
                taskManager.removeTask(selected);
            }
        });
        contextMenu.getItems().add(deleteItem);
        taskListView.setContextMenu(contextMenu);

        root.getChildren().addAll(inputField, addButton, taskListView);
    }

    public VBox getView() {
        return root;
    }
}

