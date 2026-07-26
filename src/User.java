import java.util.ArrayList;

class User implements UserInterface {
     public String username;
    ArrayList<Task> task =new ArrayList<>();


    User(String username) {
        this.username = username;
    }

  public  String getUsername()
   {
       return username;
   }
   public void setUsrename()
   {
       this.username=username;
   }
   public ArrayList<Task> getTask()
   {
       return task;
   }
    public void setTask(ArrayList<Task> description)
    {
        this.task=description;
    }


}
