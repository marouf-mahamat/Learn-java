// Déclare que la classe Bloc appartient au package « ej »
package ej;

// Déclare la classe publique Bloc (elle doit être dans le fichier Bloc.java)
public abstract class Bloc implements Ibloc {

    // Attribut : texte décrivant le bloc, propre à chaque objet
    // Sans modificateur, il n'est accessible que dans le package « ej »

    //encapsule l'attribut description pour qu'il ne soit pas accessible directement depuis l'extérieur de la classe
    private String description;
    protected int longueur;
    protected int largeur;
    protected int hauteur;

    public Bloc(final int longueur, final int largeur, final int hauteur) {
        this.longueur = longueur;
        this.largeur = largeur;
        this.hauteur = hauteur;
     }

    // Constructeur de la classe Bloc
    // Il est appelé par « new Bloc() » et initialise le nouvel objet
    Bloc(final String description){

        // Affecte une valeur à l'attribut description de l'objet courant (this)
        this.description=description ;

    } 

    // Méthode qui affiche la description, sans rien renvoyer (void)
    // Elle est elle aussi accessible uniquement dans le package « ej »
    public void afficherDescription (){

        // Affiche la description dans la console, puis passe à la ligne
        System.out.println(this.description);

    }

    //permet de récupérer la description du bloc meme en dehors de la classe
    public String getDescription() {
        return description;
    }
    //permet de modifier la description du bloc meme en dehors de la classe
    public void setDescription(String description) {
        this.description = description;
    }

}
