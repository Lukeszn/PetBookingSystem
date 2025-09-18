/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package oop.pkg2;

import java.util.ArrayList;

/**
 *
 * @author Lukes
 */
public class OOP2 {
    // Static collections to store data across the application
    public static ArrayList<Cubicle> cubicles = new ArrayList<>();
    public static ArrayList<Pet> pets = new ArrayList<>();
    public static ArrayList<Booking> bookings = new ArrayList<>();
    
    /**
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Create some sample data
        initializeSampleData();
        
        // Launch the splash screen
        Splash.main(args);
    }
    
    private static void initializeSampleData() {
        // Add sample cubicles
        cubicles.add(new Cubicle(1, 50.0, "Small"));
        cubicles.add(new Cubicle(1, 75.0, "Medium"));
        cubicles.add(new Cubicle(2, 100.0, "Large"));
        
        // Add sample pets
        Pet pet1 = new Pet("P001", "John Doe", 1234567890, "123 Main St", 3, "Dog");
        Pet pet2 = new Pet("P002", "Jane Smith", 987654321, "456 Elm St", 2, "Cat");
        pets.add(pet1);
        pets.add(pet2);
        
        // Add a Dog (extending Pet)
        Dog dog1 = new Dog("P003", "Mike Johnson", 555123456, "789 Oak St", 4, "Dog", 
                           true, "Dry Food", true, "Golden Retriever");
        pets.add(dog1);
    }
    
    // Helper method to find available cubicles
    public static ArrayList<Cubicle> getAvailableCubicles() {
        ArrayList<Cubicle> available = new ArrayList<>();
        for (Cubicle cubicle : cubicles) {
            if (!cubicle.isOccupied()) {
                available.add(cubicle);
            }
        }
        return available;
    }
    
    // Helper method to find cubicle by ID
    public static Cubicle findCubicleById(int id) {
        for (Cubicle cubicle : cubicles) {
            if (cubicle.getCubicleID() == id) {
                return cubicle;
            }
        }
        return null;
    }
    
    // Helper method to find pet by ID
    public static Pet findPetById(String id) {
        for (Pet pet : pets) {
            if (pet.getPetID().equals(id)) {
                return pet;
            }
        }
        return null;
    }
}