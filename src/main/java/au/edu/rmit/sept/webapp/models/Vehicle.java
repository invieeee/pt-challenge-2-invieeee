package au.edu.rmit.sept.webapp.models;

public class Vehicle {
    private int id; 
    private String make;
    private String model;
    private Integer year;
    private String description;

    //default constructor
    public Vehicle() {
        this.id = -1;
        this.make = "NONE";
        this.model = "NONE";
        this.year = 0;
        this.description = "NONE";
    }

    //creating new vehicle object
    public Vehicle(int id, String make, String model, Integer year, String description) {
        this.id = id;
        this.make = make;
        this.model = model;
        this.year = year;
        this.description = description;
    }

    //get set functions for all fields 
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
