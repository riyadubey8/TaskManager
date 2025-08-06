public class Task {
    private String title;
    private String description;
    private boolean isCompleted;

    public Task(String title, String description){
        this.title = title;
        this.description = description;
        isCompleted = false;
    }

    public String getTitle(){
        return title;
    }

    public String getGescription(){
        return description;
    }

    public boolean isCompleted(){
        return isCompleted;
    }

    public void markComplete(){
        isCompleted = true;
    }

    @Override
    public String toString(){
        return 
        "Task: " + title + "\n" + 
        "Description: " + description + "\n" + 
        "Completed?: " + isCompleted;
    }
}
