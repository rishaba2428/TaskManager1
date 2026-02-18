import java.util.Scanner;

public interface TaskManagerInterface {
    public void addTask(User currentUser, Scanner scanner);
    public void listTasks(User currentUser,Scanner scanner);
    public void updateTask(User currentUser, Scanner scanner);
    public void deleteTask(User currentUser, Scanner scanner);
}
