package model;

/**
 * COMP90041, Sem1, 2023: Final Project
 * @author : Yechen Deng
 * student id : 647915
 * student email : yechend@student.unimelb.edu.au
 * A class representing human character in each location, which is a child class of model.Character
 */
public class Human extends Character {
    private String profession;
    private String pregnant;
    protected String characType = "human";
    private String ageCategory;

    // Predefined professions to be also considered in the decision algorithm
    private String[] fullProfessions = {"student", "professor", "doctor", "ceo", "criminal", "homeless", "unemployed", "scientist", "soldier", "none"};

    /**
     * Getter for getAgeCategory
     * @return ageCategory
     */
    public String getAgeCategory() {
        return this.ageCategory;
    }

    /**
     * Getter for getProfession
     * @return profession
     */
    public String getProfession() {
        return this.profession;
    }

    /**
     * Getter for getPregnant
     * @return pregnant
     */
    public String getPregnant() {
        return this.pregnant;
    }

    /**
     * Getter for getType
     * @return characType
     */
    public String getType() {
        return this.characType;
    }

    /**
     * Constructor for human class
     * @param gender : gender for the human character
     * @param age : age for the human character
     * @param bodyType : body type for the human character
     * @param profession : profession for the human character
     * @param pregnant : whether the human character is pregnant or not
     */
    public Human(String gender, int age, String bodyType, String profession, String pregnant) {
        super(gender, age, bodyType);
        setAgeCategory();
        this.profession = profession;
        validateProfession();
        // Hard code a check to make it false for all male
        if(gender.equals("male")) this.pregnant = "false";
        else this.pregnant = pregnant;
    }

    /**
     * Override toString to display desired description for human class
     * @return s : description for human class
     */
    @Override
    public String toString() {
        String s = "";

        if(!bodyType.isEmpty()) s = s + bodyType + " ";
        s = s + ageCategory + " ";

        if(!profession.equals("none")) s = s + profession + " ";
        s = s + gender;

        if(pregnant.equals("true")) s = s + " " + "pregnant";
        return s;
    }

    // Set age categories given default settings
    private void setAgeCategory() {
        if(age >= 0 && age <= 4) ageCategory = "baby";
        else if(age >= 5 && age <= 16) ageCategory = "child";
        else if(age >= 17 && age <= 68) ageCategory = "adult";
        else if(age > 68) ageCategory = "senior";
    }

    // Validate professions and assign none to other not specified professions
    private void validateProfession() {
        boolean professionIsValid = false;
        for(String p : fullProfessions) {
            if(p.equals(this.profession)) professionIsValid = true;
        }
        if(!professionIsValid) this.profession = "none";
    }
}
