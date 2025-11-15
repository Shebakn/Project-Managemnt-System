package pms;

import java.util.ArrayList;
import java.util.Scanner;

public class App {

    private ArrayList<User> users = new ArrayList<>();
    private Scanner input = new Scanner(System.in);

    // التحقق من المستخدم بالإيميل
    private boolean isUser(String email) {
        for (User user : users) {
            if (user.getEmail().equals(email)) {
                return true;
            }
        }
        return false;
    }

    // Overload: التحقق من المستخدم بالـ ID
    private boolean isUser(int id) {
        for (User user : users) {
            if (user.getID() == id) {
                return true;
            }
        }
        return false;
    }

    // تسجيل الدخول
    private User login(String email, String password) {
        for (User user : users) {
            if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    private User getUserByID(int ID) {
        for (User user : users) {
            if (user.getID() == ID) {
                return user;
            }
        }
        return null;
    }

    // تشغيل النظام
    public void run() {

        System.out.println("===================================");
        System.out.println("       Project Management System   ");
        System.out.println("===================================\n");

        while (true) {
            System.out.println("\n1 - Sign Up");
            System.out.println("2 - Log In");
            System.out.println("0 - Exit");
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("===================================");
                    System.out.println("            Sign Up");
                    System.out.println("===================================\n");

                    System.out.print("Enter your Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter your Email: ");
                    String email = input.nextLine();

                    System.out.print("Enter your Password: ");
                    String password = input.nextLine();

                    if (!isUser(email)) {
                        users.add(new User(name, email, password));
                        System.out.println("\n✅ Account created successfully.");
                    } else {
                        System.out.println("\n⚠ This email is already taken.");
                    }
                    break;

                case 2:
                    System.out.println("===================================");
                    System.out.println("             Log In");
                    System.out.println("===================================\n");

                    System.out.print("Enter Email: ");
                    String login_email = input.nextLine();

                    System.out.print("Enter Password: ");
                    String login_password = input.nextLine();

                    if (isUser(login_email)) {
                        User user = login(login_email, login_password);

                        if (user != null) {
                            mainMenu(user);
                        } else {
                            System.out.println("\n⚠ Invalid password.");
                        }

                    } else {
                        System.out.println("\n⚠ Invalid username or password.");
                    }
                    break;

                case 0:
                    System.out.println("\n👋 Exiting system... Goodbye!");
                    return;

                default:
                    System.out.println("\n⚠ Invalid choice, please try again!");
            }
        }
    }

    // القائمة الرئيسية
    private void mainMenu(User user) {

        while (true) {

            System.out.println("\n===================================");
            System.out.println("       Project Management System");
            System.out.println(" User: " + user.getName() + " | ID: " + user.getID());
            System.out.println("===================================\n");

            System.out.println("1 - Create Project");
            System.out.println("2 - Delete Project");
            System.out.println("3 - Edit Project");
            System.out.println("4 - My Projects");
            System.out.println("5 - My Tasks");
            System.out.println("6 - My Information");
            System.out.println("0 - Log Out");

            System.out.print("\nEnter your choice: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                // -------------------------------------------------------
                // Create Project
                // -------------------------------------------------------
                case 1:
                    System.out.println("\n===================================");
                    System.out.println("           Add New Project");
                    System.out.println("===================================\n");

                    System.out.print("Enter Project Name: ");
                    String projectName = input.nextLine();

                    System.out.print("Enter Project Description: ");
                    String description = input.nextLine();

                    Project project = new Project(projectName, description);
                    user.addProject(project);

                    System.out.println("\n✅ Project '" + projectName + "' added successfully!");

                    System.out.print("\nDo you want to add a task? (Y/N): ");
                    if (input.nextLine().equalsIgnoreCase("Y")) {
                        while (true) {
                            System.out.println("\n-----------------------------------");
                            System.out.println("           Add New Task");
                            System.out.println("-----------------------------------");

                            System.out.print("Enter Task Name: ");
                            String taskName = input.nextLine();

                            System.out.print("Enter Task Description: ");
                            String taskDescription = input.nextLine();

                            System.out.print("Enter Assignee User ID: ");
                            int assigneeId = input.nextInt();
                            input.nextLine();

                            if (isUser(assigneeId)) {

                                User assigneeUser = getUserByID(assigneeId);
                                Task task = new Task(taskName, taskDescription, assigneeUser);

                                project.addTask(task);
                                assigneeUser.addTask(task);

                                System.out.println("\n✅ Task '" + taskName + "' assigned successfully!");

                            } else {
                                System.out.println("\n⚠ Invalid user ID.");
                            }

                            System.out.print("\nAdd another task? (Y/N): ");
                            if (!input.nextLine().equalsIgnoreCase("Y")) break;
                        }
                    }
                    break;

                // -------------------------------------------------------
                // Delete Project
                // -------------------------------------------------------
                case 2:
                    if (user.getProjects().isEmpty()) {
                        System.out.println("\n⚠ No projects to delete!");
                        break;
                    }

                    System.out.print("\nEnter project ID: ");
                    int pID = input.nextInt();
                    input.nextLine();

                    boolean found = false;

                    for (int i = 0; i < user.getProjects().size(); i++) {
                        if (user.getProjects().get(i).getID() == pID) {

                            String delName = user.getProjects().get(i).getName();
                            user.getProjects().remove(i);

                            System.out.println("\n✅ Project '" + delName + "' deleted successfully!");
                            found = true;
                            break;
                        }
                    }

                    if (!found) System.out.println("\n⚠ Invalid ID!");
                    break;

                // -------------------------------------------------------
                // Edit Project
                // -------------------------------------------------------
                case 3:
                    if (user.getProjects().isEmpty()) {
                        System.out.println("\n⚠ No projects to edit!");
                        break;
                    }

                    System.out.print("\nEnter project ID to edit: ");
                    int editID = input.nextInt();
                    input.nextLine();

                    Project editProject = null;

                    for (Project p : user.getProjects()) {
                        if (p.getID() == editID)
                            editProject = p;
                    }

                    if (editProject == null) {
                        System.out.println("\n⚠ Invalid ID!");
                        break;
                    }

                    System.out.println("\nEditing Project: " + editProject.getName());
                    System.out.print("New Name: ");
                    editProject.setName(input.nextLine());

                    System.out.print("New Description: ");
                    editProject.setDescription(input.nextLine());

                    System.out.println("\n✅ Project updated successfully!");
                    break;

                // -------------------------------------------------------
                // My Projects
                // -------------------------------------------------------
                case 4:
                    if (user.getProjects().isEmpty()) {
                        System.out.println("\nYou did not create any project.");
                        break;
                    }
                    
                    System.out.println("===================================");
                    System.out.println("            My Projects");
                    System.out.println("===================================");

                    for (Project p : user.getProjects()) {
                        int completed =0;
                        int total = p.getTasks().size();
                        for(Task t: p.getTasks()){
                            if (t.getStatus().equals("Completed")){
                                p.setStatus("In progress");
                                completed++;
                            }
                        }
                        if(completed == total){
                            p.setStatus("Completed");
                        }
                        
                        double percentage = ((double) completed / total) * 100;
                        
                        p.printInfo();
                        System.out.println("Percentage  : " + percentage);
                        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                    }
                    break;

                // -------------------------------------------------------
                // My Tasks
                // -------------------------------------------------------
                case 5:
                    if (user.getTasks().isEmpty()) {
                        System.out.println("\nYou don't have any tasks.");
                        break;
                    }

                    System.out.println("===================================");
                    System.out.println("              My Tasks");
                    System.out.println("===================================");

                    for (int i = 0; i < user.getTasks().size(); i++) {
                        Task t = user.getTasks().get(i);
                        System.out.println((i + 1) + " - " + t.getName() +
                                " | Status: " + t.getStatus());
                    }

                    System.out.println("0 - Back");
                    System.out.print("\nSelect a task number: ");

                    int taskNum = input.nextInt();
                    input.nextLine();

                    if (taskNum == 0) break;
                    if (taskNum < 1 || taskNum > user.getTasks().size()) {
                        System.out.println("\n⚠ Invalid choice!");
                        break;
                    }

                    Task task = user.getTasks().get(taskNum - 1);

                    System.out.println("===================================");
                    System.out.println("Task: " + task.getName());
                    System.out.println("===================================");
                    System.out.println("1 - Start Task");
                    System.out.println("2 - Complete Task");
                    System.out.print("\nEnter choice: ");

                    int st = input.nextInt();
                    input.nextLine();

                    if (st == 1) {
                        task.setStatus("In progress");
                        System.out.println("\n✅ Task started!");
                    } else if (st == 2) {
                        task.setStatus("Completed");
                        System.out.println("\n✅ Task completed!");
                    } else {
                        System.out.println("\n⚠ Invalid choice!");
                    }
                    break;

                // -------------------------------------------------------
                // My Information
                // -------------------------------------------------------
                case 6:
                    System.out.println("\n-----------------------------------");
                    System.out.println("             My Information");
                    System.out.println("-----------------------------------");
                    user.printInfo();
                    break;

                // -------------------------------------------------------
                // Log Out
                // -------------------------------------------------------
                case 0:
                    System.out.println("\n👋 Logging out...");
                    return;

                default:
                    System.out.println("\n⚠ Invalid choice!");
            }
        }
    }
}
