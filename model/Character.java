package model;

/**
 * COMP90041, Sem1, 2023: Final Project
 * @author : Yechen Deng
 * student id : 647915
 * student email : yechend@student.unimelb.edu.au
 * The parent class for character in a location
 */
public class Character {
    protected String gender;
    protected int age;
    protected String bodyType;
    protected String characType = "character";
    protected String[] fullBodyType = {"average", "athletic", "overweight", "unspecified"};
    protected String defaultBodyType = "unspecified";

    // Refer to <a href="https://www.statista.com/statistics/608088/australia-age-distribution/">Age Distribution</a>
    protected int defaultAge = 35;

    /**
     * Getter for getType
     * @return characType
     */
    public String getType() {
        return characType;
    }

    /**
     * Getter for getGender
     * @return gender
     */
    public String getGender() {
        return this.gender;
    }

    /**
     * Getter for getAge
     * @return age
     */
    public int getAge() {
        return this.age;
    }

    /**
     * Getter for getBodyType
     * @return bodyType
     */
    public String getBodyType() {
        return this.bodyType;
    }

    /**
     * Setter for useDefaultBodyType
     */
    public void useDefaultBodyType() {
        this.bodyType = defaultBodyType;
    }


    /**
     * Constructor for character class
     * @param gender : gender for the character
     * @param age : age for the character
     * @param bodyType : body type for the character
     */
    public Character(String gender, int age, String bodyType) {
        this.gender = gender;
        // Whenever we get an invalid age, set it to a default value.
        if(age < 0) this.age = defaultAge;
        else this.age = age;
        this.bodyType = bodyType;
        // Hard code the pregnant field to be false for all human male
    }


    /**
     * Validate body type
     * @return true if this dody type is valid, otherwise false
     */
    public boolean bodyTypeIsValid() {
        for(String bt : this.fullBodyType) {
            if(this.bodyType.equals(bt))
                return true;
        }
        return false;
    }

    /**
     * toString function to be used in its child classes
     * @return s : display the description
     */
    public String toString() {
        String s = "model.Character class - not shown in the program operation";
        return s;
    }
}
