// Déclare que la classe ListeBloc appartient au package « ej »
package ej;

// Classe qui gère une liste de blocs de taille fixe
public class ListeBloc {

    // Tableau privé contenant des références vers des objets Bloc
    private Bloc[] liste;

    // Constructeur : reçoit le nombre de cases du tableau
    public ListeBloc(int quantite) {

        // Crée le tableau (sans parenthèses) : toutes les cases valent null
        this.liste = new Bloc[quantite];
    }

    // Range un bloc à la position donnée (remplace l'éventuel bloc présent)
    public void add(int indice, Bloc bloc) {
        this.liste[indice] = bloc;
    }

    // Renvoie le bloc situé à la position donnée (null si la case est vide)
    public Bloc get(int indice) {
        return this.liste[indice];
    }
}