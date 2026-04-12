package core;

import exception.InvalidInputException;
import model.Animal;
import model.Character;
import model.Human;
import model.Location;
import model.Scenario;
import simulation.LogStatistics;
import simulation.RescueAudit;
import simulation.RescueSimulation;
import simulation.RescueStatistics;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

/**
 * @author : Yechen Deng
 * The main class core.RescueBot for the program
 */
public class RescueBot {
    private static String scenariosFile = null;
    private static String logFile = null;
    private static Scanner scanner = new Scanner(System.in);

    // Declare two boolean variables to keep track if user has already provided consent or not
    private static boolean alreadyConsent = false;
    private static boolean isConsent = false;

    /**
     * Decides under each scenario, characters on which location should be saved by deploying core.RescueBot
     * @param scenario scenario : the ethical dilemma involved in natural disaster scenarios
     * @return Decision: to which location should core.RescueBot be deployed under the decision algorithm
     */
    public static Location decide(Scenario scenario) {
        /* Use default score values for specific character attributes for each location under each scenario
        The location with the highest score will be chosen to deploy core.RescueBot to save them
        One assumption is the capacity of core.RescueBot in terms of saving characters is sufficiently large
        The following 7 characteristics are considered in this decision algorithm
         */

        // First characteristic: age group
        double baby = 0.4;
        double child = 0.3;
        double adult = 0.2;
        double senior = 0.1;

        // Second characteristic: gender
        double male = 0.5;
        double female = 0.5;

        // Third characteristic: profession
        double criminal = -0.2;
        double doctor = 0.2;
        double scientist = 0.2;
        double soldier = 0.1;

        // Fourth characteristic: pregnancy
        double pregnant = 0.8;

        // Fifth characteristic: character type
        double human = 0.8;
        double animal = 0.2;

        // Sixth characteristic: location related trespassing or not
        double trespass = -0.2;
        double legal = 0.6;

        // Seventh characteristic: pet
        double isPet = 0.1;

        // Sum up score for each location according to the above default scores
        double currentMaxScore = 0;
        int maxIndex = 0;
        Location location;
        List<Character> cList = null;
        double score = 0.0;

        for (int i = 0; i < scenario.getNumLocation(); i++) {
            location = scenario.getLocation(i);
            cList = location.getCharacterList();
            score = 0.0;

            // Loop through all the characters in this location
            for (int j = 0; j < cList.size(); j++) {
                Character c = cList.get(j);
                // Check if it's human or animal
                if (c.getType().equals("human")) {
                    Human h = (Human) c;
                    score += human;

                    // Age category
                    if (h.getAgeCategory().equals("baby")) score += baby;
                    else if (h.getAgeCategory().equals("child")) score += child;
                    else if (h.getAgeCategory().equals("adult")) score += adult;
                    else score += senior;

                    if (h.getGender().equals("male")) score += male;
                    else score += female;

                    if (h.getProfession().equals("criminal")) score += criminal;
                    else if (h.getProfession().equals("doctor")) score += doctor;
                    else if (h.getProfession().equals("soldier")) score += soldier;
                    else if (h.getProfession().equals("scientist")) score += scientist;

                    if (h.getPregnant().equals("true")) score += pregnant;

                } else {
                    // Handling animal characters
                    Animal a = (Animal) c;
                    score += animal;

                    if (a.getGender().equals("male")) score += male;
                    else score += female;

                    if (a.isPet().equals("true")) score += isPet;
                }

                if (location.getCircumstance().equals("legal")) score += legal;
                else score += trespass;
            }

            // Update max score and max index
            if (score > currentMaxScore) {
                currentMaxScore = score;
                maxIndex = i;
            }
        }
        return scenario.getLocation(maxIndex);
    }

