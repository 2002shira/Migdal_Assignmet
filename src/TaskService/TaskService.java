package TaskService;

import Task.Task;
import Task.Status;
import Repository.TaskRepository;

import java.util.ArrayList;
import java.util.List;

public class TaskService {

    private TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public void markAsDone(int id) {
        Task task = repository.getById(id);
        if (task != null) {
            task.setStatus(Status.DONE);
            repository.update(task);
        } else {
            System.out.println("Task not found!");
        }
    }

    public List<Task> searchTasks(String keyword) {
        List<Task> result = new ArrayList<>();
        for (Task task : repository.listAll()) {
            if (task.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                    task.getDescription().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(task);
            }
        }
        return result;
    }

    public List<Task> getTasksSortedByStatus() {
        List<Task> allTasks = new ArrayList<>(repository.listAll());

        allTasks.sort((t1, t2) -> t1.getStatus().ordinal() - t2.getStatus().ordinal());
        return allTasks;
    }
}
