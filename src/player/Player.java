package player;

import java.util.Scanner;
import model.Plateau;

public abstract class Player {
    private final String NAME;
    private final char SIGNE;

    public Player(String name, char SIGNE){
        this.NAME = name;
        this.SIGNE = SIGNE;    
    }

    @Override
    public String toString(){
        return this.NAME + ", signe " + this.SIGNE;
    }

    public String getName(){
        return this.NAME;
    }

    public char getSigne(){
        return this.SIGNE;
    }

    public abstract int[] joeurUnTour(Plateau plateau, Scanner sc);
}
