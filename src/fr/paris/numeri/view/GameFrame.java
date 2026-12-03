/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.paris.numeri.view;

import fr.paris.numeri.model.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class GameFrame extends JFrame {
    private final Game game;
    private final GameBoardPanel boardPanel;
    private final JTextArea gameLog;
    private final JButton diceButton;

    public GameFrame() {
        super("Numeri");
        this.game = new Game();
        
        // Configuration de la fenêtre
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Création des composants
        boardPanel = new GameBoardPanel(game);
        gameLog = new JTextArea(10, 30);
        gameLog.setEditable(false);
        diceButton = new JButton("Lancer le dé");
        
        // Panel pour les contrôles
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new BorderLayout());
        controlPanel.add(new JScrollPane(gameLog), BorderLayout.CENTER);
        controlPanel.add(diceButton, BorderLayout.SOUTH);
        
        // Ajout des composants à la fenêtre
        add(boardPanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.EAST);
        
        // Configuration des événements
        diceButton.addActionListener(e -> handleDiceRoll());
        
        // Initialisation du jeu
        initializeGame();
        
        pack();
        setLocationRelativeTo(null);
    }
    
    private void initializeGame() {
        String input = JOptionPane.showInputDialog(this, 
            "Entrez le nombre de joueurs (minimum 2):", 
            "Configuration", 
            JOptionPane.QUESTION_MESSAGE);
            
        try {
            int numPlayers = Integer.parseInt(input);
            if (numPlayers < 2) {
                JOptionPane.showMessageDialog(this, 
                    "Il faut au moins 2 joueurs!", 
                    "Erreur", 
                    JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
            
            // Création des joueurs
            for (int i = 1; i <= numPlayers; i++) {
                String name = JOptionPane.showInputDialog(this,
                    "Nom du joueur " + i + ":",
                    "Joueur " + i,
                    JOptionPane.QUESTION_MESSAGE);
                    
                if (name == null || name.trim().isEmpty()) {
                    name = "Joueur " + i;
                }
                game.addPlayer(name);
            }
            
            updateGameLog("=== La partie commence ! ===\n");
            updateGameLog("C'est au tour de " + game.getCurrentPlayer().getName());
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "Nombre invalide!",
                "Erreur",
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }
    
    private void handleDiceRoll() {
        if (game.isGameEnded()) {
            showGameResult();
            return;
        }

        Player currentPlayer = game.getCurrentPlayer();
        int diceValue = game.rollDice();
        updateGameLog("\n=== Tour de " + currentPlayer.getName() + " ===");
        updateGameLog("Résultat du dé : " + diceValue);
        
        List<List<Pawn>> possibleMoves = currentPlayer.getPossiblePawnCombinations(diceValue);
        
        if (possibleMoves.isEmpty()) {
            updateGameLog("Aucun mouvement possible !");
            game.nextTurn();
            updateGameLog("\nC'est au tour de " + game.getCurrentPlayer().getName());
            return;
        }
        
        // Créer les options pour la sélection des pions
        String[] options = new String[possibleMoves.size()];
        for (int i = 0; i < possibleMoves.size(); i++) {
            StringBuilder option = new StringBuilder("Utiliser ");
            List<Pawn> pawns = possibleMoves.get(i);
            for (int j = 0; j < pawns.size(); j++) {
                if (j > 0) {
                    option.append(" + ");
                }
                option.append("pion ").append(pawns.get(j).getCoefficient());
            }
            options[i] = option.toString();
        }
        
        int choice = JOptionPane.showOptionDialog(this,
            "Choisissez les pions à déplacer:",
            "Choix des pions",
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            options,
            options[0]);
            
        if (choice >= 0) {
            game.movePawns(possibleMoves.get(choice));
            boardPanel.updateBoard();
            
            if (game.isGameEnded()) {
                showGameResult();
                return;
            }
            
            game.nextTurn();
            updateGameLog("\nC'est au tour de " + game.getCurrentPlayer().getName());
        }
    }
    
    private void showGameResult() {
        // Désactiver le bouton de dé
        diceButton.setEnabled(false);
        
        // Afficher les résultats dans le log
        updateGameLog("\n" + game.getGameResult());
        
        // Afficher une boîte de dialogue avec les résultats
        String results = game.getGameResult();
        JOptionPane.showMessageDialog(this,
            results,
            "Fin de la partie",
            JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void updateGameLog(String message) {
        gameLog.append(message + "\n");
        gameLog.setCaretPosition(gameLog.getDocument().getLength());
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GameFrame().setVisible(true);
        });
    }
}