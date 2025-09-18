/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.pkg2;

/**
 *
 * @author Lukes
 */
public class Pet {
    private String PetID;
    private String ownerName;
    private int phoneNumber;
    private String Address;
    private int age;
    private String type;

    public Pet(String PetID, String ownerName, int phoneNumber, String Address, int age, String type) {
        this.PetID = PetID;
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.Address = Address;
        this.age = age;
        this.type = type;
    }

    
    
    
    
    public String getPetID() {
        return PetID;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return Address;
    }

    public int getAge() {
        return age;
    }

    public String getType() {
        return type;
    }

    
    public String toString() {
        return "Pet ID: " + PetID + "Owner: "+ ownerName + "Age: " + age ; 
    }
    
    
    
}
