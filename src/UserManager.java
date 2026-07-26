import java.util.ArrayList;

public class UserManager implements UserManagerInterface  {
    ArrayList<User> existingUser =new ArrayList<>();// existingUser: ["xyz", null, null, ...]
    private int userCount = 0;

    public User getOrCreateUser(String username)
    {

    for (int i = 0; i < existingUser.size(); i++) {
        if (existingUser.get(i).getUsername().equals(username)) {

            System.out.println("Welcome back " + username);
            return existingUser.get(i);
        }
    }

        //create new user
        User currentUser = new User(username);

        if (userCount < existingUser.size()) {
            existingUser.add(currentUser);
            userCount++;
        }

        System.out.println("New user created: " + username);
        return currentUser;
    }
}



