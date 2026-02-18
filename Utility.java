public class Utility {
    public static boolean checkDescription(User userAddress) {

        boolean hasAnytask = false;

        for (int i = 0; i < userAddress.getTask().length; i++) {
            if (userAddress.getTask()[i] != null) {
                Task task = userAddress.getTask()[i];
                ;
                System.out.print(i + 1);
                System.out.print(".");
                System.out.println("Title: " + task.getTitle());
                System.out.println("Description: " + task.getDescription());
                System.out.println("Status: " + task.getStatus());
                System.out.println("--------------------");
                hasAnytask = true;
            }
        }
        return hasAnytask;
    }

    public static void getchoice() {
        System.out.print("Enter the task number to ");

    }
}
