public class Task implements TaskInterface {
     public String status;
   public String title;
   public String description;

   Task(String title, String description) {
        this.title = title;
        this.description = description;
        this.status = "to-do";  // default status
    }


    public  String getStatus()
    {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public  String getTitle()
    {
        return title;
    }
    public  void setTitle(String title)
    {
        this.title=title;
    }

    public  String getDescription()
    {
        return description;
    }
    public  void setDescription(String Description)
    {
        this.description=Description;
    }
}
