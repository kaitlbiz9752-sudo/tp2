package EX5;

import java.util.Scanner;

public class ex5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la taille du tableau n : ");
        int n = sc.nextInt();

        int[] t = new int[n];
        System.out.println("Entrez les éléments du tableau :");
        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }

        boolean estPermutationCirculaire = true;

        
        boolean[] present = new boolean[n + 1]; // 
        for (int i = 0; i < n; i++) {
            if (t[i] < 1 || t[i] > n || present[t[i]]) {
                estPermutationCirculaire = false;
                break;
            }
            present[t[i]] = true;
        }

        
        if (estPermutationCirculaire) {
            int start = 0;
            
            for (int i = 0; i < n; i++) {
                if (t[i] == 1) {
                    start = i;
                    break;
                }
            }
            
            for (int i = 0; i < n; i++) {
                int expected = (i + 1);
                int index = (start + i) % n;
                if (t[index] != expected) {
                    estPermutationCirculaire = false;
                    break;
                }
            }
        }

      
        if (estPermutationCirculaire) {
            System.out.println("Le tableau est une permutation circulaire valide.");
        } else {
            System.out.println("Le tableau n'est pas une permutation circulaire valide.");
        }

        sc.close();
    }
}

