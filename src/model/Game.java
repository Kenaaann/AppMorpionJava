package model;

import java.util.Random;
import java.util.Scanner;
import player.Player;
import player.PlayerAI;
import player.PlayerHuman;

public class Game{
    Plateau plateau;
    Player player1;
    Player player2;
    Player currentPlayer;
    boolean finish = false;
    Scanner sc = new Scanner(System.in);

    public Game(){
        this.plateau = new Plateau();
        System.out.print("Entrez le nom du premier joueur : ");
        this.player1 = new PlayerHuman(sc.nextLine(), 'X');
        System.out.print("Entrez le nom du second joueur : ");
        this.player2 = new PlayerAI("IA", 'O', this.player1.getSigne());
        Random rand = new Random();
        int x = rand.nextInt(2);
        if(x == 0){
            this.currentPlayer = this.player1;
        }else{
            this.currentPlayer = this.player2;
        }
    }

    public void start(){
        while(!this.finish){
            joeurUnTour();
            if(verifierVictoire()){
                finish = true;
                System.out.println("\n"+plateau.toString());
                System.out.println("Bravo " + this.currentPlayer.getName() + " tu es le grand gagnant !");
            }
            else if(this.plateau.isFull()){
                finish = true;
                System.out.println("\n"+plateau.toString());
                System.out.println("WOAW UNE ENORME EGALITE EST APPARU !");
            }
            else{
                changerJoueur();
            }
        }
    }

    public void joeurUnTour(){
        int[] coup = currentPlayer.joeurUnTour(plateau, sc);
        plateau.addSigne(coup[0],coup[1], currentPlayer.getSigne());
    }

    public void changerJoueur(){
        if(this.currentPlayer == this.player1){
            this.currentPlayer = this.player2;
        }else{
            this.currentPlayer = this.player1;
        }
    }

    public boolean verifierVictoire(){
        return plateau.won(currentPlayer.getSigne());
    }

    public static void main(String args[]){
        Game game = new Game();

        System.out.println(game.player1.toString());
        System.out.println(game.player2.toString());

        game.start();

    }

    
}