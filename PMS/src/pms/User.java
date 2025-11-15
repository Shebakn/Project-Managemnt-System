/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pms;
import java.util.ArrayList;
/**
 *
 * @author G.B
 */
public class User extends Entity{
    //class members
    static private int currentID = 1;
    //User data
    private String email;
    private String password;
    
    // Relations
    private ArrayList<Project> projects;
    private ArrayList<Task> tasks;
    //**************************
    //    Constructor
    //**************************
    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
        
        // Assigned a unique ID to the user
        this.ID = currentID;
        currentID++;
        
        //Intial ArrayLists
        this.projects = new ArrayList<Project>();
        this.tasks = new ArrayList<Task>();
    }
    //**************************
    //    Setter and getter methods
    //**************************

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setProjects(ArrayList<Project> projects) {
        this.projects = projects;
    }

    public void setTasks(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public ArrayList<Project> getProjects() {
        return projects;
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }
    
    @Override
    public void printInfo(){
        super.printInfo(); 
        System.out.println("Email   : " + this.email);
        System.out.println("Password: " + this.password);
    }
    //**************************
    // Managemet methods
    //**************************
    //**************************
    // Managemet methods
    //**************************
    public void addProject(Project project){
        this.projects.add(project);
    }
    public void deleteProject(int ID){
        for(int i = 0; i < this.projects.size(); i++) {
            if(this.projects.get(i).getID() == ID) {
                this.projects.remove(i);
                break;
            }
        }
    }
    public void addTask(Task task){
        this.tasks.add(task);
    }
    public void deleteTask(int ID){
        for(int i = 0; i < this.tasks.size(); i++) {
            if(this.tasks.get(i).getID() == ID) {
                this.tasks.remove(i);
                break;
            }
        }
    }
}
