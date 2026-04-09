package core;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

/**
 * COMP90041, Sem1, 2023: Final Project
 * @author : Yechen Deng
 * student id : 647915
 * student email : yechend@student.unimelb.edu.au
 * A class to process the sorting algorithm in the program
 */
public class RescueSorting {
    private List<String> characStringList;
    private List<Integer> characSurvivedList;
    private List<Integer> characTotalList;
    private List<Double> survivedRatioList;

    /**
     * Getter for getChracString
     * @return : the string list of characters
     */
    public List<String> getChracString() {
        return this.characStringList;
    }

    /**
     * Getter for getCharacSurvived
     * @return : the list of survived characters
     */
    public List<Integer> getCharacSurvived() {
        return this.characSurvivedList;
    }

    /**
     * Getter for getCharacTotal
     * @return : the list of all characters
     */
    public List<Integer> getCharacTotal() {
        return this.characTotalList;
    }

    /**
     * Getter for getSurvivedRatio
     * @return : the list of survival ratios
     */
    public List<Double> getSurvivedRatio() {
        return this.survivedRatioList;
    }

    /**
     * Constructor for core.RescueSorting class
     * @param characStringList : list of characters
     * @param characSurvivedList : list of survived characters
     * @param characTotalList : list of total characters
     * @param survivedRatioList : list of survived ratios
     */
    public RescueSorting(List<String> characStringList, List<Integer> characSurvivedList, List<Integer> characTotalList, List<Double> survivedRatioList){
        this.characStringList = characStringList;
        this.characSurvivedList = characSurvivedList;
        this.characTotalList = characTotalList;
        this.survivedRatioList = survivedRatioList;
    }

    /**
     * The main sorting algorithm for list of characters
     */
    public void sortLists() {

        int listSize = characStringList.size();

        List<String> tempCharacString = new ArrayList<>();
        List<Integer> tempCharacSurvived = new ArrayList<>();
        List<Integer> tempCharacTotal = new ArrayList<>();
        List<Double> tempSurvivedRatio = new ArrayList<>();

        List<String> finalCharacString = new ArrayList<>();
        List<Integer> finalCharacSurvived = new ArrayList<>();
        List<Integer> finalCharacTotal = new ArrayList<>();
        List<Double> finalSurvivedRatio = new ArrayList<>();

        for(int i = 0; i < listSize; i++){
            double maxValue = Collections.max(survivedRatioList);
            int index = survivedRatioList.indexOf(maxValue);

            tempCharacString.add(characStringList.get(index));
            tempCharacSurvived.add(characSurvivedList.get(index));
            tempCharacTotal.add(characTotalList.get(index));
            tempSurvivedRatio.add(survivedRatioList.get(index));

            characStringList.remove(index);
            characSurvivedList.remove(index);
            characTotalList.remove(index);
            survivedRatioList.remove(index);

            // Check for tie
            index = survivedRatioList.indexOf(maxValue);

            // Traverse all items that contain the same max value
            while(index != -1) {
                tempCharacString.add(characStringList.get(index));
                tempCharacSurvived.add(characSurvivedList.get(index));
                tempCharacTotal.add(characTotalList.get(index));
                tempSurvivedRatio.add(survivedRatioList.get(index));
                characStringList.remove(index);
                characSurvivedList.remove(index);
                characTotalList.remove(index);
                survivedRatioList.remove(index);
                index = survivedRatioList.indexOf(maxValue);
                i++;
            }

            // Apply alphabetical order
            while(!tempCharacString.isEmpty()) {
                String minValue = Collections.min(tempCharacString);
                index = tempCharacString.indexOf(minValue);

                finalCharacString.add(tempCharacString.get(index));
                finalCharacSurvived.add(tempCharacSurvived.get(index));
                finalCharacTotal.add(tempCharacTotal.get(index));
                finalSurvivedRatio.add(tempSurvivedRatio.get(index));

                tempCharacString.remove(index);
                tempCharacSurvived.remove(index);
                tempCharacTotal.remove(index);
                tempSurvivedRatio.remove(index);
            }
        }
        characStringList.clear();
        characStringList.addAll(finalCharacString);

        characSurvivedList.clear();
        characSurvivedList.addAll(finalCharacSurvived);

        characTotalList.clear();
        characTotalList.addAll(finalCharacTotal);

        survivedRatioList.clear();
        survivedRatioList.addAll(finalSurvivedRatio);
    }
}
