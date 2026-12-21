public class Functions {
    public static void main(String[] args) {
        int result = sum(5, 10);
        System.out.println(result);
    }

    public static int sum(int a, int b) {
        return a + b;
    }
    // public static void affiche() {
    // System.out.println(“Une fonction en Java a été exécutée”);
    // } 
    
    public static void decompte(final int valeur) {
        if(valeur >= 0) {
            System.out.println(valeur);
            decompte(valeur-1);
        }
      
    }
}
