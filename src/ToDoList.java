import java.util.Scanner;
import java.util.ArrayList;

public class ToDoList{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> tasks = new ArrayList<>();

        System.out.println("***Welcome to the To-Do-List***");

        while (true){
            System.out.println("To add a task press 1, to remove 2, to view your list press 3, to quit type -1 ");
            int input = Integer.valueOf(scanner.nextLine());

            if (input == -1){
                System.out.println("Thanks for using the app!");
                break;
            } else if (input == 1) {
                addTask(scanner, tasks);
            } else if (input == 2) {
                removeTask(scanner,tasks);
            } else if (input == 3) {
                viewTask(tasks);
            }
        }
    }
    // create add task method
    public static void addTask(Scanner scanner, ArrayList<String> tasks){
        System.out.println("Enter a task");
        String task = scanner.nextLine();
        // check if list is empty
        if (task.isEmpty()){
            System.out.println("Task cannot be empty!");
            return;
        }
        tasks.add(task);
        System.out.println("Task added!");
    }
    //remove task method
    public static void removeTask(Scanner scanner, ArrayList<String> tasks){
        System.out.println("Enter a task to remove");
        String removed = scanner.nextLine();
        // check if list is empty
        if (removed.isEmpty()){
            System.out.println("Task cannot be empty!");
            return;
            // check if the tasks contains what the user wants to remove
        } if (tasks.contains(removed)){
            tasks.remove(removed);
            System.out.println("Task removed!");
        }else{
            System.out.println("that task is not on the list");
            return;
        }
    }

    public static void viewTask(ArrayList<String> tasks){
        // check if list is empty
        if (tasks.isEmpty()){
            System.out.println("No tasks yet!");
            return;
        }for (String task: tasks){
            System.out.println(task);
        }
    }
}