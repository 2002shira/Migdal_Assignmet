package Repository;

import Task.Task;
import java.util.ArrayList;
import java.util.List;
public class TaskRepository {



        private List<Task> tasks;

        public TaskRepository() {
            tasks = new ArrayList<>();
        }

        public void add(Task task) {
            tasks.add(task);
        }

        public void update(Task updatedTask) {
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getId() == updatedTask.getId()) {
                    tasks.set(i, updatedTask);
                    return;
                }
            }
            System.out.println("Task not found!");
        }

        public void delete(int id) {
            tasks.removeIf(task -> task.getId() == id);
        }

        public Task getById(int id) {
            for (Task task : tasks) {
                if (task.getId() == id) {
                    return task;
                }
            }
            return null;
        }

        public List<Task> listAll() {
            return tasks;
        }
    }

