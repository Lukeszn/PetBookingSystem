/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.pkg2;

/**
 *
 * @author Lukes
 */
public class Dog extends Pet {
    private boolean walking; 
    private String feedType;
    private boolean groomed;
    private String breed;
    
    
    
    public Dog(String PetID, String ownerName, int phoneNumber, String address, int age, String type,
               boolean Walking, String feedType, boolean groomed, String breed) {
        super(PetID, ownerName, phoneNumber , address, age,type);
        this.walking = Walking;
        this.feedType = feedType;
        this.groomed = groomed;
        this.breed = breed;
    }
    
    public String getPetType() {
        return "Dog";
    }
    
}
