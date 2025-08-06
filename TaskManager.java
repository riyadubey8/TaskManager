import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        ArrayList<Task> taskList = new ArrayList<>();

        boolean runner = true;
        while(runner){
            System.out.println("Welcome to Task Manager! What would you like to do?");
            System.out.println("1. Add a task");
            System.out.println("2. View all tasks");
            System.out.println("3. Mark a task complete");
            System.out.println("4. Delete a task");
            System.out.println("5. Exit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice){

                //Adding a task
                case 1:
                System.out.println("Task name: ");
                String taskName = scanner.nextLine();
                System.out.println("Description: ");
                String taskDescription = scanner.nextLine();
                
                Task newTask = new Task(taskName, taskDescription);
                taskList.add(newTask);

                System.out.println("Task added!");
                break;
                
                //Viewing all tasks
                case 2:
                System.out.println(taskList);
                break;

                //marking a task complete
                case 3:
                System.out.println("Task name: ");
                String completedTask = scanner.nextLine();

                boolean found = false;

                for(Task taskFinished : taskList){
                    if (taskFinished.getTitle().equalsIgnoreCase(completedTask)){
                        if(!taskFinished.isCompleted()){
                            found = true;
                            taskFinished.markComplete();
                            System.out.println("Task marked completed!"); 
                        } else {
                            System.out.println("Tasked already marked complete!");
                        }  
                        break;    
                    }
                }
                    if(!found){
                        System.out.println("Unable to find task");
                        }
                        break;

                //deleting a task
                case 4:
                System.out.println("Task name: ");
                String deleteTaskName = scanner.nextLine();

                for(Task removeTask : taskList){
                    if(removeTask.getTitle().equalsIgnoreCase(deleteTaskName)){
                        taskList.remove(removeTask);
                        System.out.println("Task removed!");
                        break;
                    } else {
                        System.out.println("Could not find task!");
                    }
                    break;
                }
                    break;

                //Exiting program
                case 5: 
                runner = false;
                break;

                default: 
                System.out.println("Invalid choice");
                break;         
            }
        }

        scanner.close();

    }
}