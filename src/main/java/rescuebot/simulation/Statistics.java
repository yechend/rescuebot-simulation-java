package simulation;

import model.Character;
import model.Location;

/**
 * @author : Yechen Deng
 * A intereface class to handle statistics related methods
 */
public interface Statistics  {
    void updateLocationCircumstance(Location location, boolean survived);
    void updateDeath(Character character, Location location);
    void updateAttributeStats(String attribute, boolean survived);
    void updateSurvived(Character character, Location location);
}
