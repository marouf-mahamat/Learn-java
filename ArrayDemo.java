class ArrayDemo {
    public static void main(String[] args) {
        int[] unTableau = new int[10];

        for (int i = 0; i < unTableau.length; i++) {
            unTableau[i] = (i + 1) * 100;
            System.out.println("Élément à l'index " + i + " : " + unTableau[i]);
        }
    }
}