package simulation;

import model.Character;
import model.Location;

/**
 * COMP90041, Sem1, 2023: Final Project
 * @author : Yechen Deng
 * student id : 647915
 * student email : yechend@student.unimelb.edu.au
 * A intereface class to handle statistics related methods
 */
public interface Statistics  {
    void updateLocationCircumstance(Location location, boolean survived);
    void updateDeath(Character character, Location location);
    void updateAttributeStats(String attribute, boolean survived);
    void updateSurvived(Character character, Location location);
}
