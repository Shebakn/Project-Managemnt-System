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
public class Entity {
    protected String name;
    protected int ID;
    
    //******s********************
    //    Constructor
    //**************************
 
    //**************************
    //    Setter and getter methods
    //**************************
    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getID() {
        return ID;
    }
    
//    polymorphism
    public void printInfo(){
        System.out.println("Name        : " + this.name);
        System.out.println("ID          : " + this.ID);
    }
}
