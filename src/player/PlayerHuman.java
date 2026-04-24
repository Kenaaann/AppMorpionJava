package player;

import java.util.Scanner;
import model.Plateau;

public class PlayerHuman extends Player{

    public PlayerHuman(String name, char signe){
        super(name, signe);
    }

    @Override
    public int[] joeurUnTour(Plateau plateau, Scanner sc){
        int ligne;
        int colonne;
        do { 
            System.out.println("\n"+plateau.toString());
            System.out.println(super.getName() + ", à toi de jouer (entre 1 à 3) : ");
            System.out.print("Ligne : ");
            ligne = sc.nextInt() - 1;
            System.out.print("Colonne : ");
            colonne = sc.nextInt() - 1;
        } while (ligne < 0 || ligne > 2 || colonne < 0 || colonne > 2 || !plateau.canPlay(ligne, colonne));
        return new int[]{ligne, colonne};
    }
}
