package simulation;

import java.util.ArrayList;
import java.util.List;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.io.FileWriter;
import java.io.IOException;
import model.Animal;
import model.Character;
import model.Human;
import model.Location;

/**
 * COMP90041, Sem1, 2023: Final Project
 * @author : Yechen Deng
 * student id : 647915
 * student email : yechend@student.unimelb.edu.au
 * A class handling the log files
 */
public class LogStatistics implements Statistics {
    private String logFile;
    private boolean isConsent;
    private List<String> characString;
    private List<Integer> characTotal;
    private List<Integer> characSurvived;
    private int ageSum;
    private int totalSavedHuman;
    private boolean isAlgorithm;

    /**
     * Constructor for logStatistics class
     *
     * @param logFile : log file name
     * @param isConsent : write log given user's consent
     */
    public LogStatistics(String logFile, boolean isConsent, boolean isAlgorithm) {
        this.isConsent = isConsent;
        if(!isConsent) return;

        this.logFile = logFile;
        this.isConsent = isConsent;
        this.isAlgorithm = isAlgorithm;
        characString = new ArrayList<>();
        characTotal = new ArrayList<>();
        characSurvived = new ArrayList<>();

        // Check if the path of logFile exist
        Path logPath = Paths.get(logFile);
        Path logDir = logPath.getParent();

        // Display error message if log file cannot be found
        if (logDir != null && !Files.exists(logDir)) {
            System.err.println("Error: could not print results. Target directory does not exist.");
            System.exit(1);
        }
    }

    /**
     * Main method to write to log file in a specific format
     * First line for each scenario indicates whether it is judged by the user or decision algorithm
     * The rest is a list of all characters in the scenario with characteristics in first column
     * The second column indicates the number of saved characters of this characteristic
     * The third column represents the total number of this characteristic
     * The last second row shows the total number of saved human
     * The last row shows the total number of ages of saved human
     */
    public void saveToLog() {
        if (!isConsent) return;

        try (FileWriter fileWriter = new FileWriter(logFile, true)) {
            if (isAlgorithm) fileWriter.write("#algorithm\n");
            else fileWriter.write("#user\n");
            for (int i = 0; i < characString.size(); i++) {
                fileWriter.write(characString.get(i) + "," + characSurvived.get(i) + "," + characTotal.get(i) + "\n");
            }
            fileWriter.write("totalsavedhuman" + "," + totalSavedHuman + "\n");
            fileWriter.write("agesum" + "," + ageSum + "\n");
            fileWriter.write("# # #\n");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Create new ones for the next scenario
        characString = new ArrayList<>();
        characTotal = new ArrayList<>();
        characSurvived = new ArrayList<>();
        ageSum = 0;
        totalSavedHuman = 0;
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
        } else {
            if (survived) {
                int temp = characSurvived.get(index);
                characSurvived.set(index, temp + 1);
            }
            int temp = characTotal.get(index);
            characTotal.set(index, temp + 1);
        }
    }

    /**
     * Update the trespassing or legal status of locations
     * @param location : information about the location
     */
    public void updateLocationCircumstance(Location location, boolean survived) {
        int index = characString.indexOf(location.getCircumstance());
        if (index == -1) {
            characString.add(location.getCircumstance());
            characSurvived.add(survived ? 1 : 0);
            characTotal.add(1);
        } else {
            if (survived) {
                int temp = characSurvived.get(index);
                characSurvived.set(index, temp + 1);
            }
            int temp = characTotal.get(index);
            characTotal.set(index, temp + 1);
        }
    }

    /**
     * Update the statistics for survived characters
     * @param character : the characters that survive
     * @param location : information about the location
     */
    public void updateSurvived(Character character, Location location) {
        if (!isConsent) return;

        if (character.getType().equals("human")) {
            Human c = (Human) character;
            ageSum += c.getAge();
            totalSavedHuman++;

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
        if (!isConsent) return;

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
}
