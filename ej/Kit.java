package ej;

// Un kit regroupe des blocs et des mots-clés
public class Kit {

    private Liste<Bloc> blocs;
    private Liste<String> motsclés;

    public Kit() {
        // Initialise l'attribut (sans répéter le type devant)
        this.blocs = new Liste<>(Bloc.class, 5);
        this.blocs.add(0, new Mur(1, 1, 1, true));
        this.blocs.add(1, new Mur(1, 1, 1, true));
        this.blocs.add(2, new Mur(1, 1, 1, true));
        this.blocs.add(3, new Mur(1, 1, 1, true));
        this.blocs.add(4, new Porte(1, 1, 1, false)); // indice 4

        this.motsclés = new Liste<>(String.class, 2);
        this.motsclés.add(0, "cabane");
        this.motsclés.add(1, "muraille");
    }
}