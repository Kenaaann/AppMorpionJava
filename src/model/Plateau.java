package model;

public class Plateau {
    private final char[][] plateau;
    private final static int[][][] COMBOS = new int[][][]{
                                // lignes
                                {{0,0},{0,1},{0,2}},
                                {{1,0},{1,1},{1,2}},
                                {{2,0},{2,1},{2,2}},
                                // colonnes
                                {{0,0},{1,0},{2,0}},
                                {{0,1},{1,1},{2,1}},
                                {{0,2},{1,2},{2,2}},
                                // diagonale
                                {{0,0},{1,1},{2,2}},
                                //anti-diagonale
                                {{0,2},{1,1},{2,0}}
                            };

    public Plateau(){
        this.plateau = new char[3][3];
        
        for(int i = 0; i < this.plateau.length ;i++){
            for(int j = 0; j < this.plateau[i].length; j++){
                this.plateau[i][j] = ' ';
            }
        }
    }

    @Override
    public String toString(){
        String res = "";
        for(int i = 0; i < this.plateau.length; i++){
            for(int j = 0; j < this.plateau[i].length; j++){
                res += this.plateau[i][j] + "|" ;
            }
            res+="\n";
            if(i < this.plateau.length - 1) res += "-----\n";
        }
        return res;
    }

    public void addSigne(int ligne, int colonne, char signe){
        this.plateau[ligne][colonne] = signe;
    }

    public boolean canPlay(int ligne, int colonne){
        return this.plateau[ligne][colonne] == ' ';
    }

    public boolean isFull(){
        for(int lig = 0; lig < this.plateau.length ; lig++){
            for(int col = 0; col < this.plateau[lig].length; col++){
                if(this.plateau[lig][col] == ' '){
                    return false;
                }
            }
        }
        return true;
    }

    public boolean won(char signe){
        for(int i = 0 ; i < 3; i++){
            //lignes
            if(plateau[i][0] == signe && plateau[i][0] == plateau[i][1] && plateau[i][0] == plateau[i][2]) return true;
            //colonnes
            if(plateau[0][i] == signe && plateau[0][i] == plateau[1][i] && plateau[0][i] == plateau[2][i]) return true;
        }

        //diagonale normal
        if(plateau[0][0] == signe && plateau[0][0] == plateau[1][1] && plateau[0][0] == plateau[2][2]) return true;
        //anti-Diagonal
        return plateau[0][2] == signe && plateau[0][2] == plateau[1][1] && plateau[0][2] == plateau[2][0]; 
    }

    public int[] trouverCoupGagnant(char signe){
        for(int i = 0; i < COMBOS.length; i++){
            int compteur = 0;
            int[] caseVide = null;

            for(int j = 0; j < COMBOS[i].length; j++){
                int ligne = COMBOS[i][j][0];
                int colonne = COMBOS[i][j][1];

                if(this.plateau[ligne][colonne] == signe){
                    compteur++;
                } else if(this.plateau[ligne][colonne] == ' '){
                    caseVide = new int[]{ligne, colonne};
                }
            }

            if(compteur == 2 && caseVide != null){
                return caseVide;
            }
        }
        return null;
    }

    public int[][] trouverAlignementGagnant(char signe){
        for(int i = 0; i < COMBOS.length; i++){
            int cpt = 0;
            
            for(int j = 0; j < COMBOS[i].length; j++){
                int ligne = COMBOS[i][j][0];
                int colonne = COMBOS[i][j][1];

                if(this.plateau[ligne][colonne] == signe){
                    cpt++;
                }
            }
            if(cpt == 3) return COMBOS[i];
        }
        return null;
    }
}
