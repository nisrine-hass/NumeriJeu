/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.paris.numeri.view;

import javax.swing.*;
import java.awt.*;

public class GameCell extends JPanel {
    private final int value;
    private String pawnText = "";
    private static final Color NEGATIVE_COLOR = new Color(255, 99, 71); // Rouge pour les valeurs négatives
    private static final Color ZERO_COLOR = new Color(255, 215, 0);     // Jaune pour les valeurs nulles ou positives
    private static final int CELL_SIZE = 50;

    public GameCell(int value) {
        this.value = value;
        setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
        setOpaque(false);
    }

    public void setPawnText(String text) {
        this.pawnText = text;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Dessiner le cercle
        g2d.setColor(value < 0 ? NEGATIVE_COLOR : ZERO_COLOR);
        g2d.fillOval(0, 0, CELL_SIZE - 1, CELL_SIZE - 1);
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawOval(0, 0, CELL_SIZE - 1, CELL_SIZE - 1);

        // Dessiner la valeur de la cellule
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        String valueText = String.valueOf(value);
        if (value != 0) { // Ne pas afficher le 0 pour les cases vides
            FontMetrics fm = g2d.getFontMetrics();
            int textX = (CELL_SIZE - fm.stringWidth(valueText)) / 2;
            int textY = (CELL_SIZE + fm.getAscent() - fm.getDescent()) / 2;
            g2d.drawString(valueText, textX, textY);
        }

        // Dessiner le pion si présent
        if (!pawnText.isEmpty()) {
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 14));
            FontMetrics fm = g2d.getFontMetrics();
            int textX = (CELL_SIZE - fm.stringWidth(pawnText)) / 2;
            int textY = (CELL_SIZE + fm.getAscent() - fm.getDescent()) / 2;
            g2d.drawString(pawnText, textX, textY);
        }
    }
}