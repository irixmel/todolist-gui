package controller;

import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import util.FileUtil;

public class TodoController {

    private VBox root;
    private TextField input;
    private ListView<String> listView;

    public TodoController() {
        input = new TextField();
        input.setPromptText("Введіть задачу...");

        Button addBtn = new Button("Add");
        Button deleteBtn = new Button("Delete");

        listView = new ListView<>();
        listView.getItems().addAll(FileUtil.loadTasks());

        addBtn.setOnAction(e -> addTask());
        deleteBtn.setOnAction(e -> deleteTask());

        HBox buttons = new HBox(10, addBtn, deleteBtn);
        root = new VBox(10, input, buttons, listView);
        root.setPadding(new javafx.geometry.Insets(10));
    }

    private void addTask() {
        String text = input.getText();
        if (text != null && !text.isBlank()) {
            listView.getItems().add(text);
            input.clear();
            FileUtil.saveTasks(listView.getItems());
        }
    }

    private void deleteTask() {
        int index = listView.getSelectionModel().getSelectedIndex();
        if (index >= 0) {
            listView.getItems().remove(index);
            FileUtil.saveTasks(listView.getItems());
        }
    }

    public Parent getView() {
        return root;
    }
}
