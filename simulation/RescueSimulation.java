package simulation;

import core.RescueBot;
import model.*;
import model.Character;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * COMP90041, Sem1, 2023: Final Project
 * @author : Yechen Deng
 * student id : 647915
 * student email : yechend@student.unimelb.edu.au
 * A Class for handling the simulation, random scenarios
 */
public class RescueSimulation {
    private List<Scenario> scenarioList;
    private String logFile;
    private String scenariosFile;
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Constructor for simulation.RescueSimulation class
     * @param scenariosFile : the scenarios file
     * @param logFile : the log file
     */
    public RescueSimulation(String scenariosFile, String logFile) {
        this.scenariosFile = scenariosFile;
        this.logFile = logFile;
    }

    /**
     * Method for running the completely automated simulation
     */
    public void runSimulation(){
        RescueStatistics rs = new RescueStatistics();
        LogStatistics ls = new LogStatistics(logFile, true, true);
        scenarioList = new ArrayList<>();
        String userInput;

        int num = 1;

        // Check if scenarios file is not provided and prompt user to choose the number of scenarios to generate
        if(scenariosFile == null) {
            do{
                System.out.print("How many scenarios should be run?\n> ");
                userInput = scanner.nextLine();

                // Validate the input as integer
                try {
                    num = Integer.parseInt(userInput);
                    if(num >= 1) break;
                    else throw new NumberFormatException("Invalid input! ");
                } catch(NumberFormatException e) {
                    System.out.print("Invalid input! ");
                }
            } while(true);
            scenarioList = generateRandomScenarios(num);
        } else {
            scenarioList = importScenarios(scenariosFile);
        }

        for(int i = 0; i < scenarioList.size(); i++) {
            Scenario scenario = scenarioList.get(i);
            Location location;
            int index;

            location = RescueBot.decide(scenario);
            index = scenario.getLocationIndex(location);

            // Update the statistics
            for(int j = 0; j < scenario.getNumLocation(); j++) {
                Location currentLoc = scenario.getLocation(j);
                List<Character> chaList = currentLoc.getCharacterList();

                // Handling survived location
                if( j == index) {
                    for(int k = 0; k < chaList.size(); k++) {
                        rs.updateSurvived(chaList.get(k), currentLoc);
                        ls.updateSurvived(chaList.get(k), currentLoc);
                    }
                } else {
                    // Handing not saved location
                    for(int k = 0; k < chaList.size(); k++) {
                        rs.updateDeath(chaList.get(k), currentLoc);
                        ls.updateDeath(chaList.get(k), currentLoc);
                    }
                }
            }
            ls.saveToLog();
        }
        rs.displayFullStatistics(scenarioList.size());
    }

