import Task.Task;
import Task.Status;
import Repository.TaskRepository;
import TaskService.TaskService;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        TaskRepository repo = new TaskRepository();
        TaskService service = new TaskService(repo);

        repo.add(new Task(1, "ללמוד Java", "לסיים תרגיל בית", Status.NEW));
        repo.add(new Task(2, "לסדר חדר", "לנקות ולהסדר את החדר", Status.IN_PROGRESS));
        repo.add(new Task(3, "לקנות מצרכים", "לחנות הסמוכה", Status.NEW));

        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 6) {
            System.out.println("\n--- תפריט משימות ---");
            System.out.println("1. הצגת כל המשימות");
            System.out.println("2. חיפוש משימה");
            System.out.println("3. סימון משימה כ-DONE");
            System.out.println("4. הוספת משימה חדשה");
            System.out.println("5. מחיקת משימה");
            System.out.println("6. יציאה");

            while (true) {
                System.out.print("בחר מספר: ");
                String line = scanner.nextLine();
                try {
                    choice = Integer.parseInt(line);
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("קלט לא חוקי! הכנס מספר בין 1 ל-6.");
                }
            }

            switch (choice) {
                case 1:
                    System.out.println("\n--- רשימת משימות ---");
                    for (Task task : service.getTasksSortedByStatus()) {
                        System.out.println(task);
                    }
                    break;

                case 2:
                    System.out.print("הכנס מילה לחיפוש: ");
                    String keyword = scanner.nextLine();
                    List<Task> results = service.searchTasks(keyword);
                    System.out.println("\n--- תוצאות חיפוש ---");
                    if (results.isEmpty()) {
                        System.out.println("לא נמצאו משימות מתאימות");
                    } else {
                        for (Task task : results) {
                            System.out.println(task);
                        }
                    }
                    break;

                case 3:
                    int doneId = readInt(scanner, "הכנס ID של המשימה לסימון כ-DONE: ");
                    service.markAsDone(doneId);
                    System.out.println("סימון בוצע (אם המשימה קיימת)");
                    break;

                case 4:
                    int newId = readInt(scanner, "הכנס ID חדש: ");
                    System.out.print("הכנס כותרת: ");
                    String newTitle = scanner.nextLine();
                    System.out.print("הכנס תיאור: ");
                    String newDesc = scanner.nextLine();
                    repo.add(new Task(newId, newTitle, newDesc, Status.NEW));
                    System.out.println("משימה נוספה!");
                    break;

                case 5:
                    int delId = readInt(scanner, "הכנס ID של משימה למחיקה: ");
                    repo.delete(delId);
                    System.out.println("משימה נמחקה (אם הייתה קיימת)");
                    break;

                case 6:
                    System.out.println("יציאה מהתוכנית...");
                    break;

                default:
                    System.out.println("בחירה לא נכונה, נסה שוב");
            }
        }

        scanner.close();
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("קלט לא חוקי! הכנס מספר תקין.");
            }
        }
    }
}
