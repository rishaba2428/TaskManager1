class User implements UserInterface {
     public String username;
  public Task[] task = new Task[10];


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
   public Task[] getTask()
   {
       return task;
   }
    public void setTask(Task[] description)
    {
        this.task=description;
    }


}
