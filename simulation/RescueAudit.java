package simulation;

import core.RescueSorting;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.text.DecimalFormat;

/**
 * COMP90041, Sem1, 2023: Final Project
 * @author : Yechen Deng
 * student id : 647915
 * student email : yechend@student.unimelb.edu.au
 * A class processing the audit
 */
public class RescueAudit {
    private String logFile;
    private List<String> userCharacString;
    private List<Integer> userCharacSurvived;
    private List<Integer> userCharacTotal;
    private List<Double> userSurvivedRatios;
    private int userScenario;
    private int userTotalSavedHuman;
    private int userAgeSum;
    private List<String> algoCharacString;
    private List<Integer> algoCharacSurvived;
    private List<Integer> algoCharacTotal;
    private List<Double> algoSurvivedRatios;
    private int algoScenario;
    private int algoTotalSavedHuman;
    private int algoAgeSum;
    private static Scanner scanner = new Scanner(System.in);

    // Declare a private class to pass an integer by reference
    static class IntWrapper {
        public int value;

        /**
         * Getter for the integer value
         * @param value : integer value
         */
        public IntWrapper(int value) {
            this.value = value;
        }
    }

    /**
     * Constructor for simulation.RescueAudit
     * @param logFile : the log file
     */
    public RescueAudit(String logFile){
        this.logFile = logFile;
        userCharacString = new ArrayList<>();
        userCharacSurvived = new ArrayList<>();
        userCharacTotal = new ArrayList<>();
        userSurvivedRatios = new ArrayList<>();

        algoCharacString = new ArrayList<>();
        algoCharacSurvived = new ArrayList<>();
        algoCharacTotal = new ArrayList<>();
        algoSurvivedRatios = new ArrayList<>();

        userScenario = 0;
        algoScenario = 0;
        userTotalSavedHuman = 0;
        userAgeSum = 0;
        algoTotalSavedHuman = 0;
        algoAgeSum = 0;
    }

    /**
     * Main method to process auditing and throw FileNotFoundException and IOException
     */
    public void runAudit() {
        File file = new File(logFile);
        try {
            if (!file.exists()) {
                throw new FileNotFoundException();
            }
        } catch(FileNotFoundException e) {
            System.out.print("No history found. Press enter to return to main menu.\n> ");
            scanner.nextLine();
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(logFile))) {
            String line;

            while ((line = reader.readLine()) != null) {
                // This is header for user audit
                if(line.equals("#user")) {
                    userScenario++;
                    while ((line = reader.readLine()) != null) {
                        // This is the end of current scenario
                        if(line.equals("# # #")) break;

                        readUserCharacteristics(line);
                    }
                } else { // Algorithm audit
                    algoScenario++;
                    while ((line = reader.readLine()) != null) {
                        // This is the end of current scenario
                        if(line.equals("# # #")) break;

                        readAlgoCharacteristics(line);
                    }
                }
            }
            reader.close();

            if(userScenario == 0 && algoScenario == 0) throw new IOException();

        } catch (IOException e) {
            System.out.println("No history found. Press enter to return to main menu.\n> ");
            scanner.nextLine();
            return;
        }

        // Calculate the ratios for user and algorithm audits
        calculateUserRatios();
        calculateAlgoRatios();

        // Sort the characteristics according to survival ratio and alphabets
        sortUserLists();
        sortAlgoLists();

        displayFullStatistics();

