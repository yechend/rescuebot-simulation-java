package model;

import model.Location;

import java.util.ArrayList;
import java.util.List;

/**
 * COMP90041, Sem1, 2023: Final Project
 * @author : Yechen Deng
 * student id : 647915
 * student email : yechend@student.unimelb.edu.au
 * A class representing a scenario with descriptor (as one natural disater) and array list of locations
 */
public class Scenario {
    private String descriptor;
    private List<Location> locationList;

    /**
     * Getter for getLocationIndex
     * @return this.locationList.indexOf(location)
     */
    public int getLocationIndex(Location location) {
        return this.locationList.indexOf(location);
    }

    /**
     * Getter for the total number of locations in the list
     * @return locationList.size()
     */
    public int getNumLocation() {
        return locationList.size();
    }

    /**
     * Getter for getLocation
     * @return locationList.get(index)
     */
    public Location getLocation(int index) {
        return locationList.get(index);
    }

    /**
     * Constructs a model.Scenario object with the specified number of locations and characters.
     * @param descriptor : description of this scenario (natural disasters)
     */
    public Scenario(String descriptor) {
        this.descriptor = descriptor;
        this.locationList = new ArrayList<>();
    }

    /**
     * Method to add a location in the locationList
     * @param location : the location to be added
     */
    public void addLocation(Location location) {
        this.locationList.add(location);
    }

    /**
     * Method to display scenarios
     */
    public void presentScenario() {
        System.out.println("======================================");
        System.out.println("# model.Scenario: " + this.descriptor);
        System.out.println("======================================");

        for (int i = 0; i < this.locationList.size(); i++) {
            System.out.print("[" + (i + 1) + "] ");
            this.locationList.get(i).presentLocation();
        }
    }
}
