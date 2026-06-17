package model;

import java.util.Random;
import player.Player;
import player.PlayerAI;
import player.PlayerHuman;

public class Game{
    private Plateau plateau;
    private PlayerHuman playerHuman;
    private PlayerAI playerAI;
    private Player currentPlayer;

    public Game(PlayerHuman playerHuman, PlayerAI playerAI, Plateau plateau){
        this.plateau = plateau;
        this.playerHuman = playerHuman;
        this.playerAI = playerAI;
        Random rand = new Random();
        this.currentPlayer = rand.nextInt(2) == 0 ? playerHuman : playerAI;
    }

    public Player getCurrentPlayer(){
        return this.currentPlayer;
    }

    public Plateau getPlateau(){
        return this.plateau;
    }

    public PlayerHuman getPlayerHuman() {
        return playerHuman;
    }

    public PlayerAI getPlayerAI() {
        return playerAI;
    }

    public void changerJoueur(){
        this.currentPlayer = (this.currentPlayer == this.playerHuman) ? this.playerAI : this.playerHuman;
    }

    public boolean verifierVictoire(){
        return plateau.won(currentPlayer.getSigne());
    }

    public boolean verifierEgalite(){
        return this.plateau.isFull();
    }

    public void reset(){
        this.plateau = new Plateau();
        Random rand = new Random();
        this.currentPlayer = rand.nextInt(2) == 0 ? playerHuman : playerAI;
    }
}