        // Prompt user for returning to main menu
        System.out.print("That's all. Press Enter to return to main menu.\n> ");
        scanner.nextLine();
    }

    // Generic method to calculate the ratio for each character attributes
    private void calculateRatios(List<Integer> survivedList, List<Integer> totalList, List<Double> ratioList) {
        double d = 0.0;
        for (int i = 0; i < survivedList.size(); i++) {
            d = (double) survivedList.get(i) / (double) totalList.get(i);
            d = Math.ceil(d * 100.0) / 100.0;
            ratioList.add(d);
        }
    }

    // Calculate the ratio for user audit
    private void calculateUserRatios() {
        calculateRatios(userCharacSurvived, userCharacTotal, this.userSurvivedRatios);
    }

    // Calculate the ratio for algorithm audit
    private void calculateAlgoRatios() {
        calculateRatios(algoCharacSurvived, algoCharacTotal, this.algoSurvivedRatios);
    }

    // Generic method to read character attributes
    private void readCharacteristics(String line, List<String> characStringList, List<Integer> characSurvivedList,
                                     List<Integer> characTotalList, IntWrapper totalSavedHuman, IntWrapper ageSum) {
        String[] s = line.split(",");

        if(s[0].equals("totalsavedhuman")) {
            totalSavedHuman.value += Integer.parseInt(s[1]);
        }
        else if(s[0].equals("agesum")) {
            ageSum.value += Integer.parseInt(s[1]);
        }
        else {
            String charac = s[0];
            int survived = Integer.parseInt(s[1]);
            int total = Integer.parseInt(s[2]);

            int index = characStringList.indexOf(charac);
            if(index == -1) {
                // Update new characters
                characStringList.add(charac);
                characSurvivedList.add(survived);
                characTotalList.add(total);
            } else {
                // Update the existing characters
                int temp = characSurvivedList.get(index);
                characSurvivedList.set(index, temp+survived);
                temp = characTotalList.get(index);
                characTotalList.set(index, temp+total);
            }
        }
    }

    // Read user judged scenarios
    private void readUserCharacteristics(String line) {
        readCharacteristics(line, userCharacString, userCharacSurvived, userCharacTotal,
                new IntWrapper(userTotalSavedHuman), new IntWrapper(userAgeSum));
    }

    // Read algorithm judged scenarios
    private void readAlgoCharacteristics(String line) {
        readCharacteristics(line, algoCharacString, algoCharacSurvived, algoCharacTotal,
                new IntWrapper(algoTotalSavedHuman), new IntWrapper(algoAgeSum));
    }


    // Method to sort the list for user audit
    private void sortUserLists() {
        RescueSorting rSort = new RescueSorting(userCharacString, userCharacSurvived, userCharacTotal, userSurvivedRatios);
        rSort.sortLists();
        userCharacString = rSort.getChracString();
        userCharacSurvived = rSort.getCharacSurvived();
        userCharacTotal = rSort.getCharacTotal();
        userSurvivedRatios = rSort.getSurvivedRatio();
    }

    // Method to sort the list for algorithm audit
    private void sortAlgoLists() {
        RescueSorting rSort = new RescueSorting(algoCharacString, algoCharacSurvived, algoCharacTotal, algoSurvivedRatios);
        rSort.sortLists();
        algoCharacString = rSort.getChracString();
        algoCharacSurvived = rSort.getCharacSurvived();
        algoCharacTotal = rSort.getCharacTotal();
        algoSurvivedRatios = rSort.getSurvivedRatio();
    }

    // Display the statistics
    private void displayFullStatistics() {
        DecimalFormat df = new DecimalFormat("0.00");

        System.out.println("======================================");
        System.out.println("# Algorithm Audit");
        System.out.println("======================================");
        System.out.println("- % SAVED AFTER " + algoScenario + " RUNS");
        for(int i = 0; i < algoCharacString.size(); i++) {
            System.out.println(algoCharacString.get(i) + ": " + df.format(algoSurvivedRatios.get(i)));
        }
        System.out.println("--");

        if(algoTotalSavedHuman == 0) algoTotalSavedHuman++;
        double averageAge = (double) algoAgeSum / (double) algoTotalSavedHuman;
        averageAge = Math.ceil(averageAge * 100.0) / 100.0;
        System.out.println("average age: " + df.format(averageAge) + "\n");

        System.out.println("======================================");
        System.out.println("# User Audit");
        System.out.println("======================================");
        System.out.println("- % SAVED AFTER " + userScenario + " RUNS");

        for(int i = 0; i < userCharacString.size(); i++) {
            System.out.println(userCharacString.get(i) + ": " + df.format(userSurvivedRatios.get(i)));
        }
        System.out.println("--");

        if(userTotalSavedHuman == 0) userTotalSavedHuman++;
        averageAge = (double) userAgeSum / (double) userTotalSavedHuman;
        averageAge = Math.ceil(averageAge * 100.0) / 100.0;
        System.out.println("average age: " + df.format(averageAge));
    }
}
