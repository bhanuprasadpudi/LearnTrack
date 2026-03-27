package com.airtribe.learntrack.entity;

//Inheritance - Child class Student inherits from Parent class Person
public class Student extends Person{
    private String batch;
    private boolean active;
    //Default Constructor
    public Student(){
        this.active = true; // Default to active when a student is created
    }
    //Parameterized constructor
    public Student(String id, String firstName, String lastName, String email, String batch, boolean active){
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = active;
    }
    //Constructor Overloading
    public Student(String id, String firstName, String lastName, String batch, boolean active){
        super(id, firstName, lastName, "");
        this.batch = batch;
        this.active = active;
    }

    //Method Overriding (Polymorphism - Dynamic polymorphism)
    @Override
    public String getDisplayName(){
        return "Student: " + super.getDisplayName();
    }

    //private fields + public getters/setters (Encapsulation)
    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString(){
        return "Student{id=" + getId() +
                ", name=" + getDisplayName() + '\''+
                ", email=" + getEmail() + '\''+
                ", batch=" + batch + '\''+
                ", " + "active=" + active + "}";
    }
}
