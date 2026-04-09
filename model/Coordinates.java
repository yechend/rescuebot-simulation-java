package model;

/**
 * COMP90041, Sem1, 2023: Final Project
 * @author : Yechen Deng
 * student id : 647915
 * student email: yechend@student.unimelb.edu.au
 * A class handling the coordinates of locations
 */
public class Coordinates {
    private double latitude;
    private String latitudeSuffix;
    private double longitude;
    private String longitudeSuffix;

    /**
     * Constructor for coordinates class
     * @param latitude : coordinate for latitude
     * @param latitudeSuffix : latitude suffix as N or S
     * @param longitude : coordinate for longitude
     * @param longitudeSuffix : longitude suffix as W or E
     */
    public Coordinates(double latitude, String latitudeSuffix, double longitude, String longitudeSuffix) {
        this.latitude = latitude;
        this.latitudeSuffix = latitudeSuffix;
        this.longitude = longitude;
        this.longitudeSuffix = longitudeSuffix;
    }

    /**
     * Override toString to display coordinates in defined format
     * @return s : the description of coordinates
     */
    @Override
    public String toString() {
        String s = latitude + " " + latitudeSuffix + ", " + longitude + " " + longitudeSuffix;
        return s;
    }
}
