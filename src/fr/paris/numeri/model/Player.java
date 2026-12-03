/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.paris.numeri.model;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private final String name;
    private final List<Pawn> pawns;
    private int score;

    public Player(String name) {
        this.name = name;
        this.pawns = new ArrayList<>();
    }

    public void addPawn(Pawn pawn) {
        pawns.add(pawn);
    }

    public String getName() {
        return name;
    }

    public List<Pawn> getPawns() {
        return new ArrayList<>(pawns);
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public List<List<Pawn>> getPossiblePawnCombinations(int diceValue) {
        List<List<Pawn>> combinations = new ArrayList<>();
        
        // Pour chaque pion individuel
        for (Pawn pawn : pawns) {
            if (pawn.getCoefficient() == diceValue) {
                List<Pawn> combination = new ArrayList<>();
                combination.add(pawn);
                combinations.add(combination);
            }
        }

        // Pour chaque combinaison possible de pions
        for (int i = 0; i < pawns.size(); i++) {
            for (int j = i + 1; j < pawns.size(); j++) {
                if (pawns.get(i).getCoefficient() + pawns.get(j).getCoefficient() == diceValue) {
                    List<Pawn> combination = new ArrayList<>();
                    combination.add(pawns.get(i));
                    combination.add(pawns.get(j));
                    combinations.add(combination);
                }
            }
        }

        // Pour les combinaisons de trois pions
        for (int i = 0; i < pawns.size(); i++) {
            for (int j = i + 1; j < pawns.size(); j++) {
                for (int k = j + 1; k < pawns.size(); k++) {
                    if (pawns.get(i).getCoefficient() + 
                        pawns.get(j).getCoefficient() + 
                        pawns.get(k).getCoefficient() == diceValue) {
                        List<Pawn> combination = new ArrayList<>();
                        combination.add(pawns.get(i));
                        combination.add(pawns.get(j));
                        combination.add(pawns.get(k));
                        combinations.add(combination);
                    }
                }
            }
        }

        return combinations;
    }
}