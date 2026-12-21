// Déclare que la classe ListeMotCle appartient au package « ej »
package ej;

// Classe qui gère une liste de mots-clés de taille fixe
public class ListeMotCle {

    // Tableau privé de chaînes de caractères
    private String[] liste;

    // Constructeur : crée un tableau de « quantite » cases, toutes à null
    public ListeMotCle(int quantite) {
        this.liste = new String[quantite];
    }

    // Range un mot-clé à la position donnée
    public void add(int indice, String valeur) {   // String au lieu de int
        this.liste[indice] = valeur;
    }

    // Renvoie le mot-clé à la position donnée (null si la case est vide)
    public String get(int indice) {
        return this.liste[indice];
    }
}