/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.paris.numeri.model;

public class Pawn {
    private final int coefficient;
    private int position;
    private final Player owner;

    public Pawn(int coefficient, Player owner) {
        this.coefficient = coefficient;
        this.position = -1;  // -1 signifie que le pion n'est pas sur le plateau
        this.owner = owner;
    }

    public int getCoefficient() {
        return coefficient;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public Player getOwner() {
        return owner;
    }

    @Override
    public String toString() {
        return owner.getName() + "(" + coefficient + ")";
    }
}
