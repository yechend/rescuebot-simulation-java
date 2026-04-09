package model;

/**
 * COMP90041, Sem1, 2023: Final Project
 * @author : Yechen Deng
 * student id : 647915
 * student email : yechend@student.unimelb.edu.au
 * A class representing animal characters in each location, which is a child class of model.Character
 */
public class Animal extends Character {
    private String species;
    private String isPet;
    protected String characType = "animal";
    private String[] possiblePet = {"dog", "cat", "ferret"};

    // Animals have shorter life spans and therefore the default age is set to 5 after examining default scenario file
    protected int defaultAge = 5;

    /**
     * Getter for species
     * @return Species
     */
    public String getSpecies() {
        return this.species;
    }

    /**
     * Getter for isPec
     * @return isPet : check if this animal is a pet
     */
    public String isPet() {
        return this.isPet;
    }

    /**
     * Getter for getType
     * @return characType : human or animal
     */
    public String getType() {
        return this.characType;
    }

    /**
     * Constructor for animal class
     * @param gender : gender for the animal character
     * @param age : age for the animal character
     * @param bodyType : body type for the animal character
     * @param species : species name for the animal character
     * @param isPet : whether this aniaml is a pre-defined pet
     */
    public Animal(String gender, int age, String bodyType, String species, String isPet) {
        super(gender, age, bodyType);
        this.species = species;
        this.isPet = isPet;
        validatePet();
    }

    /**
     * Override toString to display pets
     * @return s : this animal is pet if it is a pet
     */
    @Override
    public String toString() {
        String s = species;
        if(isPet.equals("true")) s = s + " is pet";
        return s;
    }

    // Check if an animal is a pet or not
    private void validatePet(){
        boolean petIsValid = false;
        String petSpecies = this.species;
        for(String pet : possiblePet) {
            if(petSpecies.equals(pet)) petIsValid = true;
        }

        if(!petIsValid) this.isPet = "false";
    }
}
