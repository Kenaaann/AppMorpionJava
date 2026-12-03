# Morpion — Java / JavaFX

Jeu de morpion en Java avec interface graphique JavaFX, où l'on affronte une IA (à base de règles).

<p align="center">
  <img src="screenshots/accueil.png" width="300">
  <img src="screenshots/partie.png" width="300">
</p>

## Fonctionnalités

- Choix du pseudo et du signe (X ou O)
- Joueur qui commence tiré au hasard
- IA adversaire qui cherche à gagner et bloque vos coups
- Surlignage de l'alignement gagnant
- Compteur de score et bouton « Rejouer »
- Transitions animées entre les écrans

## Lancer le projet

**Prérequis :** Java 21+ et Maven

```bash
git clone https://github.com/Kenaaann/AppMorpionJava.git
cd AppMorpionJava
mvn javafx:run
```

## Architecture

```
src/main/java/
├── model/    → logique du jeu (Plateau, Game)
├── player/   → joueurs (Player abstraite, PlayerHuman, PlayerAI)
└── ui/       → interface JavaFX (Accueil, PlayingGrid)
```

La logique du jeu est indépendante de l'interface : le package `model` ne dépend pas de JavaFX.

## Fonctionnement de l'IA

À chaque tour, l'IA (à base de règles) :
1. joue le coup gagnant si elle en a un ;
2. sinon, bloque le joueur s'il est sur le point de gagner ;
3. sinon, joue une case libre au hasard.

Les 8 alignements possibles (3 lignes, 3 colonnes, 2 diagonales) sont stockés dans un tableau, ce qui permet de tous les vérifier en un seul parcours.

## Améliorations prévues

- [ ] IA imbattable avec l'algorithme minimax
- [ ] Tests unitaires JUnit

## Technologies

Java 21 · JavaFX 21 · Maven

## Auteur

Kenan Yumer — étudiant en BUT Informatique à l'IUT de Lille
[LinkedIn](https://www.linkedin.com/in/kenan-yumer) · [GitHub](https://github.com/Kenaaann)