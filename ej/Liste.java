// Déclare que la classe Liste appartient au package « ej »
package ej;

// Importe la classe Array, qui permet de créer un tableau à l'exécution
import java.lang.reflect.Array;

// Classe générique : T représente le type des éléments stockés
public class Liste<T> {

    // Tableau privé d'éléments de type T
    private T[] liste;

    // Constructeur : reçoit la classe des éléments et la taille du tableau
    // « new T[quantite] » est interdit, car T est effacé à la compilation
    @SuppressWarnings("unchecked") // masque l'avertissement dû à la conversion (T[])
    public Liste(Class<T> classe, int quantite) {
        this.liste = (T[]) Array.newInstance(classe, quantite);
    }

    // Range un élément à la position donnée
    public void add(int indice, T valeur) {   // T au lieu de int
        this.liste[indice] = valeur;
    }

    // Renvoie l'élément à la position donnée (null si la case est vide)
    public T get(int indice) {
        return this.liste[indice];
    }
}