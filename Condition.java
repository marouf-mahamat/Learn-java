public class Condition {
    public static void chiffreEgalAZero(final int valeur) {
        if (valeur == 0) {
            System.out.println("L'entier passé en paramètre vaut 0");
        } else {
            System.out.println("L'entier passé en paramètre est différent de 0");
        }
    }

    public static void main(String[] args) {
        chiffreEgalAZero(0);
        chiffreEgalAZero(5);
    }
    public static void commenteLaMeteo(final String meteo) {
    switch (meteo) {
        case "soleil" -> System.out.println("Beau temps");
        case "nuage" -> System.out.println("Couvert");
        case "pluie" -> System.out.println("Mauvais temps");
        default -> System.out.println("Je ne sais pas.");
    }
}
}