package com.airtribe.learntrack.entity;

//Optional not there in Problem statement. I had added to inheritance implementation.
public class Trainer extends Person{
    private String specialization;

    public Trainer(){
    }

    public Trainer(String id, String firstName, String lastName, String email, String specialization){
        super(id, firstName, lastName, email);
        this.specialization = specialization;
    }

    //    //Method Overriding (Polymorphism - Dynamic polymorphism)
    @Override
    public String getDisplayName(){
        return "Trainer: " + super.getDisplayName();
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