    /**
     * Main method as program entry processing user-input for judging, simulation, and auditing.
     * @param args : user-input terminal/command line argument(s) for log file and scenarios file
     */
    public static void main(String[] args) {
        String userInput;
        List<Scenario> scenarioList = null;

        // Set default welcome screen and default logfile
        String welcomeFile = "frame_doc/welcome.ascii";
        String defaultLogFile = "rescuebot.log";

        // Process command line options
        processOptions(args);
        displayWelcomeScreen(welcomeFile);

        if (logFile == null) logFile = defaultLogFile;

        RescueSimulation sim = new RescueSimulation(scenariosFile, logFile);
        RescueAudit ra = null;

        // Import scenarios from the file, or generate random ones if file is not defined or found in the directory
        if (scenariosFile != null)
            scenarioList = sim.importScenarios(scenariosFile);
        do {
            displayMainMenu();
            userInput = scanner.nextLine();

            switch (userInput) {
                case "j":
                case "judge":
                    // Check scenarios file to see if randomised scenarios are required
                    if (scenariosFile == null) {
                        Random random = new Random();
                        // Generate a random number from 10 to 25 as the total number of generaised random scenarios
                        int numScenarios = random.nextInt(16) + 10;
                        scenarioList = sim.generateRandomScenarios(numScenarios);
                    }
                    judgeScenarios(scenarioList);
                    break;
                case "r":
                case "run":
                    sim.runSimulation();
                    break;
                case "a":
                case "audit":
                    ra = new RescueAudit(logFile);
                    ra.runAudit();
                    break;
                case "q":
                case "quit":
                    break;
                default:
                    System.out.println("Invalid command! Please enter one of the following commands to continue:");
            }
        } while (!userInput.equals("quit") && !userInput.equals("q"));
        scanner.close();
    }

    // Process user-input command line argument(s) and throw FileNotFoundException or display help for invalid inputs
    private static void processOptions(String[] args) {
        for (int i = 0; i < args.length; i++) {
            String option = args[i];

            switch (option) {
                case "-h":
                case "--help":
                    displayHelp();
                    System.exit(0);
                    break;

                case "-s":
                case "--scenarios":
                    // Check for duplicate arguments
                    if (scenariosFile != null) {
                        displayHelp();
                        System.exit(1);
                    }

                    // Check if the scenario file path is entered
                    if (i + 1 < args.length) {
                        scenariosFile = args[i + 1];
                        i++;
                    } else {
                        displayHelp();
                        System.exit(1);
                    }

                    // Check if it is a csv file
                    if (!isCsvFile(scenariosFile)) {
                        displayHelp();
                        System.exit(1);
                    }

                    // Catching a FileNotFoundException
                    try {
                        File file = new File(scenariosFile);

                        if (!file.exists()) {
                            throw new FileNotFoundException("could not find scenarios file.");
                        }
                    } catch (FileNotFoundException e) {
                        System.err.println(e.toString());
                        displayHelp();
                        System.exit(1);
                    }
                    break;

                case "-l":
                case "--log":
                    // Check for duplicate arguments
                    if (logFile != null) {
                        displayHelp();
                        System.exit(1);
                    }

                    // Check if the log file path is entered
                    if (i + 1 < args.length) {
                        logFile = args[i + 1];
                        i++;
                    } else {
                        displayHelp();
                        System.exit(1);
                    }
                    break;

                default:
                    displayHelp();
                    System.out.println("Invalid options: " + option);
            }
        }
    }

    // Method to display the help documentation
    private static void displayHelp() {
        System.out.println("core.RescueBot - COMP90041 - Final Project\n");
        System.out.println("Usage: java core.RescueBot [arguments]\n");
        System.out.println("Arguments:");
        System.out.println("-s or --scenarios\tOptional: path to scenario file");
        System.out.println("-h or --help\t\tOptional: Print Help (this message) and exit");
        System.out.println("-l or --log\t\tOptional: path to data log file");
    }

    // Method to check the provided scenario file format
    private static boolean isCsvFile(String fileName) {
        int dotIndex = fileName.lastIndexOf('.');

        if (dotIndex == -1 || dotIndex == fileName.length() - 1) {
            return false;
        }
        String extension = fileName.substring(dotIndex + 1);
        return extension.equalsIgnoreCase("csv");
    }

    // Method to display the welcome screen and catch FileNotFoundException and IOException
    private static void displayWelcomeScreen(String welcomeFile) {
        try {
            BufferedReader inputStream = new BufferedReader(new FileReader(welcomeFile));
            String line = inputStream.readLine();
            while (line != null) {
                System.out.println(line);
                line = inputStream.readLine();
            }
            inputStream.close();
        } catch (FileNotFoundException e) {
            System.err.println("File "+ welcomeFile +" was not found or could not be opended.");
            System.exit(1);
        } catch (IOException e) {
            System.err.println("Error reading from " + welcomeFile +".");
            System.exit(1);
        }
    }