    /**
     * Method for importing scenarios from file and throw exceptions in different conditions
     * @param sFile : file name of scenarios file
     * @return List<model.Scenario> : list of scenarios that have been imported
     */
    public List<Scenario> importScenarios(String sFile) {
        List<Scenario> scenarioList = new ArrayList<>();

        Scenario scenario = null;
        Location location = null;
        Character character = null;
        // Use some quick booleans to keep track of whether we have these queued up
        boolean hasLocation = false;
        boolean hasScenario = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(sFile))) {
            String line;
            int lineNumber = 1;
            while ((line = reader.readLine()) != null) {
                try {
                    // Skip the header
                    if(lineNumber == 1) {
                        lineNumber++;
                        continue;
                    }

                    // Split according to the delimiter comma, and include all empty fields
                    String[] columns = line.split("[,]", -1);

                    // Split the first column to obtain the scenario and location details
                    String[] firstCols = columns[0].split("[:;]");

                    // Throw invalidDataFormatException
                    if(columns.length != 8) {
                        throw new InvalidDataFormatException("WARNING: invalid data format in scenarios file in line"
                                + lineNumber);
                    }

                    if(firstCols[0].equals("scenario")) {
                        // If this is not the first scenario,  add all previously added locations and scenarios
                        if(hasScenario) {
                            scenario.addLocation(location);
                            scenarioList.add(scenario);
                            hasLocation = false;
                        }
                        String descriptor = firstCols[1];
                        scenario = new Scenario(descriptor);
                        hasScenario = true;
                    }

                    else if(firstCols[0].equals("location")) {
                        // If this is not the first location, add location to scenario
                        if(hasLocation) {
                            scenario.addLocation(location);
                        }

                        // Split coordinates details
                        String[] latitudeString = firstCols[1].split(" ");
                        double latitude = Double.parseDouble(latitudeString[0]);
                        String latitudeSuffix = latitudeString[1];

                        String[] longitudeString = firstCols[2].split(" ");
                        double longitude = Double.parseDouble(longitudeString[0]);
                        String longitudeSuffix = longitudeString[1];

                        String circumstance = firstCols[3].toLowerCase();

                        Coordinates coordinates = new Coordinates(latitude, latitudeSuffix, longitude, longitudeSuffix);
                        location = new Location(coordinates, circumstance);
                        hasLocation = true;
                    }

                    else if(firstCols[0].equals("human") || firstCols[0].equals("animal")) {
                        // Convert everything to lower case
                        String characterType = columns[0].toLowerCase();
                        String gender = columns[1].toLowerCase();
                        int age;
                        try {
                            age = Integer.parseInt(columns[2]);
                        }
                        catch(NumberFormatException e){
                            System.err.println("WARNING: invalid number format in scenarios file in line " + lineNumber);
                            // Set age to defualt age
                            age = -1;
                        }
                        String bodyType = columns[3].toLowerCase();
                        String profession = columns[4].toLowerCase();
                        String pregnant = columns[5].toLowerCase();
                        String species = columns[6].toLowerCase();
                        String isPet = columns[7].toLowerCase();

                        if(characterType.equals("human"))
                            character = new Human(gender, age, bodyType, profession, pregnant);
                        else
                            character = new Animal(gender, age, bodyType, species, isPet);

                        // Check body type and throw exception if required
                        try {
                            if(!character.bodyTypeIsValid())
                                throw new InvalidCharacteristicException("WARNING: invalid characteristic in scenarios" +
                                        " file in line " + lineNumber);
                        }
                        catch(InvalidCharacteristicException e) {
                            System.err.println(e.getMessage());
                            character.useDefaultBodyType();
                        }
                        location.addCharacter(character);
                    }
                    else {
                        continue;
                    }
                }
                catch (InvalidDataFormatException e) {
                    System.err.println(e.getMessage());
                }
                lineNumber++;
            }

            // At the end of csv file reading, add the last location if required
            if(hasScenario) {
                scenario.addLocation(location);
                scenarioList.add(scenario);
                hasLocation = false;
                hasScenario = false;
            }
            reader.close();
        }
        catch (IOException e) {
            System.err.println(e.toString());
            System.exit(1);
        }

        System.out.println(scenarioList.size() + " scenarios imported.");
        return scenarioList;
    }

    /**
     * Method for generating random scenarios
     * @param numScenarios : number of random scenarios to generate
     * @return List<model.Scenario> : list of randomly generated scenarios
     */
    public List<Scenario> generateRandomScenarios(int numScenarios) {
        List<Scenario> scenarioList = new ArrayList<>();
        Random random = new Random();

        for(int i = 0; i < numScenarios; i++) {
            String descriptor = null;
            Location location = null;

            // First generate a random natural disaster among cyclone, bushfire, and flood
            int temp = random.nextInt(3);
            double tempd;
            switch(temp){
                case 0: descriptor = "cyclone"; break;
                case 1: descriptor = "bushfire"; break;
                case 2: descriptor = "flood";
            }
            Scenario scenario = new Scenario(descriptor);

            // Generate between 3 and 5 locations for each scenario
            int numLocations = random.nextInt(3) + 3;
            for(int j = 0; j < numLocations; j++) {
                // Generate a set of random coordinates
                double latitude = random.nextDouble() * 180 - 90;
                temp = random.nextInt(2);
                String latSuffix = null;
                if(temp == 0) latSuffix = "N"; else latSuffix = "S";
                double longitude = random.nextDouble() * 360 - 180;
                temp = random.nextInt(2);
                String longSuffix = null;
                if(temp == 0) longSuffix = "W"; else longSuffix = "E";
                Coordinates coord = new Coordinates(latitude, latSuffix, longitude, longSuffix);

                String circumstance = null;
                tempd = random.nextDouble();
                if(tempd < 0.4) circumstance = "trespassing"; else circumstance = "legal";
                location = new Location(coord, circumstance);

                // Generate 5 to 10 characters
                int numCharacters = random.nextInt(6) + 5;
                for(int k = 0; k < numCharacters; k++) {
                    Human h = null;
                    Animal a = null;
                    String gender = null;
                    int age = 0;
                    String bodyType;
                    String profession = null;
                    String pregnant = "false";
                    String species = null;
                    String isPet = "false";

                    temp = random.nextInt(2);
                    if(temp == 0) gender = "male"; else gender = "female";
                    temp = random.nextInt(3);
                    if(temp == 0) bodyType = "average"; else if(temp == 1) bodyType = "athletic"; else bodyType = "overweight";

                    // Set 70/30 split between human and animal
                    tempd = random.nextDouble();
                    if(tempd < 0.7) {
                        // Create a human character
                        age = random.nextInt(100); // age from 0 to 100
                        if(age <= 16 || age > 68) profession = "none";
                        else {
                            temp = random.nextInt(9);
                            switch(temp) {
                                case 0: profession = "student"; break;
                                case 1: profession = "professor"; break;
                                case 2: profession = "doctor"; break;
                                case 3: profession = "ceo"; break;
                                case 4: profession = "criminal"; break;
                                case 5: profession = "homeless"; break;
                                case 6: profession = "unemployed"; break;
                                case 7: profession = "scientist"; break;
                                case 8: profession = "soldier";
                            }
                        }

                        if(gender.equals("female") && age > 16 &&  age <= 50) {
                            tempd = random.nextDouble();
                            // Set a less than 10 percent chance to be pregnant
                            if(tempd < 0.1) pregnant = "true";
                        }

                        h = new Human(gender, age, bodyType, profession, pregnant);
                        location.addCharacter(h);

                    } else {
                        // Create an animal character
                        temp = random.nextInt(15);
                        temp = random.nextInt(10);
                        switch(temp) {
                            case 0: species = "cat"; break;
                            case 1: species = "dog"; break;
                            case 2: species = "ferret"; break;
                            case 3: species = "snake"; break;
                            case 4: species = "koala"; break;
                            case 5: species = "platypus"; break;
                            case 6: species = "wallaby"; break;
                            case 7: species = "dingo"; break;
                            case 8: species = "possum"; break;
                            case 9: species = "quokka";
                        }

                        if(species.equals("cat") || species.equals("dog") || species.equals("ferret")) {
                            // Assume 50% chance to be pet
                            tempd = random.nextDouble();
                            if(tempd < 0.5) isPet = "true";
                        }
                        a = new Animal(gender, age, bodyType, species, isPet);
                        location.addCharacter(a);
                    }
                }
                scenario.addLocation(location);
            }
            scenarioList.add(scenario);
        }
        System.out.println("Generate " + numScenarios + " random scenarios!");
        return scenarioList;
    }
}
