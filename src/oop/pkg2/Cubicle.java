/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop.pkg2;

/**
 *
 * @author Lukes
 */
public class Cubicle {
      private static int Counter = 1;

    private int cubicleID;
    private int floor;
    private double cost;
    private String size;
    private boolean occupied;

    public Cubicle(int floor, double cost, String size) {
        this.cubicleID = Counter++;
        this.floor = floor;
        this.cost = cost;
        this.size = size;
        this.occupied = false;
    }

    public int getCubicleID() {
        return cubicleID;
    }

    public int getFloor() {
        return floor;
    }

    public double getCost() {
        return cost;
    }

    public String getSize() {
        return size;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

   
    public String toString() {
        return String.format("Cubicle ID: %d | Floor: %d | Size: %s | Cost: %.2f | Occupied: %b",
                cubicleID, floor, size, cost, occupied);

    }
}