import java.util.Scanner;


public class TaskManager implements TaskManagerInterface {
    public void addTask(User currentUser,Scanner scanner)
    {
        while (true) {
            boolean check = Utility.checkDescription(currentUser);

            if (!check) {
                System.out.println("no task added yet");
            }
            //ask for new task
            System.out.println("enter task title:");
            String title = scanner.nextLine();

            System.out.println("Do you want to add description? (yes/no)");
            String addDesc = scanner.nextLine();

            String description = "";

            if (addDesc.equals("yes")) {

                System.out.println("Enter task description:");
                description = scanner.nextLine();
            }

            // create Task object
            Task task = new Task(title, description);

            currentUser.getTask().add(task);
            System.out.println("Task added successfully!");

            System.out.println("Do you want to add another task? (yes/no)");
            String again = scanner.nextLine();

            if (!again.equals("yes")) {
                break;
            }
        }
    }
    public void listTasks(User currentUser,Scanner scanner)
    {
        boolean check = Utility.checkDescription(currentUser);
        if (!check) {
            System.out.println("no task added yet");
            return;
        }

        String again = "yes";

        while (again.equals("yes")) {


            System.out.println("1. Display all tasks");
            System.out.println("2. Display to-do");
            System.out.println("3. Display in-progress");
            System.out.println("4. Display done");
            System.out.println("5. Exit listing");
            System.out.println("Enter your choice:");


            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid number.");
                continue;
            }


            if (choice == 5) {
                break;   // exit option 2 and go back to main menu
            }

            boolean found = false;

            for (int i = 0; i < currentUser.getTask().size(); i++) {

                if (currentUser.getTask().get(i) != null) {

                    Task task = currentUser.getTask().get(i);

                    if (choice == 1 ||
                            (choice == 2 && task.getStatus().equals("to-do")) ||
                            (choice == 3 && task.getStatus().equals("in-progress")) ||
                            (choice == 4 && task.getStatus().equals("done"))) {


                        System.out.println((i + 1) + ".");
                        System.out.println("Title: " + task.getTitle());
                        System.out.println("Description: " + task.getDescription());
                        System.out.println("Status: " + task.getStatus());
                        System.out.println("--------------------");

                        found = true;
                    }
                }
            }

            if (!found && choice != 1) {
                System.out.println("No tasks found.");
            }
            System.out.println("Do you want to continue listing? (yes/no)");
            again = scanner.nextLine();
        }
    }
    public void updateTask(User currentUser, Scanner scanner)
    {
        boolean check = Utility.checkDescription(currentUser);


        String again = "yes";

        while (again.equals("yes")) {
            Utility.getchoice();
            System.out.println("update:");
            Integer updatenum;
            try {
                updatenum = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid number. Please enter the correct number");
                continue;
            }


            int replacement = updatenum - 1;


            System.out.println("What task you want to replace?");
            System.out.println("1. Title");
            System.out.println("2. Description");
            System.out.println("3. Status");
            System.out.println("Enter your choice:");

            Integer updateChoice;

            try {
                updateChoice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid number.");
                continue;
            }

            if (updateChoice == 1) {
                System.out.println("Enter new title:");
                String newTitle = scanner.nextLine();
                currentUser.getTask().get(replacement).setTitle(newTitle);
                System.out.println("Title updated successfully!");
            } else if (updateChoice == 2) {
                System.out.println("Enter new description:");
                String newDescription = scanner.nextLine();
                currentUser.getTask().get(replacement).setDescription(newDescription);
                System.out.println("Description updated successfully!");
            } else if (updateChoice == 3) {
                System.out.println("Enter new status (to-do / in-progress / done):");
                String newStatus = scanner.nextLine();
                currentUser.getTask().get(replacement).setStatus(newStatus);
                System.out.println("Status updated successfully!");
            } else {
                System.out.println("Invalid choice.");
            }
            System.out.println("Do you want to update another task? (yes/no)");
            again = scanner.nextLine();

            if (!check) {
                System.out.println("No task updated now");
            }
        }
    }
    public void deleteTask(User currentUser, Scanner scanner)
    {
        boolean check = Utility.checkDescription(currentUser);

        if (!check) {
            System.out.println("no task was deleted");
            return;
        }

        String again = "yes";

        while (again.equals("yes")) {
            Utility.getchoice();
            System.out.println("delete:");
            Integer deletenum;

            try {
                deletenum = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid number. Please enter the correct number");
                continue;
            }

            int deletetask = deletenum - 1;
            if (deletetask < 0 || deletetask >= currentUser.getTask().size())
            {
                System.out.println("Invalid number. Please enter the correct number");
                continue;
            }

            currentUser.getTask().remove(deletetask);
            System.out.println("Your task is deleted!!");
            System.out.println("Do you want to delete another task? (yes/no)");
            again = scanner.nextLine();
        }
    }

}
