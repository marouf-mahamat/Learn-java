public class Boucle {
    public static void main(String[] args) {
        int compteur = 0;
        while (compteur < 10) {
            System.out.println("Compteur : " + compteur);
            compteur++;
        }
        
    }
    
}

public static void main(String[] args) {
    List<String> nomsDesLangages = Arrays.asList("Java", "PHP", "JavaScript");
    for (String nomDUnLangage : nomsDesLangages) {
        System.out.println(nomDUnLangage);
    }
}