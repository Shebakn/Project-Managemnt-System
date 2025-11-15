/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pms;

/**
 *
 * @author G.B
 */
public class Task extends Entity {
    //class members
    static private int currentID = 1;
    // task data
    private String description;
    private String status;
    private User assignedUser;
    //**************************
    //    Constructor
    //**************************
    public Task(String name, String description, User assignerUser) {
        this.name = name;
        this.description = description;
        this.assignedUser = assignerUser;
        this.status = "Pending";
        
        // Assigned a unique ID to the task
        this.ID = currentID;
        currentID++;
    }
    //**************************
    //    Setter and getter methods
    //**************************

    public void setDescription(String description) {
        this.description = description;
    }

    public User getAssignedUser() {
        return assignedUser;
    }

    public void setAssignedUser(User assignedUser) {
        this.assignedUser = assignedUser;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

}
