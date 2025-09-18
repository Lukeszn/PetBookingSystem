/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.pkg2;

/**
 *
 * @author Lukes
 */
public class Rabbit extends Pet {
    
    private boolean eatsCarrots;
    private boolean eatsLettuce;

    public Rabbit(String PetID, String ownerName, int phoneNumber, String address, int age,String type,
                  boolean eatsCarrots, boolean eatsLettuce) {
        
        
        super(PetID, ownerName, phoneNumber, address, age, type);
        this.eatsCarrots = eatsCarrots;
        this.eatsLettuce = eatsLettuce;
    }

    
    public String getPetType() {
        return "Rabbit";
    }

   
    public String toString() {
        return super.toString() + String.format(" | Type: Rabbit | Carrots: %b | Lettuce: %b",
                eatsCarrots, eatsLettuce);
    }
}


