package model;

import model.Character;
import model.Coordinates;

import java.util.ArrayList;
import java.util.List;

/**
 * COMP90041, Sem1, 2023: Final Project
 * @author : Yechen Deng
 * student id : 647915
 * student email : yechend@student.unimelb.edu.au
 * A class representing locations with latitude and longitude coordinates, and circumstance
 */
public class Location {
    private Coordinates coordinates;
    private String circumstance;
    private List<Character> characterList;

    /**
     * Getter for getCoordinates
     * @return coordinate
     */
    public Coordinates getCoordinates() {
        return coordinates;
    }

    /**
     * Setter for setCoordinate
     * @param Coordinates coordinates : coordinates of this location
     */
    public void setCoordinates(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    /**
     * Getter for the list of characters in this location
     * @return characterList
     */
    public List<Character> getCharacterList() {
        return this.characterList;
    }

    /**
     * Setter to set characterList
     * @param characterList : the list of characters
     */
    public void setCharacterList(List<Character> characterList) {
        this.characterList = characterList;
    }

    /**
     * Getter for the circumstance representing the natural disaster scenario
     * @return circumstance
     */
    public String getCircumstance() {
        return this.circumstance;
    }

    /**
     * Constructor for the model.Location object with the given coordinates, list of characters, and circumstance
     * @param coordinates : the coordinates in latitude and longitude
     * @param circumstance : the circumstance whether it's legal or trespassing
     */
    public Location(Coordinates coordinates, String circumstance) {
        this.coordinates = coordinates;
        this.circumstance = circumstance;
        this.characterList = new ArrayList<>();
    }

    /**
     * Method to display required information of a location including coordinates, trespassing status, and characters
     */
    public void presentLocation() {
        System.out.println("model.Location: " + this.coordinates.toString());
        System.out.print("Trespassing: ");

        if(circumstance.equals("trespassing")) System.out.println("yes");
        else System.out.println("no");
        System.out.println(characterList.size() + " Characters: ");

        for(int i = 0; i < characterList.size(); i++) {
            System.out.println("- " + characterList.get(i).toString());
        }
    }

    /**
     * Add a character in the character list
     * @param character : character item
     */
    public void addCharacter(Character character) {
        this.characterList.add(character);
    }
}
