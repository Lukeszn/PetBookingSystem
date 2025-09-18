/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.pkg2;

/**
 *
 * @author Lukes
 */
public class Cat extends Pet {
     private boolean foodLamb;
    private boolean foodChicken;
    private boolean foodFish;
    private boolean Toys;

    public Cat(String PetID, String ownerName, int phoneNumber, String address, int age, String type,
               boolean foodLamb, boolean foodChicken, boolean foodFish, boolean hasToys) {
        super(PetID, ownerName, phoneNumber, address, age, type);
        this.foodLamb = foodLamb;
        this.foodChicken = foodChicken;
        this.foodFish = foodFish;
        this.Toys = Toys;
    }

    public String getPetType() {
        return "Cat";
    }

    public String toString() {
        return super.toString() + String.format(" | Type: Cat | Lamb: %b | Chicken: %b | Fish: %b | Toys: %b",
                foodLamb, foodChicken, foodFish, Toys);
}
}
