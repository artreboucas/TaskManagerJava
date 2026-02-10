package service;

import model.Task;
import exception.TaskNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class TaskService {
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public void addTask(String description) {
        tasks.add(new Task(nextId++, description));
    }

    public List<Task> listTasks() {
        return tasks;
    }

    public void completeTask(int id) throws TaskNotFoundException {
        Task task = findTaskById(id);
        task.complete();
    }

    public void removeTask(int id) throws TaskNotFoundException {
        Task task = findTaskById(id);
        tasks.remove(task);
    }

    private Task findTaskById(int id) throws TaskNotFoundException {
        return tasks.stream()
                .filter(t -> t.getId() == id)
                .findFirst()
                .orElseThrow(() -> new TaskNotFoundException("Tarefa não encontrada."));
    }
}