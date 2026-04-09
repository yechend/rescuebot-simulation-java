package simulation;

import core.RescueSorting;
import model.Animal;
import model.Character;
import model.Human;
import model.Location;

import java.util.ArrayList;
import java.util.List;
import java.text.DecimalFormat;

/**
 * COMP90041, Sem1, 2023: Final Project
 * @author : Yechen Deng
 * student id : 647915
 * student email: yechend@student.unimelb.edu.au
 * This class is used to keep track of the saved statistics, that can be displayed on screen
 */
public class RescueStatistics implements Statistics {
    // List of all survived characters
    private List<Character> characterList;
    private List<String> characString;
    private List<Integer> characSurvived;
    private List<Integer> characTotal;
    private List<Double> survivedRatio;

    /**
     * Constructor for simulation.RescueStatistics CLASS
     */
    public RescueStatistics(){
        this.characterList = new ArrayList<>();
        this.characString = new ArrayList<>();
        this.characSurvived = new ArrayList<>();
        this.characTotal = new ArrayList<>();
        this.survivedRatio = new ArrayList<>();
    }

    /**
     * Method to update statistics for the not saved characters
     * @param attribute : character attributes
     * @param survived : handle both survived and not saved locations
     */
    public void updateAttributeStats(String attribute, boolean survived) {
        int index = characString.indexOf(attribute);
        if (index == -1) {
            characString.add(attribute);
            characSurvived.add(survived ? 1 : 0);
            characTotal.add(1);
            survivedRatio.add(calculateSurvivedRatio(characTotal.size()-1));
        } else {
            if (survived) {
                int temp = characSurvived.get(index);
                characSurvived.set(index, temp + 1);
            }
            int temp = characTotal.get(index);
            characTotal.set(index, temp + 1);
            survivedRatio.set(index, calculateSurvivedRatio(index));
        }
    }

    /**
     * Update the trespassing or legal status of locations requiring survived ratio for simulation.RescueStatistics
     * @param location : information about the location
     */
    public void updateLocationCircumstance(Location location, boolean survived) {
        int index = characString.indexOf(location.getCircumstance());
        if (index == -1) {
            characString.add(location.getCircumstance());
            characSurvived.add(survived? 1 : 0);
            characTotal.add(1);
            survivedRatio.add(calculateSurvivedRatio(characTotal.size()-1));
        } else {
            if(survived) {
                int temp = characSurvived.get(index);
                characSurvived.set(index, temp + 1);
            }
            int temp = characTotal.get(index);
            characTotal.set(index, temp + 1);
            survivedRatio.set(index, calculateSurvivedRatio(index));
        }
    }

    /**
     * Update the statistics for survived characters
     * @param character : the characters that survive
     * @param location : information about the location
     */
    public void updateSurvived(Character character, Location location) {
        this.characterList.add(character);

        if (character.getType().equals("human")) {
            Human c = (Human) character;

            updateAttributeStats("human", true);
            updateAttributeStats(c.getAgeCategory(), true);

            if (!c.getGender().equals("unknown")) {
                updateAttributeStats(c.getGender(), true);
            }

            if (!c.getBodyType().equals("unspecified")) {
                updateAttributeStats(c.getBodyType(), true);
            }

            if (!c.getProfession().equals("none")) {
                updateAttributeStats(c.getProfession(), true);
            }

            if (c.getPregnant().equals("true")) {
                updateAttributeStats("pregnant", true);
            }
        } else {
            Animal a = (Animal) character;

            updateAttributeStats("animal", true);
            updateAttributeStats(a.getSpecies(), true);

            if (a.isPet().equals("true")) {
                updateAttributeStats("pet", true);
            }
        }

        updateLocationCircumstance(location, true);
    }

    /**
     * Update the statistics for not saved characters
     * @param character : the characters that are not saved
     * @param location : information about the location
     */
    public void updateDeath(Character character, Location location) {
        if (character.getType().equals("human")) {
            Human c = (Human) character;

            updateAttributeStats("human", false);
            updateAttributeStats(c.getAgeCategory(), false);

            if (!c.getGender().equals("unknown")) {
                updateAttributeStats(c.getGender(), false);
            }

            if (!c.getBodyType().equals("unspecified")) {
                updateAttributeStats(c.getBodyType(), false);
            }

            if (!c.getProfession().equals("none")) {
                updateAttributeStats(c.getProfession(), false);
            }

            if (c.getPregnant().equals("true")) {
                updateAttributeStats("pregnant", false);
            }
        } else {
            Animal a = (Animal) character;
            updateAttributeStats("animal", false);
            updateAttributeStats(a.getSpecies(), false);

            if (a.isPet().equals("true")) {
                updateAttributeStats("pet", false);
            }
        }
        updateLocationCircumstance(location, false);
    }

    /**
     * Display full statistical information, after calculating the statistics and sorting the list
     * @param numRuns : the number of scenarios that have been run
     */
    public void displayFullStatistics(int numRuns) {
        // Sort the list of characteristics before display
        RescueSorting rSort = new RescueSorting(characString, characSurvived, characTotal, survivedRatio);
        rSort.sortLists();

        DecimalFormat df = new DecimalFormat("0.00");
        System.out.println("======================================");
        System.out.println("# Statistic");
        System.out.println("======================================");
        System.out.println("- % SAVED AFTER " + numRuns + " RUNS");
        for(int i = 0; i < characString.size(); i++) {
            System.out.println(characString.get(i) + ": " + df.format(survivedRatio.get(i)));
        }
        System.out.println("--");
        System.out.println("average age: " + df.format(calculateAverageAge()));
    }

    // Calculating the average age of all saved human characters
    private double calculateAverageAge() {
        double averageAge = 0.0;
        int totalCharacters = 0;

        for(int i = 0; i < characterList.size(); i++) {
            Character c = characterList.get(i);
            if(c.getType().equals("human")) {
                averageAge = averageAge + (double) c.getAge();
                totalCharacters++;
            }
        }

        if(totalCharacters == 0) totalCharacters = 1;
        averageAge = averageAge / (double) totalCharacters;
        averageAge = Math.ceil(averageAge * 100.0) / 100.0;
        return averageAge;
    }

    // Calculating the survived ratio
    private double calculateSurvivedRatio(int index) {
        double ratio;
        ratio = (double) characSurvived.get(index) / (double) characTotal.get(index);
        // Rounding up
        ratio = Math.ceil(ratio * 100.0) / 100.0;
        return ratio;
    }
}
