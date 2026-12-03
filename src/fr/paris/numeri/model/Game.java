/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fr.paris.numeri.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Game {
    private final List<Player> players;
    private final Board board;
    private int currentPlayerIndex;
    private final Random random;
    private boolean gameEnded;
    private Player winner;
    private boolean isFirstMove;
    private boolean canReplay; // Uniquement pour le dé = 0

    public Game() {
        this.players = new ArrayList<>();
        this.board = new Board();
        this.currentPlayerIndex = 0;
        this.random = new Random();
        this.gameEnded = false;
        this.winner = null;
        this.isFirstMove = true;
        this.canReplay = false;
    }

    public void addPlayer(String name) {
        Player player = new Player(name);
        players.add(player);
        
        // Donner 6 pions au joueur (de 1 à 6)
        for (int i = 1; i <= 6; i++) {
            Pawn pawn = new Pawn(i, player);
            pawn.setPosition(-1); // Tous les pions commencent hors plateau
            player.addPawn(pawn);
        }
    }

    public int rollDice() {
        // 1/7 chance d'obtenir 0, et 6/7 chances d'obtenir 1-6
        int result = random.nextInt(7);
        if (result == 6) { // Si on obtient 6, c'est un 0
            return 0;
        }
        return result + 1; // Sinon on obtient 1-6
    }

    public void handleZeroRoll(Player targetPlayer) {
        // Choisir un pion adverse au hasard qui n'est pas sur une case rouge
        List<Pawn> movablePawns = new ArrayList<>();
        for (Pawn pawn : targetPlayer.getPawns()) {
            if (pawn.getPosition() > 4) { // Position > 4 signifie que le pion n'est pas sur une case rouge
                movablePawns.add(pawn);
            }
        }
        
        if (!movablePawns.isEmpty()) {
            // Choisir un pion au hasard et le faire reculer
            Pawn pawnToMove = movablePawns.get(random.nextInt(movablePawns.size()));
            board.movePawnBackward(pawnToMove);
        }
        
        canReplay = true; // Le joueur peut rejouer après avoir fait reculer un pion
    }

    public void movePawns(List<Pawn> pawnsToMove) {
        if (pawnsToMove == null || pawnsToMove.isEmpty()) {
            return;
        }

        boolean isFirstPawnOfGame = isFirstMove;
        
        for (Pawn pawn : pawnsToMove) {
            moveToNextAvailablePosition(pawn, isFirstPawnOfGame);
            isFirstPawnOfGame = false;
        }
        
        isFirstMove = false;

        // Vérifier si le jeu est terminé après le mouvement
        if (isGameOver() && !gameEnded) {
            endGame();
        }
    }

    private void moveToNextAvailablePosition(Pawn pawn, boolean isFirstPawnOfGame) {
        int currentPos = pawn.getPosition();
        
        // Si le pion est hors plateau (-1)
        if (currentPos == -1) {
            // Si c'est le premier pion du jeu, il doit aller sur la case -3 la plus à droite
            if (isFirstPawnOfGame) {
                if (!board.isPositionOccupied(0)) { // Position 0 = case -3 la plus à droite
                    board.placePawn(pawn, 0);
                }
            } else {
                // Pour les autres pions, chercher la première case rouge libre
                for (int i = 0; i < 5; i++) {
                    if (!board.isPositionOccupied(i)) {
                        board.placePawn(pawn, i);
                        break;
                    }
                }
            }
            return;
        }
        
        // Si le pion est déjà sur le plateau, chercher la prochaine case libre
        int nextPos = board.getNextFreePosition(currentPos);
        if (nextPos != -1) {
            board.placePawn(pawn, nextPos);
        }
    }

    private void endGame() {
        gameEnded = true;
        calculateScores();
        winner = determineWinner();
    }

    public boolean isGameOver() {
        // Le jeu est terminé quand les 3 dernières cases (20, 25, 30) sont occupées
        return board.isPositionOccupied(17) && 
               board.isPositionOccupied(18) && 
               board.isPositionOccupied(19);
    }

    public void nextTurn() {
        if (!gameEnded) {
            if (!canReplay) {
                // Passer au joueur suivant seulement si le joueur actuel ne peut pas rejouer
                currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
            }
            canReplay = false; // Réinitialiser le droit de rejouer pour le prochain tour
        }
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public List<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    public Board getBoard() {
        return board;
    }

    public void calculateScores() {
        for (Player player : players) {
            int score = 0;
            for (Pawn pawn : player.getPawns()) {
                int position = pawn.getPosition();
                if (position != -1) {
                    int cellValue = board.getCellValue(position);
                    score += cellValue * pawn.getCoefficient();
                }
            }
            player.setScore(score);
        }
    }

    private Player determineWinner() {
        Player currentWinner = players.get(0);
        for (Player player : players) {
            if (player.getScore() > currentWinner.getScore()) {
                currentWinner = player;
            }
        }
        return currentWinner;
    }

    public boolean isGameEnded() {
        return gameEnded;
    }

    public Player getWinner() {
        return winner;
    }

    public String getGameResult() {
        if (!gameEnded) {
            return "La partie n'est pas terminée";
        }
        
        StringBuilder result = new StringBuilder();
        result.append("=== Fin de la partie ===\n");
        result.append("Scores finaux :\n");
        
        for (Player player : players) {
            result.append(String.format("%s : %d points\n", 
                player.getName(), player.getScore()));
        }
        
        result.append(String.format("\nLe vainqueur est %s avec %d points!", 
            winner.getName(), winner.getScore()));
            
        return result.toString();
    }

    public boolean canReplay() {
        return canReplay;
    }
}
