package Repository;

import Task.Task;
import Task.Status;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    private List<Task> tasks;
    private final String FILE_PATH = "data/tasks.json";

    public TaskRepository() {
        tasks = new ArrayList<>();
        loadFromFile();
    }

    public void add(Task task) {
        tasks.add(task);
        saveToFile();
    }

    public void update(Task updatedTask) {
        boolean found = false;
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == updatedTask.getId()) {
                tasks.set(i, updatedTask);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Task not found!");
        }
        saveToFile();
    }

    public void delete(int id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == id) {
                tasks.remove(i);
                break;
            }
        }
        saveToFile();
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

    private void loadFromFile() {
        tasks.clear();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            try {
                file.getParentFile().mkdirs();
                file.createNewFile();
                FileWriter writer = new FileWriter(file);
                writer.write("[]");
                writer.close();
            } catch (IOException e) {
                System.out.println("Error creating file: " + e.getMessage());
            }
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader(file));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            br.close();

            String json = sb.toString().trim();
            if (json.length() > 2) {
                json = json.substring(1, json.length() - 1);
                String[] objects = json.split("\\},\\s*\\{");
                for (int i = 0; i < objects.length; i++) {
                    String obj = objects[i];
                    if (i != 0) obj = "{" + obj;
                    if (i != objects.length - 1) obj = obj + "}";
                    obj = obj.replace("{", "").replace("}", "").trim();

                    String[] fields = obj.split(",");
                    int id = 0;
                    String title = "";
                    String description = "";
                    Status status = Status.NEW;

                    for (String field : fields) {
                        String[] kv = field.split(":");
                        String key = kv[0].replace("\"", "").trim();
                        String value = kv[1].replace("\"", "").trim();

                        if ("id".equals(key)) {
                            id = Integer.parseInt(value);
                        } else if ("title".equals(key)) {
                            title = value;
                        } else if ("description".equals(key)) {
                            description = value;
                        } else if ("status".equals(key)) {
                            status = Status.valueOf(value);
                        }
                    }
                    tasks.add(new Task(id, title, description, status));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private void saveToFile() {
        try {
            FileWriter writer = new FileWriter(FILE_PATH);
            writer.write("[");
            for (int i = 0; i < tasks.size(); i++) {
                Task t = tasks.get(i);
                writer.write("{\"id\":" + t.getId() +
                        ",\"title\":\"" + t.getTitle() +
                        "\",\"description\":\"" + t.getDescription() +
                        "\",\"status\":\"" + t.getStatus() + "\"}");
                if (i < tasks.size() - 1) writer.write(",");
            }
            writer.write("]");
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}
