package fr.paris.numeri.model;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class Board {
    private final Map<Integer, Pawn> occupiedCells;
    private final List<Integer> validPositions;
    private final Map<Integer, Integer> cellValues;

    public Board() {
        this.occupiedCells = new HashMap<>();
        this.validPositions = new ArrayList<>();
        this.cellValues = new HashMap<>();
        
        // Ligne négative (rouge) - de droite à gauche
        addPosition(0, -3);  // Premier -3 (le plus à droite)
        addPosition(1, -3);  // Deuxième -3
        addPosition(2, -2);  // Premier -2
        addPosition(3, -2);  // Deuxième -2
        addPosition(4, -1);  // -1
        
        // Première ligne (jaune) - de gauche à droite
        addPosition(5, 2);   // 2
        addPosition(6, 3);   // 3
        addPosition(7, 4);   // 4
        addPosition(8, 5);   // 5
        addPosition(9, 6);   // 6
        addPosition(10, 7);  // 7
        addPosition(11, 8);  // 8
        addPosition(12, 9);  // 9
        
        // Cases intermédiaires
        addPosition(13, 10); // 10
        addPosition(14, 11); // 11
        addPosition(15, 12); // 12
        addPosition(16, 15); // 15
        
        // Dernière ligne (cases finales)
        addPosition(17, 20); // 20
        addPosition(18, 25); // 25
        addPosition(19, 30); // 30
    }

    private void addPosition(int position, int value) {
        validPositions.add(position);
        cellValues.put(position, value);
    }

    public boolean isPositionValid(int position) {
        return validPositions.contains(position);
    }

    public boolean isPositionOccupied(int position) {
        return occupiedCells.containsKey(position);
    }

    public void placePawn(Pawn pawn, int position) {
        if (!validPositions.contains(position)) {
            return;
        }
        
        // Si le pion est déjà sur le plateau, le retirer de son ancienne position
        if (pawn.getPosition() != -1) {
            occupiedCells.remove(pawn.getPosition());
        }
        
        // Placer le pion sur sa nouvelle position
        occupiedCells.put(position, pawn);
        pawn.setPosition(position);
    }

    public void removePawn(int position) {
        if (occupiedCells.containsKey(position)) {
            Pawn pawn = occupiedCells.get(position);
            pawn.setPosition(-1);
            occupiedCells.remove(position);
        }
    }

    public int getNextFreePosition(int currentPosition) {
        // Si on part du début (-1), commencer par la case rouge la plus à droite
        if (currentPosition == -1) {
            if (!isPositionOccupied(0)) { // Case -3 la plus à droite
                return 0;
            }
            return -1;
        }
        
        // Chercher la position actuelle dans la liste des positions valides
        int currentIndex = validPositions.indexOf(currentPosition);
        if (currentIndex == -1) return -1;
        
        // Chercher la prochaine position libre
        for (int i = currentIndex + 1; i < validPositions.size(); i++) {
            int pos = validPositions.get(i);
            if (!isPositionOccupied(pos)) {
                return pos;
            }
        }
        
        return -1;
    }

    public int getCellValue(int position) {
        return cellValues.getOrDefault(position, 0);
    }

    public boolean isGameOver() {
        // Le jeu est terminé quand les trois dernières cases (20, 25, 30) sont occupées
        return isPositionOccupied(17) && isPositionOccupied(18) && isPositionOccupied(19);
    }

    public Map<Integer, Pawn> getOccupiedCells() {
        return new HashMap<>(occupiedCells);
    }

    public List<Integer> getValidPositions() {
        return new ArrayList<>(validPositions);
    }

    public Pawn getPawnAt(int position) {
        return occupiedCells.get(position);
    }

    public void movePawnBackward(Pawn pawn) {
        int currentPos = pawn.getPosition();
        if (currentPos <= 0) return; // Déjà sur une case rouge ou hors plateau
        
        // Chercher la position précédente libre
        for (int i = currentPos - 1; i >= 0; i--) {
            if (!isPositionOccupied(i)) {
                placePawn(pawn, i);
                break;
            }
        }
    }
}