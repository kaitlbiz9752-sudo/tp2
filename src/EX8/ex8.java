package EX8;

import java.util.Scanner;

public class ex8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Entrez le nombre d'éléments : ");
        int n = sc.nextInt();

        int[] t = new int[n];
        System.out.println("Entrez les éléments du tableau (entre 1 et " + n + ") :");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }

      
        boolean[] present = new boolean[n + 1]; // indices de 1 à n
        for (int i = 0; i < n; i++) {
            if (t[i] >= 1 && t[i] <= n) {
                present[t[i]] = true;
            }
        }

       
        System.out.print("Éléments manquants : ");
        boolean anyMissing = false;
        for (int i = 1; i <= n; i++) {
            if (!present[i]) {
                System.out.print(i + " ");
                anyMissing = true;
            }
        }

        if (!anyMissing) {
            System.out.print("Aucun élément manquant");
        }

        sc.close();
    }
}
