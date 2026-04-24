package player;

import java.util.Random;
import java.util.Scanner;
import model.Plateau;

public class PlayerAI extends Player{
    private char ennemySigne;

    public PlayerAI(String name, char signe, char ennemySigne){
        super(name,signe);
        this.ennemySigne = ennemySigne;
    }

    @Override
    public int[] joeurUnTour(Plateau plateau, Scanner sc){
        int[] gagner = plateau.trouverCoupGagnant(this.getSigne());
        int[] bloquer = plateau.trouverCoupGagnant(this.ennemySigne);
        Random rand = new Random();
        int[] jouerRandom = new int[]{};
        do{
            jouerRandom = new int[]{rand.nextInt(3), rand.nextInt(3)};
        }
        while (!plateau.canPlay(jouerRandom[0], jouerRandom[1]));
        if(gagner != null) return gagner;
        if(bloquer != null) return bloquer;
        return jouerRandom;
    }


}
