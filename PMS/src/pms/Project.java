/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pms;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author G.B
 */
public class Project extends Entity {
    //class members
    static private int currentID = 1;
    
    // Project Data
    private String description;
    private String status;
    
    // Relationships
    private ArrayList<Task> tasks;
    //**************************
    //    Constructor
    //**************************
    public Project(String name, String description) {
        this.name = name;
        this.description = description;
        this.status = "Pending";
        
        // Assigned a unique ID to the project
        this.ID = currentID;
        currentID++;
        
        //Intial ArrayLists
        this.tasks = new ArrayList<Task>();
    }
    //**************************
    //    Setter and getter methods
    //**************************

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTasks(ArrayList<Task> tasks) {
        this.tasks = tasks;
    }
    
    @Override
    public void printInfo(){
        super.printInfo(); 
        System.out.println("Description : " + this.description);
        System.out.println("Status      : " + this.status);
        System.out.println("Tasks       : " + this.tasks.size());
    }
    //**************************
    // Managemet methods
    //**************************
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
