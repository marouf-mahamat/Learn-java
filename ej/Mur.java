// Déclare que la classe Mur appartient au package « ej »
package ej;

// La classe Mur hérite de la classe Bloc
public class Mur extends Bloc {

    // Attribut propre à Mur : indique si le mur est porteur
    private boolean porteur;

    // Constructeur : reçoit les dimensions et le caractère porteur
    // final : ces paramètres ne peuvent pas être réaffectés dans le constructeur
    public Mur(final int longueur, final int largeur, final int hauteur, final boolean porteur) {

        // Appelle le constructeur de la classe mère Bloc (première instruction ici)
        super(longueur, largeur, hauteur);

        // this.porteur désigne l'attribut, porteur désigne le paramètre
        this.porteur = porteur;
    }

    // Méthode qui affiche les caractéristiques du mur
    public void afficherBloc() {

        // Affiche les valeurs séparées par des espaces
        System.out.println(
            super.longueur + " " +   // longueur héritée de Bloc
            super.largeur + " " +    // largeur héritée de Bloc
            super.hauteur + " " +    // hauteur héritée de Bloc
            this.porteur);           // attribut de Mur
    }

     @Override
     public void afficherDescription (){
        // Affiche la description dans la console, puis passe à la ligne
        System.out.println("je suis un mur");

    }
}