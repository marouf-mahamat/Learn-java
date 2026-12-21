public class Variable {
    public static void main(String[] args) {
        int myNum = 5;               // Integer (whole number)
        float myFloatNum = 5.99f;   // Floating point number
        char myLetter = 'D';         // Character
        boolean myBool = true;       // Boolean
        String myText = "Hello";     // String
        System.out.println(myNum);
        System.out.println(myFloatNum);
        System.out.println(myLetter);
        System.out.println(myBool);
        System.out.println(myText);
        int num;
        num=5*5;
        System.out.print(num);

        final int myNum1 = 12; // myNum is now a constant, cannot be changed
        System.out.println(myNum1);
        int nombreUn = 2;
        int nombreDeux = 5;
        int nombreTrois = nombreUn + nombreDeux;
        System.out.println(nombreTrois);
        int[] unTableauDEntier = {5,10,15,20}; 
        System.out.println(unTableauDEntier[0]);
        System.out.println(unTableauDEntier[1]);
        System.out.println(unTableauDEntier[2]);
        System.out.println(unTableauDEntier[3]);
        char[] unTableauDeChar = new char[3];
        unTableauDeChar[0] = 'a';
        unTableauDeChar[1] = 'b';
        unTableauDeChar[2] = 'c';
        System.out.println(unTableauDeChar[0]);
        System.out.println(unTableauDeChar[1]);
        System.out.println(unTableauDeChar[2]);

        int[][] unTableauBiDimentionnel = new int[2][3];


        var unEntier = 5;
    }
}