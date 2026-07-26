import java.util.Scanner;

public class Main {
    public static void main(String[]args) {

        UserManagerInterface userManager = new UserManager();
        TaskManagerInterface taskManager = new TaskManager();

        Scanner scanner = new Scanner(System.in);
        while (true) { // all users

            System.out.println("Welcome to Task Manager");
            System.out.println("Enter your username:");
            String username = scanner.nextLine();// username: "xyz"
            User currentUser = userManager.getOrCreateUser(username);
        

            Integer option = 0;   // option: 2

            while (option != 5) {   // currentUser

                System.out.println("What all you can do with me?");
                System.out.println("1. Add a task for you");
                System.out.println("2. list all task");
                System.out.println("3.update");
                System.out.println("4. delete");
                System.out.println("5. exit");
                System.out.println("Enter your option: ");

                try {
                    option = new Integer(scanner.nextLine());
                } catch (Exception e) {
                    System.out.println("Invalid number. Please enter the correct number");
                    continue;
                }
                if (option < 1 || option > 5) {
                    System.out.println("Invalid number. Please enter between 1 and 5.");
                    continue;
                }



                if (option == 1) {
                    taskManager.addTask(currentUser, scanner);
                } else if (option == 2) {
                    taskManager.listTasks(currentUser, scanner);
                } else if (option == 3) {
                    taskManager.updateTask(currentUser, scanner);
                } else if (option == 4) {
                    taskManager.deleteTask(currentUser, scanner);
                } else if (option == 5) {
                    System.out.println("Are you sure you want to exit? (yes/no)");
                    String confirm = scanner.nextLine();
                    if (confirm.equalsIgnoreCase("yes")) {
                        System.out.println("come next time");
                        System.exit(0);
                    } else {
                        option = 0;
                    }
                }
            }
        }
    }


}
