/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.paris.numeri.view;

import fr.paris.numeri.model.*;
import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class GameBoardPanel extends JPanel {
    private final Game game;
    private final Map<Integer, GameCell> cells;
    private static final int CELL_SIZE = 50;

    private final int[][] cellPositions = {
        // Format: {position, x, y, valeur}
        // Ligne du haut (rouge)
        {0, 100, 50, -1},   // -1
        {1, 200, 50, -2},   // -2
        {2, 300, 50, -2},   // -2
        {3, 400, 50, -3},   // -3
        {4, 500, 50, -3},   // -3
        
        // Chemin principal (orange)
        {5, 100, 150, 2},   // 2
        {6, 200, 150, 3},   // 3
        {7, 300, 150, 4},   // 4
        {8, 400, 150, 0},   // Case vide
        {9, 500, 150, 0},   // Case vide
        {10, 600, 150, 7},  // 7
        {11, 700, 150, 8},  // 8
        {12, 800, 150, 9},  // 9
        
        {13, 800, 200, 10}, // 10
        {14, 800, 250, 0},  // Case vide
        {15, 800, 300, 0},  // Case vide
        {16, 700, 300, 15}, // 15
        
        {17, 500, 300, 20}, // 20
        {18, 300, 300, 25}, // 25
        {19, 100, 300, 30}  // 30
    };

    private final int[][] connections = {
        // Ligne du haut (rouge)
        {0, 1}, {1, 2}, {2, 3}, {3, 4},
        
        // Connexion rouge-orange
        {0, 5},
        
        // Chemin principal (orange)
        {5, 6}, {6, 7}, {7, 8}, {8, 9}, {9, 10}, {10, 11}, {11, 12},
        {12, 13}, {13, 14}, {14, 15}, {15, 16},
        {16, 17}, {17, 18}, {18, 19}
    };

    public GameBoardPanel(Game game) {
        this.game = game;
        this.cells = new HashMap<>();
        setLayout(null);
        setPreferredSize(new Dimension(900, 400));
        initializeBoard();
    }

    private void initializeBoard() {
        Board board = game.getBoard();
        for (int[] pos : cellPositions) {
            int position = pos[0];
            int value = pos[3];  // Utiliser la valeur directement du tableau
            GameCell cell = new GameCell(value);
            cell.setBounds(pos[1], pos[2], CELL_SIZE, CELL_SIZE);
            cells.put(position, cell);
            add(cell);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        // Fond dégradé
        GradientPaint gradient = new GradientPaint(
            0, 0, new Color(135, 206, 235),
            0, getHeight(), new Color(0, 119, 190)
        );
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, getWidth(), getHeight());

        // Dessiner les connexions
        g2d.setColor(Color.WHITE);
        g2d.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        for (int[] connection : connections) {
            int[] start = cellPositions[connection[0]];
            int[] end = cellPositions[connection[1]];
            g2d.drawLine(
                start[1] + CELL_SIZE/2, start[2] + CELL_SIZE/2,
                end[1] + CELL_SIZE/2, end[2] + CELL_SIZE/2
            );
        }
    }

    public void updateBoard() {
        // Effacer tous les pions
        cells.values().forEach(cell -> cell.setPawnText(""));

        // Mettre à jour les positions des pions
        Map<Integer, Pawn> occupiedCells = game.getBoard().getOccupiedCells();
        occupiedCells.forEach((position, pawn) -> {
            GameCell cell = cells.get(position);
            if (cell != null) {
                String playerInitial = pawn.getOwner().getName().substring(0, 1).toUpperCase();
                cell.setPawnText(playerInitial + pawn.getCoefficient());
            }
        });

        repaint();
    }
}
