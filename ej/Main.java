package ej;

public class Main {
    public static void main(String[] args) {

        // Crée deux blocs, chacun avec sa propre description
        // Bloc bloc1 = new Bloc("je suis le 1");
        // Bloc bloc2 = new Bloc("je suis le 2");

        // Affiche la description de chaque bloc
        // bloc1.afficherDescription();
        // bloc2.afficherDescription();

        // Crée un mur : longueur 10, largeur 10, hauteur 5, porteur
        Bloc unBlocMur = new Mur(10, 10, 5, true);

        // Affiche les dimensions du mur et s'il est porteur
        // unBlocMur.afficherBloc();
        unBlocMur.afficherDescription();
    }
     
}