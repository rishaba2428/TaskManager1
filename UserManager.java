public class UserManager implements UserManagerInterface  {
    User[] existingUser = new User[10];// existingUser: ["xyz", null, null, ...]
    private int userCount = 0;

    public User getOrCreateUser(String username)
    {

    for (int i = 0; i < existingUser.length; i++) {
        if (existingUser[i] != null &&
                existingUser[i].getUsername().equals(username)) {

            System.out.println("Welcome back " + username);
            return existingUser[i];
        }
    }

        //create new user
        User currentUser = new User(username);

        if (userCount < existingUser.length) {
            existingUser[userCount] = currentUser;
            userCount++;
        }

        System.out.println("New user created: " + username);
        return currentUser;
    }
}