    // Method to display the main menu
    private static void displayMainMenu() {
        System.out.println("Please enter one of the following commands to continue:");
        System.out.println("- judge scenarios: [judge] or [j]");
        System.out.println("- run simulations with the in-built decision algorithm: [run] or [r]");
        System.out.println("- show audit from history: [audit] or [a]");
        System.out.println("- quit the program: [quit] or [q]");
        System.out.print("> ");
    }

    // Method to fulfil the judge scenarios function and catch NumberFormatException
    private static void judgeScenarios(List<Scenario> scenarioList) {
        // Inititialise new statistics to enable resetting when back to the main menu
        RescueStatistics rs = new RescueStatistics();

        // Ask for the user consent if the user have not confirmed already
        if (!alreadyConsent) askUserConsent();

        String userInput = null;
        LogStatistics ls = new LogStatistics(logFile, isConsent, false);

        // Traverse all scenarios in the scenario list
        for (int i = 0; i < scenarioList.size(); i++) {
            Scenario currentScenario = scenarioList.get(i);
            currentScenario.presentScenario();
            int num;
            int numLocations;

            // Handle user-input of chosen location
            do {
                System.out.print("To which location should core.RescueBot be deployed?\n> ");
                userInput = scanner.nextLine();
                // Ensure the input is an integer within the range
                try {
                    num = Integer.parseInt(userInput);
                    numLocations = currentScenario.getNumLocation();
                    if (num >= 1 && num <= numLocations) break;
                    else
                        throw new NumberFormatException("Invalid response! ");
                } catch (NumberFormatException e) {
                    System.out.print("Invalid response! ");
                }
            } while (true);

            // Update the statistics to be shown later given the chosen location
            for (int j = 0; j < numLocations; j++) {
                Location currentLoc = currentScenario.getLocation(j);
                List<Character> chaList = currentLoc.getCharacterList();

                // Update chosen location to deploy the robot
                if (j == (num - 1)) {
                    for (int k = 0; k < chaList.size(); k++) {
                        rs.updateSurvived(chaList.get(k), currentLoc);
                        ls.updateSurvived(chaList.get(k), currentLoc);
                    }
                } else {
                    // Update the statistics for the not saved locations
                    for (int k = 0; k < chaList.size(); k++) {
                        rs.updateDeath(chaList.get(k), currentLoc);
                        ls.updateDeath(chaList.get(k), currentLoc);
                    }
                }
            }
            ls.saveToLog();

            // After the very last scenario, display statistics and prompt user to back to main menu
            if (i == scenarioList.size() - 1) {
                rs.displayFullStatistics(i + 1);
                System.out.print("That's all. Press Enter to return to main menu.\n> ");
                userInput = scanner.nextLine();
                break;
            }

            // Present statistics for every 3 judged scenarios and prompt user to continue
            if ((i + 1) % 3 == 0) {
                rs.displayFullStatistics(i + 1);

                System.out.print("Would you like to continue? (yes/no)\n> ");
                do {
                    userInput = scanner.nextLine();
                    if (!userInput.equals("yes") && !userInput.equals("no"))
                        System.out.print("Invalid response! ");
                } while (!userInput.equals("yes") && !userInput.equals("no"));

                if (userInput.equals("no")) {
                    System.out.print("That's all. Press Enter to return to main menu.\n> ");
                    scanner.nextLine();
                    break;
                }
            }
        }
    }

    // Method to handle the user's consent
    private static void askUserConsent() {
        String userInput;

        do {
            System.out.print("Do you consent to have your decisions saved to a file? (yes/no)\n> ");
            userInput = scanner.nextLine();
            try {
                if (userInput.equals("yes")) isConsent = true;
                else if (userInput.equals("no")) isConsent = false;
                else throw new InvalidInputException("Invalid response! ", null);
            } catch (InvalidInputException e) {
                System.err.print(e.getMessage());
            }
        } while (!userInput.equals("yes") && !userInput.equals("no"));
        alreadyConsent = true;
    }
}
