package player;

import model.Plateau;

public class PlayerHuman extends Player{

    public PlayerHuman(String name, char signe){
        super(name, signe);
    }

    @Override
    public int[] joeurUnTour(Plateau plateau){
        return null;
    }
}
